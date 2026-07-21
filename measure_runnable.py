import os
import subprocess
import json
import glob
import tempfile
import shutil

BASE_DIR = os.path.expanduser("~/exception-testing")
EVOSUITE_DIR = os.path.join(BASE_DIR, "results/evosuite")
BASIC_DIR = os.path.join(BASE_DIR, "results/deepseek_basic")
CONTEXTUAL_DIR = os.path.join(BASE_DIR, "results/deepseek_contextual")
LOG_DIR = os.path.join(BASE_DIR, "metrics/logs")
os.makedirs(LOG_DIR, exist_ok=True)

# Đường dẫn JUnit Platform Console Standalone
JUNIT_JAR = os.path.expanduser("~/tools/junit-platform-console-standalone-1.10.0.jar")
if not os.path.exists(JUNIT_JAR):
    print(f"ERROR: JUnit JAR not found at {JUNIT_JAR}")
    exit(1)

PROJECT_CLASSES = "/tmp/lang_project/target/classes"
if not os.path.exists(PROJECT_CLASSES):
    print(f"WARNING: Project classes not found at {PROJECT_CLASSES}. Try building the project first.")
    print("Run: cd /tmp/lang_project && mvn compile")

def compile_and_run(java_file, tmp_dir):
    """Biên dịch và chạy một file test Java bằng JUnit Platform Console."""
    # Đọc file để lấy tên class
    class_name = os.path.splitext(os.path.basename(java_file))[0]
    file_dir = os.path.dirname(java_file)
    
    # Classpath: bao gồm JUnit, project classes, và thư mục chứa file test
    cp = f"{JUNIT_JAR}:{PROJECT_CLASSES}:{file_dir}"
    
    # Biên dịch file Java
    compile_cmd = ["javac", "-cp", cp, "-d", tmp_dir, java_file]
    compile_result = subprocess.run(compile_cmd, capture_output=True, text=True)
    if compile_result.returncode != 0:
        return False, "Compilation failed", compile_result.stderr.strip()
    
    # Chạy test bằng JUnit Platform Console
    run_cmd = [
        "java", "-cp", f"{cp}:{tmp_dir}",
        "org.junit.platform.console.ConsoleLauncher",
        "--select-class", class_name,
        "--fail-if-no-tests"
    ]
    run_result = subprocess.run(run_cmd, capture_output=True, text=True)
    
    # Kiểm tra kết quả: JUnit trả về 0 nếu tất cả test pass
    if run_result.returncode == 0:
        return True, "OK", run_result.stdout.strip()
    else:
        return False, "Test failure/error", run_result.stdout.strip() + "\n" + run_result.stderr.strip()

def measure_runnable(dir_path, label):
    """Đo Runnable% cho tất cả file .java trong thư mục."""
    # Tìm tất cả file .java (bao gồm cả thư mục con)
    java_files = []
    for root, dirs, files in os.walk(dir_path):
        for f in files:
            if f.endswith(".java"):
                java_files.append(os.path.join(root, f))
    
    if not java_files:
        print(f"No Java files found in {dir_path}")
        return {"label": label, "total": 0, "compiled_ok": 0, "run_ok": 0, "details": []}
    
    tmp_dir = tempfile.mkdtemp(prefix=f"{label}_", dir=LOG_DIR)
    
    results = []
    for java_file in java_files:
        rel_path = os.path.relpath(java_file, dir_path)
        print(f"  Processing {rel_path}...")
        comp_ok, comp_msg, comp_log = compile_and_run(java_file, tmp_dir)
        
        details = {
            "file": rel_path,
            "compiled": comp_ok,
            "run": comp_ok,
            "message": comp_msg if not comp_ok else "OK",
            "log": comp_log if not comp_ok else ""
        }
        results.append(details)
    
    # Dọn dẹp thư mục tạm
    shutil.rmtree(tmp_dir, ignore_errors=True)
    
    total = len(results)
    compiled_ok = sum(1 for r in results if r["compiled"])
    run_ok = sum(1 for r in results if r["run"])
    
    summary = {
        "label": label,
        "total": total,
        "compiled_ok": compiled_ok,
        "run_ok": run_ok,
        "details": results
    }
    return summary

# Chạy đo cho từng thư mục
print("Measuring Runnable%...")
print("=" * 50)

summaries = []
print("\n[1/3] EvoSuite...")
summaries.append(measure_runnable(EVOSUITE_DIR, "EvoSuite"))

print("\n[2/3] DeepSeek Basic...")
summaries.append(measure_runnable(BASIC_DIR, "DeepSeek Basic"))

print("\n[3/3] DeepSeek Contextual...")
summaries.append(measure_runnable(CONTEXTUAL_DIR, "DeepSeek Contextual"))

# In kết quả tóm tắt
print("\n" + "=" * 50)
print("SUMMARY")
print("=" * 50)
for s in summaries:
    total = s["total"]
    comp_ok = s["compiled_ok"]
    run_ok = s["run_ok"]
    comp_pct = (comp_ok / total * 100) if total > 0 else 0
    run_pct = (run_ok / total * 100) if total > 0 else 0
    print(f"\n{s['label']}:")
    print(f"  Total files: {total}")
    print(f"  Compiled OK: {comp_ok} ({comp_pct:.2f}%)")
    print(f"  Run OK: {run_ok} ({run_pct:.2f}%)")

# Lưu kết quả JSON
output = {"summaries": summaries}
output_file = os.path.join(BASE_DIR, "metrics/runnable_summary.json")
with open(output_file, "w") as f:
    json.dump(output, f, indent=2)

print(f"\nDone. Summary saved to {output_file}")

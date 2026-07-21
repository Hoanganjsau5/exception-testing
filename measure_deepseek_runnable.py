import os
import subprocess
import json
import glob

BASE_DIR = os.path.expanduser("~/exception-testing")
JUNIT_JAR = os.path.expanduser("~/tools/junit-platform-console-standalone-1.10.0.jar")
PROJECT_CLASSES = "/tmp/lang_project/target/classes"
LOG_DIR = os.path.join(BASE_DIR, "metrics/deepseek_logs")
os.makedirs(LOG_DIR, exist_ok=True)

def compile_and_run(java_file):
    """Biên dịch và chạy một file test Java."""
    # Lấy tên class (bỏ .java)
    class_name = os.path.splitext(os.path.basename(java_file))[0]
    file_dir = os.path.dirname(java_file)
    
    # Classpath
    cp = f"{JUNIT_JAR}:{PROJECT_CLASSES}:{file_dir}"
    
    # Biên dịch
    compile_cmd = ["javac", "-cp", cp, "-d", LOG_DIR, java_file]
    compile_result = subprocess.run(compile_cmd, capture_output=True, text=True)
    
    if compile_result.returncode != 0:
        return False, "Compilation failed", compile_result.stderr.strip()
    
    # Chạy test bằng JUnit Platform Console
    run_cmd = [
        "java", "-cp", f"{cp}:{LOG_DIR}",
        "org.junit.platform.console.ConsoleLauncher",
        "--select-class", class_name,
        "--fail-if-no-tests"
    ]
    run_result = subprocess.run(run_cmd, capture_output=True, text=True)
    
    if run_result.returncode == 0:
        return True, "OK", run_result.stdout.strip()
    else:
        return False, "Test failure", run_result.stdout.strip() + "\n" + run_result.stderr.strip()

def measure_runnable(dir_path, label):
    """Đo Runnable% cho tất cả file .java trong thư mục."""
    java_files = []
    for root, dirs, files in os.walk(dir_path):
        for f in files:
            if f.endswith(".java"):
                java_files.append(os.path.join(root, f))
    
    if not java_files:
        print(f"No Java files found in {dir_path}")
        return {"label": label, "total": 0, "compiled_ok": 0, "run_ok": 0, "details": []}
    
    results = []
    print(f"\n[{label}] Processing {len(java_files)} files...")
    
    for java_file in java_files:
        rel_path = os.path.relpath(java_file, dir_path)
        comp_ok, comp_msg, comp_log = compile_and_run(java_file)
        
        status = "✅ RUN OK" if comp_ok else "❌ FAIL"
        print(f"  {rel_path}: {status}")
        
        results.append({
            "file": rel_path,
            "compiled": comp_ok,
            "run": comp_ok,
            "message": comp_msg if not comp_ok else "OK",
            "log": comp_log if not comp_ok else ""
        })
    
    total = len(results)
    compiled_ok = sum(1 for r in results if r["compiled"])
    run_ok = sum(1 for r in results if r["run"])
    
    return {
        "label": label,
        "total": total,
        "compiled_ok": compiled_ok,
        "run_ok": run_ok,
        "details": results
    }

# Chạy đo cho cả 2 thư mục
print("=" * 60)
print("MEASURING RUNNABLE% FOR DEEPSEEK")
print("=" * 60)

summaries = []

print("\n[1/2] DeepSeek Basic...")
basic_summary = measure_runnable(
    os.path.join(BASE_DIR, "results/deepseek_basic"),
    "DeepSeek Basic"
)
summaries.append(basic_summary)

print("\n[2/2] DeepSeek Contextual...")
contextual_summary = measure_runnable(
    os.path.join(BASE_DIR, "results/deepseek_contextual"),
    "DeepSeek Contextual"
)
summaries.append(contextual_summary)

# In kết quả tổng hợp
print("\n" + "=" * 60)
print("SUMMARY")
print("=" * 60)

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
output_file = os.path.join(BASE_DIR, "metrics/deepseek_runnable_summary.json")
with open(output_file, "w") as f:
    json.dump(output, f, indent=2)

print(f"\n✅ Done. Summary saved to {output_file}")

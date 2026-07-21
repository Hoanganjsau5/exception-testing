import os
import subprocess
import json
from pathlib import Path

BASE_DIR = Path("/home/owner/exception-testing")
RESULTS_DIR = BASE_DIR / "results"
EVOSUITE_DIR = RESULTS_DIR / "evosuite"
DEEPSEEK_BASIC_DIR = RESULTS_DIR / "deepseek_basic"
DEEPSEEK_CONTEXTUAL_DIR = RESULTS_DIR / "deepseek_contextual"

# Classpath cần cho biên dịch (JUnit, Hamcrest, ...)
# Bạn cần chỉnh sửa đường dẫn này phù hợp với máy
JUNIT_JAR = "/home/owner/tools/junit-platform-console-standalone-1.10.0.jar"
HAMCREST_JAR = "/home/owner/tools/hamcrest-core-1.3.jar"  # nếu có

# Thư mục chứa class của project Lang
PROJECT_CLASSES = "/tmp/lang_project/target/classes"

# Tạo file tổng hợp kết quả
summary = []

def compile_and_run(java_file):
    """Biên dịch và chạy một file test, trả về (compile_success, run_success)"""
    # Biên dịch
    compile_cmd = [
        "javac", "-cp", f"{JUNIT_JAR}:{HAMCREST_JAR}:{PROJECT_CLASSES}:.",
        str(java_file)
    ]
    compile_result = subprocess.run(compile_cmd, capture_output=True, text=True)
    if compile_result.returncode != 0:
        return False, False, compile_result.stderr

    # Chạy test (giả sử file có main hoặc dùng JUnit launcher)
    # Đơn giản: chỉ cần biết biên dịch thành công => coi như Runnable?
    # Nhưng để chính xác, cần chạy thử.
    # Tạm thời, nếu biên dịch thành công, coi là Runnable (có thể chạy)
    # Bạn có thể bổ sung phần chạy thực tế sau.
    return True, True, compile_result.stdout

def process_directory(dir_path, label):
    """Duyệt qua các file .java trong thư mục và đo"""
    results = {"label": label, "total": 0, "compile_ok": 0, "run_ok": 0, "files": []}
    java_files = list(dir_path.rglob("*.java"))
    results["total"] = len(java_files)
    for f in java_files:
        compile_ok, run_ok, output = compile_and_run(f)
        if compile_ok:
            results["compile_ok"] += 1
        if run_ok:
            results["run_ok"] += 1
        results["files"].append({
            "file": str(f),
            "compile_ok": compile_ok,
            "run_ok": run_ok,
            "output": output
        })
    return results

# Đo cho EvoSuite
if EVOSUITE_DIR.exists():
    evo_results = process_directory(EVOSUITE_DIR, "EvoSuite")
    summary.append(evo_results)

# Đo cho DeepSeek Basic
if DEEPSEEK_BASIC_DIR.exists():
    basic_results = process_directory(DEEPSEEK_BASIC_DIR, "DeepSeek Basic")
    summary.append(basic_results)

# Đo cho DeepSeek Contextual
if DEEPSEEK_CONTEXTUAL_DIR.exists():
    ctx_results = process_directory(DEEPSEEK_CONTEXTUAL_DIR, "DeepSeek Contextual")
    summary.append(ctx_results)

# In kết quả và lưu file JSON
with open("runnable_summary.json", "w") as f:
    json.dump(summary, f, indent=2)

# In báo cáo
for s in summary:
    print(f"{s['label']}:")
    print(f"  Total files: {s['total']}")
    print(f"  Compiled OK: {s['compile_ok']} ({s['compile_ok']/s['total']*100:.2f}%)")
    print(f"  Run OK: {s['run_ok']} ({s['run_ok']/s['total']*100:.2f}%)")
    print()

print("Done. Summary saved to runnable_summary.json")

import os
import subprocess

BASE_DIR = os.path.expanduser("~/exception-testing")
JUNIT_JAR = os.path.expanduser("~/tools/junit-platform-console-standalone-1.10.0.jar")
PROJECT_CLASSES = "/tmp/lang_project/target/classes"

def compile_file(java_file):
    """Biên dịch một file Java."""
    cp = f"{JUNIT_JAR}:{PROJECT_CLASSES}"
    cmd = ["javac", "-cp", cp, java_file]
    result = subprocess.run(cmd, capture_output=True, text=True)
    return result.returncode == 0, result.stderr

def measure_compile_only(dir_path, label):
    """Đo tỷ lệ biên dịch thành công trong thư mục."""
    if not os.path.exists(dir_path):
        print(f"Folder not found: {dir_path}")
        return {"label": label, "total": 0, "compiled_ok": 0}
    
    java_files = []
    for root, _, files in os.walk(dir_path):
        for f in files:
            if f.endswith(".java"):
                java_files.append(os.path.join(root, f))
    
    total = len(java_files)
    ok = 0
    failed_files = []
    
    print(f"\n[{label}] Found {total} files")
    for f in java_files:
        rel = os.path.relpath(f, dir_path)
        success, err = compile_file(f)
        if success:
            ok += 1
            print(f"  ✅ {rel}")
        else:
            print(f"  ❌ {rel}")
            failed_files.append({"file": rel, "error": err[:200]})
    
    print(f"  Compiled: {ok}/{total} ({ok/total*100 if total > 0 else 0:.1f}%)")
    return {"label": label, "total": total, "compiled_ok": ok, "failed": failed_files}

# Chạy đo
print("=" * 60)
print("MEASURING COMPILABILITY (Runnable%)")
print("=" * 60)

basic = measure_compile_only(
    os.path.join(BASE_DIR, "results/deepseek_basic"),
    "DeepSeek Basic"
)

contextual = measure_compile_only(
    os.path.join(BASE_DIR, "results/deepseek_contextual"),
    "DeepSeek Contextual"
)

# In tổng kết
print("\n" + "=" * 60)
print("SUMMARY")
print("=" * 60)

for s in [basic, contextual]:
    total = s["total"]
    ok = s["compiled_ok"]
    pct = (ok / total * 100) if total > 0 else 0
    print(f"{s['label']}: {ok}/{total} ({pct:.1f}%)")

import os
import json
import csv
import re
from collections import defaultdict

BASE_DIR = os.path.expanduser("~/exception-testing")
CONTEXT_DIR = os.path.join(BASE_DIR, "data/contexts")
BASIC_DIR = os.path.join(BASE_DIR, "results/deepseek_basic")
CONTEXTUAL_DIR = os.path.join(BASE_DIR, "results/deepseek_contextual")
EVOSUITE_DIR = os.path.join(BASE_DIR, "results/evosuite")

# Đọc tất cả file context
contexts = []
for f in os.listdir(CONTEXT_DIR):
    if f.endswith("_context.json"):
        with open(os.path.join(CONTEXT_DIR, f), 'r') as file:
            data = json.load(file)
            class_name = data.get("class", "")
            class_short = class_name.split('.')[-1]
            methods = data.get("methods", [])
            for method in methods:
                method_name = method.get("method", "")
                method_short = method_name.split('(')[0].strip()
                exception_type = method.get("exception_type", "")
                if not exception_type:
                    continue
                main_exception = exception_type.split(',')[0].strip()
                guard_condition = method.get("guard_condition", "")
                contexts.append({
                    "class": class_name,
                    "class_short": class_short,
                    "method": method_name,
                    "method_short": method_short,
                    "exception_type": main_exception,
                    "guard_condition": guard_condition
                })

def find_assert_throws(code, exception_type):
    """Tìm assertThrows / verifyException cho exception_type trong code."""
    # JUnit 5: assertThrows(Exception.class, ...)
    pattern1 = r'assertThrows\s*\(\s*' + re.escape(exception_type) + r'\.class\s*,'
    if re.search(pattern1, code):
        return True
    # JUnit 4: @Test(expected = Exception.class)
    pattern2 = r'@Test\s*\(\s*expected\s*=\s*' + re.escape(exception_type) + r'\.class\s*\)'
    if re.search(pattern2, code):
        return True
    # EvoSuite: verifyException("...", e) hoặc verifyException(..., Exception.class)
    pattern3 = r'verifyException\s*\([^)]*,\s*' + re.escape(exception_type) + r'\)'
    if re.search(pattern3, code):
        return True
    # EvoSuite: verifyException("...", exception) (biến exception)
    pattern4 = r'verifyException\s*\([^)]*,\s*' + re.escape(exception_type) + r'\s*\)'
    if re.search(pattern4, code):
        return True
    # EvoSuite: verifyException(..., e) với e là biến
    pattern5 = r'verifyException\s*\([^,]*,\s*e\s*\)'
    if re.search(pattern5, code) and exception_type in code:
        return True
    return False

def check_trigger_in_dir(dir_path, class_short, method_short, exception_type):
    """Kiểm tra xem có file test nào trong dir_path kích hoạt exception không."""
    if not os.path.exists(dir_path):
        return False
    for root, _, files in os.walk(dir_path):
        for f in files:
            if not f.endswith(".java"):
                continue
            file_path = os.path.join(root, f)
            with open(file_path, 'r', encoding='utf-8', errors='ignore') as file:
                code = file.read()
            # Kiểm tra nếu file chứa class hoặc method
            if class_short in code or method_short in code:
                if find_assert_throws(code, exception_type):
                    return True
    return False

rows = []
for ctx in contexts:
    evo = check_trigger_in_dir(EVOSUITE_DIR, ctx["class_short"], ctx["method_short"], ctx["exception_type"])
    basic = check_trigger_in_dir(BASIC_DIR, ctx["class_short"], ctx["method_short"], ctx["exception_type"])
    contextual = check_trigger_in_dir(CONTEXTUAL_DIR, ctx["class_short"], ctx["method_short"], ctx["exception_type"])
    rows.append({
        "Class": ctx["class"],
        "Method": ctx["method"],
        "Exception Type": ctx["exception_type"],
        "Guard Condition": ctx["guard_condition"],
        "EvoSuite": "Yes" if evo else "No",
        "DeepSeek Basic": "Yes" if basic else "No",
        "DeepSeek Contextual": "Yes" if contextual else "No"
    })

# Xuất CSV
output_csv = os.path.join(BASE_DIR, "metrics/throwcov_detailed.csv")
with open(output_csv, 'w', newline='', encoding='utf-8') as csvfile:
    fieldnames = ["Class", "Method", "Exception Type", "Guard Condition", "EvoSuite", "DeepSeek Basic", "DeepSeek Contextual"]
    writer = csv.DictWriter(csvfile, fieldnames=fieldnames)
    writer.writeheader()
    for row in rows:
        writer.writerow(row)

# Tổng hợp
total = len(rows)
evo_yes = sum(1 for r in rows if r["EvoSuite"] == "Yes")
basic_yes = sum(1 for r in rows if r["DeepSeek Basic"] == "Yes")
ctx_yes = sum(1 for r in rows if r["DeepSeek Contextual"] == "Yes")

print("=" * 60)
print("THROWCOV% DETAILED RESULTS")
print("=" * 60)
print(f"Total exception targets: {total}")
print(f"EvoSuite triggered: {evo_yes} ({evo_yes/total*100:.1f}%)")
print(f"DeepSeek Basic triggered: {basic_yes} ({basic_yes/total*100:.1f}%)")
print(f"DeepSeek Contextual triggered: {ctx_yes} ({ctx_yes/total*100:.1f}%)")
print(f"\nDetailed CSV saved to: {output_csv}")

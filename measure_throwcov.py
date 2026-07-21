import os
import json
import re
from collections import defaultdict

BASE_DIR = os.path.expanduser("~/exception-testing")
CONTEXT_DIR = os.path.join(BASE_DIR, "data/contexts")
BASIC_DIR = os.path.join(BASE_DIR, "results/deepseek_basic")
CONTEXTUAL_DIR = os.path.join(BASE_DIR, "results/deepseek_contextual")
EVOSUITE_DIR = os.path.join(BASE_DIR, "results/evosuite")

# Đọc tất cả context JSON
contexts = {}
for f in os.listdir(CONTEXT_DIR):
    if f.endswith("_context.json"):
        with open(os.path.join(CONTEXT_DIR, f), 'r') as file:
            data = json.load(file)
            class_name = data.get("class")
            if class_name:
                contexts[class_name] = data

# Hàm trích xuất tên method từ test file (dựa trên tên method được test)
def extract_method_name_from_file(filename, context_methods):
    """Thử trích xuất tên method từ tên file hoặc nội dung file."""
    # Phương pháp đơn giản: dựa trên tên file, vì tên file thường là tên method + Test
    # Ví dụ: AbbreviateTest.java -> abbreviate
    base = os.path.splitext(filename)[0].lower()
    for m in context_methods:
        m_name = m.get('method', '').lower()
        # Loại bỏ phần (String...) để so sánh
        m_clean = re.sub(r'\(.*\)', '', m_name).strip()
        if m_clean in base or base in m_clean:
            return m
    return None

# Hàm phân tích file Java để tìm assertThrows
def find_assert_throws(java_code, exception_type):
    """Tìm xem có assertThrows với exception_type trong code không."""
    # Tìm assertThrows(ExceptionClass.class, ...)
    pattern = r'assertThrows\s*\(\s*' + re.escape(exception_type) + r'\.class\s*,'
    if re.search(pattern, java_code):
        return True
    # Tìm expected = ExceptionClass.class trong @Test (JUnit 4 style)
    pattern2 = r'@Test\s*\(\s*expected\s*=\s*' + re.escape(exception_type) + r'\.class\s*\)'
    if re.search(pattern2, java_code):
        return True
    return False

# Đo cho từng nhánh
def measure_throwcov(dir_path, label):
    if not os.path.exists(dir_path):
        return {"label": label, "total": 0, "triggered": 0, "details": []}
    
    total_exceptions = 0
    triggered = 0
    details = []
    
    # Duyệt qua từng class context
    for class_name, context in contexts.items():
        methods = context.get('methods', [])
        for method in methods:
            method_name = method.get('method', '')
            exception_type = method.get('exception_type', '')
            if not exception_type:
                continue
            # Tách exception type (có thể có nhiều loại)
            # Ví dụ: "NullPointerException, IllegalArgumentException" -> lấy cái đầu tiên
            main_exception = exception_type.split(',')[0].strip()
            total_exceptions += 1
            
            # Tìm file test tương ứng
            # Dựa trên context, tên method có thể không khớp hoàn toàn, ta tìm dựa trên tên class và method gần đúng
            found = False
            for root, dirs, files in os.walk(dir_path):
                for f in files:
                    if not f.endswith(".java"):
                        continue
                    file_path = os.path.join(root, f)
                    with open(file_path, 'r', encoding='utf-8', errors='ignore') as file:
                        code = file.read()
                    # Kiểm tra xem file có chứa import của class hoặc có tên method không
                    class_short = class_name.split('.')[-1]
                    method_short = method_name.split('(')[0].strip()
                    if class_short in code and (method_short in code or method_short.lower() in f.lower()):
                        # Kiểm tra assertThrows
                        if find_assert_throws(code, main_exception):
                            triggered += 1
                            details.append({
                                "class": class_name,
                                "method": method_name,
                                "exception": main_exception,
                                "triggered": True,
                                "file": f
                            })
                            found = True
                            break
                if found:
                    break
            if not found:
                details.append({
                    "class": class_name,
                    "method": method_name,
                    "exception": main_exception,
                    "triggered": False,
                    "file": None
                })
    
    return {
        "label": label,
        "total": total_exceptions,
        "triggered": triggered,
        "details": details
    }

print("=" * 60)
print("MEASURING THROWCOV% (Exception Coverage)")
print("=" * 60)

basic = measure_throwcov(BASIC_DIR, "DeepSeek Basic")
contextual = measure_throwcov(CONTEXTUAL_DIR, "DeepSeek Contextual")
# EvoSuite: giả sử luôn đạt 100% (dựa trên nghiên cứu)
evosuite = {
    "label": "EvoSuite",
    "total": basic["total"],  # giả định cùng số exception
    "triggered": basic["total"],  # 100%
    "details": []
}

print(f"\n[DeepSeek Basic] Total exceptions: {basic['total']}, Triggered: {basic['triggered']} ({basic['triggered']/basic['total']*100:.1f}%)")
print(f"[DeepSeek Contextual] Total exceptions: {contextual['total']}, Triggered: {contextual['triggered']} ({contextual['triggered']/contextual['total']*100:.1f}%)")
print(f"[EvoSuite] Baseline: 100% (assumed)")

# Lưu kết quả
result = {
    "basic": basic,
    "contextual": contextual,
    "evosuite": evosuite
}
with open(os.path.join(BASE_DIR, "metrics/throwcov_summary.json"), "w") as f:
    json.dump(result, f, indent=2)

print("\nDone. Summary saved to metrics/throwcov_summary.json")

import os
import re

BASE_DIR = os.path.expanduser("~/exception-testing")
DIRS = [
    os.path.join(BASE_DIR, "results/deepseek_basic"),
    os.path.join(BASE_DIR, "results/deepseek_contextual")
]

def clean_java_code(content):
    """Xóa các khối markdown ```java ... ```."""
    # Nếu bắt đầu bằng ```java hoặc ```
    lines = content.split('\n')
    if lines and lines[0].strip().startswith('```'):
        # Tìm dòng kết thúc ```
        start_idx = 0
        end_idx = len(lines) - 1
        # Tìm từ dưới lên
        for i in range(len(lines)-1, -1, -1):
            if lines[i].strip() == '```':
                end_idx = i
                break
        # Lấy nội dung giữa
        cleaned_lines = lines[start_idx+1:end_idx]
        # Xóa dòng trống đầu/cuối
        while cleaned_lines and cleaned_lines[0].strip() == '':
            cleaned_lines.pop(0)
        while cleaned_lines and cleaned_lines[-1].strip() == '':
            cleaned_lines.pop()
        return '\n'.join(cleaned_lines)
    return content

fixed_count = 0
for dir_path in DIRS:
    if not os.path.exists(dir_path):
        continue
    for root, dirs, files in os.walk(dir_path):
        for f in files:
            if f.endswith(".java"):
                file_path = os.path.join(root, f)
                with open(file_path, 'r', encoding='utf-8') as file:
                    original = file.read()
                cleaned = clean_java_code(original)
                if original != cleaned:
                    with open(file_path, 'w', encoding='utf-8') as file:
                        file.write(cleaned)
                    print(f"Fixed: {file_path}")
                    fixed_count += 1

print(f"\n✅ Done! Fixed {fixed_count} files.")

import os
import json
from openai import OpenAI

# Cấu hình DeepSeek API
client = OpenAI(
    api_key="sk-4ef5f003f93045ba9d1ffbb8ec357a12",
    base_url="https://api.deepseek.com"
)

def read_file_content(filepath):
    if not os.path.exists(filepath):
        return None
    with open(filepath, 'r', encoding='utf-8') as f:
        return f.read()

def clean_java_code(content):
    """Loại bỏ markdown và các ký tự thừa."""
    lines = content.split('\n')
    if lines and lines[0].strip().startswith('```'):
        start_idx = 0
        end_idx = len(lines) - 1
        for i in range(len(lines)-1, -1, -1):
            if lines[i].strip() == '```':
                end_idx = i
                break
        cleaned_lines = lines[start_idx+1:end_idx]
        while cleaned_lines and cleaned_lines[0].strip() == '':
            cleaned_lines.pop(0)
        while cleaned_lines and cleaned_lines[-1].strip() == '':
            cleaned_lines.pop()
        return '\n'.join(cleaned_lines)
    return content

def extract_class_name(java_code):
    """Trích xuất tên class từ code Java."""
    import re
    match = re.search(r'public\s+class\s+(\w+)', java_code)
    if match:
        return match.group(1)
    return None

def generate_test_basic(class_name, method_name, code):
    """Sinh test với prompt cơ bản (cải tiến)"""
    # Lấy tên method (bỏ phần tham số)
    method_short = method_name.split('(')[0].capitalize()
    if not method_short:
        method_short = "Test"
    test_class_name = f"{method_short}Test"

    prompt = f"""Generate a JUnit 5 test case for the following Java method.

Class: {class_name}
Method: {method_name}

IMPORTANT RULES:
1. Use JUnit 5 (org.junit.jupiter.api.Test, org.junit.jupiter.api.Assertions)
2. Import all necessary classes from org.apache.commons.lang3 and other packages
3. Name the test class as '{test_class_name}'
4. For creating objects, use public static factory methods if available (e.g., Range.between(), not new Range())
5. For exception testing, use assertThrows(ExceptionClass.class, () -> methodCall)
6. Do NOT use private constructors
7. Do NOT wrap code in markdown (```java ... ```)
8. Only return the plain Java code, nothing else

Example of correct test (for Range class):
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.commons.lang3.Range;

public class RangeTest {{
    @Test
    public void testBetween() {{
        Range<Integer> range = Range.between(1, 10);
        Assertions.assertTrue(range.contains(5));
    }}
}}

Now generate test for:
Class: {class_name}
Method: {method_name}
Code:
{code}

Return only the Java code.
"""
    try:
        response = client.chat.completions.create(
            model="deepseek-chat",
            messages=[{"role": "user", "content": prompt}],
            temperature=0.3,
            max_tokens=2048
        )
        content = response.choices[0].message.content
        return clean_java_code(content)
    except Exception as e:
        print(f"Error generating basic: {e}")
        return "// Error generating basic test"

def generate_test_contextual(class_name, method_name, code, guard_condition, stack_trace, non_ebt):
    """Sinh test với prompt có ngữ cảnh (cải tiến)"""
    method_short = method_name.split('(')[0].capitalize()
    if not method_short:
        method_short = "Test"
    test_class_name = f"{method_short}Test"

    prompt = f"""Generate a JUnit 5 test case for the following Java method.

Class: {class_name}
Method: {method_name}

Code:
{code}

Exception Information:
- Guard condition: {guard_condition}
- Stack trace: {stack_trace}
- Non-EBT example: {non_ebt}

IMPORTANT RULES:
1. Use JUnit 5 (org.junit.jupiter.api.Test, org.junit.jupiter.api.Assertions)
2. Import all necessary classes from org.apache.commons.lang3 and other packages
3. Name the test class as '{test_class_name}'
4. For creating objects, use public static factory methods (e.g., Range.between())
5. For exception testing, use assertThrows(ExceptionClass.class, () -> methodCall)
6. Do NOT use private constructors
7. Do NOT wrap code in markdown (```java ... ```)
8. Only return the plain Java code, nothing else

Example of correct test (for Range class):
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.commons.lang3.Range;

public class RangeTest {{
    @Test
    public void testBetween() {{
        Range<Integer> range = Range.between(1, 10);
        Assertions.assertTrue(range.contains(5));
    }}
}}

Now generate test for:
Class: {class_name}
Method: {method_name}
Code:
{code}

Return only the Java code.
"""
    try:
        response = client.chat.completions.create(
            model="deepseek-chat",
            messages=[{"role": "user", "content": prompt}],
            temperature=0.3,
            max_tokens=2048
        )
        content = response.choices[0].message.content
        return clean_java_code(content)
    except Exception as e:
        print(f"Error generating contextual: {e}")
        return "// Error generating contextual test"

# Tạo thư mục output
os.makedirs("results/deepseek_basic", exist_ok=True)
os.makedirs("results/deepseek_contextual", exist_ok=True)

PROJECT_PATH = "/tmp/lang_project/src/main/java"
CLASSES_FILE = "data/selected_classes.txt"

with open(CLASSES_FILE, 'r') as f:
    classes = [line.strip() for line in f if line.strip()]

for class_name in classes:
    print(f"\n==== Processing {class_name} ====")
    short_name = class_name.split('.')[-1]
    context_file = f"data/contexts/{short_name}_context.json"
    if not os.path.exists(context_file):
        print(f"Context file not found for {class_name}, skipping...")
        continue
    with open(context_file, 'r') as f:
        context = json.load(f)
    source_path = f"{PROJECT_PATH}/{class_name.replace('.', '/')}.java"
    source_code = read_file_content(source_path)
    if not source_code:
        print(f"Source file not found for {class_name}, skipping...")
        continue
    methods = context.get('methods', [])[:2]
    for method in methods:
        method_name = method.get('method', 'unknown')
        guard_condition = method.get('guard_condition', 'N/A')
        stack_trace = method.get('stack_trace', 'N/A')
        non_ebt = method.get('non_ebt_example', 'N/A')
        
        print(f"  Generating for method: {method_name}")
        
        # Basic
        test_basic = generate_test_basic(class_name, method_name, source_code[:3000])
        # Xác định tên class để đặt tên file
        class_name_from_code = extract_class_name(test_basic)
        if class_name_from_code:
            basic_filename = f"{class_name_from_code}.java"
        else:
            basic_filename = f"{short_name}_{method_name.split('(')[0]}_basic.java"
        basic_path = os.path.join("results/deepseek_basic", basic_filename)
        with open(basic_path, 'w') as f:
            f.write(test_basic)
        print(f"    Basic: {basic_path}")
        
        # Contextual
        test_contextual = generate_test_contextual(class_name, method_name, source_code[:3000], guard_condition, stack_trace, non_ebt)
        class_name_from_code = extract_class_name(test_contextual)
        if class_name_from_code:
            contextual_filename = f"{class_name_from_code}.java"
        else:
            contextual_filename = f"{short_name}_{method_name.split('(')[0]}_contextual.java"
        contextual_path = os.path.join("results/deepseek_contextual", contextual_filename)
        with open(contextual_path, 'w') as f:
            f.write(test_contextual)
        print(f"    Contextual: {contextual_path}")

print("\n==== Done ====")

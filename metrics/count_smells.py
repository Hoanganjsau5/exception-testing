import os
import re
import csv

def count_smells(file_path):
    """Đếm test smell trong một file Java và trả về kết quả chi tiết"""
    with open(file_path, 'r', encoding='utf-8') as f:
        content = f.read()
    
    smells = {}
    details = []
    
    # 1. Assertion Roulette: nhiều assert trong 1 test method
    test_methods = re.findall(r'@Test\s*(?:\([^)]*\))?\s*public\s+void\s+(\w+)', content)
    for method in test_methods:
        body = re.search(r'@Test.*?public\s+void\s+' + method + r'\s*\([^)]*\)\s*\{([^}]*)\}', content, re.DOTALL)
        if body:
            asserts = len(re.findall(r'assert\w+\(', body.group(1)))
            if asserts > 1:
                # Đếm số assert thay vì chỉ ghi nhận 1
                smells['AssertionRoulette'] = smells.get('AssertionRoulette', 0) + asserts
                details.append(f"AssertionRoulette: {asserts} asserts in method {method}")
    
    # 2. Magic Number: literal số trong assert
    magic_numbers = re.findall(r'assert\w+\([^,]*,\s*([0-9]+)\s*[,)]]', content)
    if magic_numbers:
        # Đếm số lượng magic number
        smells['MagicNumber'] = len(magic_numbers)
        details.append(f"MagicNumber: {len(magic_numbers)} magic numbers found")
    
    # 3. Eager Test: quá nhiều dòng trong 1 test
    for method in test_methods:
        body = re.search(r'@Test.*?public\s+void\s+' + method + r'\s*\([^)]*\)\s*\{([^}]*)\}', content, re.DOTALL)
        if body:
            lines = len(body.group(1).splitlines())
            if lines > 10:
                smells['EagerTest'] = smells.get('EagerTest', 0) + 1
                details.append(f"EagerTest: {lines} lines in method {method}")
    
    return smells, details

def scan_dir(dir_path, label, output_csv):
    """Quét thư mục và xuất kết quả chi tiết ra CSV"""
    results = []
    
    for root, _, files in os.walk(dir_path):
        for f in files:
            if f.endswith('.java'):
                file_path = os.path.join(root, f)
                smells, details = count_smells(file_path)
                
                # Lưu kết quả từng file
                if smells:
                    row = {
                        'file': f,
                        'smell': '; '.join([f"{k}: {v}" for k, v in smells.items()]),
                        'total_smells': sum(smells.values()),
                        'details': '; '.join(details)
                    }
                    results.append(row)
                else:
                    # File không có smell
                    results.append({
                        'file': f,
                        'smell': 'None',
                        'total_smells': 0,
                        'details': ''
                    })
    
    # Ghi vào file CSV
    with open(output_csv, 'w', newline='', encoding='utf-8') as csvfile:
        fieldnames = ['file', 'smell', 'total_smells', 'details']
        writer = csv.DictWriter(csvfile, fieldnames=fieldnames)
        writer.writeheader()
        for row in results:
            writer.writerow(row)
    
    # In tóm tắt
    total_files = len(results)
    total_smells = sum(r['total_smells'] for r in results)
    print(f"\n{label}:")
    print(f"  Files: {total_files}")
    print(f"  Total test smells: {total_smells}")
    print(f"  Density (smells/file): {total_smells/total_files:.2f}" if total_files > 0 else "  No files")
    print(f"  Results saved to: {output_csv}")
    
    return total_files, total_smells

print("="*60)
print("TEST SMELL DETECTION (Detailed CSV Export)")
print("="*60)

# Xuất CSV cho Basic
basic_files, basic_smells = scan_dir(
    'results/deepseek_basic',
    'DeepSeek Basic',
    'metrics/tsdetect_basic_detailed.csv'
)

# Xuất CSV cho Contextual
ctx_files, ctx_smells = scan_dir(
    'results/deepseek_contextual',
    'DeepSeek Contextual',
    'metrics/tsdetect_contextual_detailed.csv'
)

print("\n" + "="*60)
print("SUMMARY")
print("="*60)
print(f"Basic:   {basic_smells} smells / {basic_files} files = {basic_smells/basic_files:.2f} per file")
print(f"Contextual: {ctx_smells} smells / {ctx_files} files = {ctx_smells/ctx_files:.2f} per file")
print("\nDetailed results saved to CSV files in metrics/ directory.")

# Exception Test Generation: DeepSeek vs EvoSuite

## Overview

This repository contains the experimental artifacts, scripts, and evaluation results for our research on **Exceptional Behavior Test (EBT) generation** using **DeepSeek** (Large Language Model) and **EvoSuite** (Search-Based Software Testing).

The study investigates whether contextual prompting can improve the ability of LLMs to generate exception-handling unit tests and compares their performance against a traditional automated testing tool.

---

## Research Information

**Title**

> Evaluating the Effectiveness of Generating Test Cases for Exceptions:
> Comparing DeepSeek and EvoSuite

**Authors**

- Ngo Quang Sang
- Le Dinh Nhat Long
- Le Hoai Sang
- Nguyen Hoang An

**Supervisor**

Binh Nguyen Nguyen

**Institution**

FPT University

**Date**

July 2026

---

# Repository Structure

```text
exception-testing/
├── SWT301_SE1907_GROUP_06_RBL.pdf
│
├── data/
│   ├── selected_classes.txt
│   └── contexts/
│
├── prompts/
│   ├── basic_prompt.txt
│   └── contextual_prompt.txt
│
├── results/
│   ├── evosuite/
│   ├── deepseek_basic/
│   └── deepseek_contextual/
│
├── metrics/
│   ├── runnable_summary.json
│   ├── throwcov_detailed.csv
│   ├── tsdetect_basic_detailed.csv
│   └── tsdetect_contextual_detailed.csv
│
├── scripts/
│   ├── run_deepseek.py
│   ├── run_evosuite_all.sh
│   ├── fix_markdown.py
│   ├── measure_runnable_v2.py
│   ├── measure_throwcov_detailed.py
│   └── count_smells.py
│
├── README.md
└── LICENSE
```

---
# Research Report

The full research report is available as:
📄 SWT301_SE1907_GROUP_06_RBL.pdf

## Contents of the report

| Section | Description |
| :--- | :--- |
| 1. Introduction | Background, Problem Statement, Research Aim & Objectives |
| 2. Literature Review | Existing research on SBST, LLM-based testing, and research gaps |
| 3. Research Scope | Research Questions and Scope of the Study |
| 4. Approach & Method | Experimental design, data preparation, tools, prompt design, execution |
| 5. Results | Runnable%, ThrowCov%, Statistical Analysis, Test Smells |
| 6. Discussion | Answers to Research Questions, Why Contextual Prompts Help |
| 7. Limitations | Threats to Validity |
| 8. Conclusions | Key findings, Recommendations, Future Work |
| Appendices | Prompt templates, detailed results, replication package. |
# Experimental Design
## Dataset

- Benchmark: **Defects4J v2.0.0**
- Programming language: Java
- Number of selected classes: 10
- Exception types:
  - Checked exceptions
  - Unchecked exceptions
- Exception structures:
  - `throw`
  - `throws`
  - `try-catch`

---

## Experimental Branches

| Branch | Method | Description |
|---------|--------|-------------|
| G1 | EvoSuite 1.2.0 | Traditional SBST baseline |
| G2 | DeepSeek Basic | Source code only |
| G3 | DeepSeek Contextual | Source code + stack trace + guard condition + non-EBT example |

---

## Evaluation Metrics

The generated test suites are evaluated using:

- **Runnable%**
  - Percentage of generated tests that compile and execute successfully.

- **ThrowCov%**
  - Percentage of target exception throw statements successfully triggered.

- **Test Smells**
  - Assertion Roulette
  - Eager Test
  - Magic Number

- **Smell Density**
  - Number of smells per generated test suite.

---

# Requirements

## Operating System

- Ubuntu 22.04 LTS
- Windows + WSL2 (recommended)

## Java

OpenJDK 11

## Python

Python 3.8+

Required packages

```bash
pip install openai pandas scipy
```

## Additional Tools

- Maven
- Defects4J v2.0.0
- EvoSuite 1.2.0
- JUnit 5

---

# Setup

Clone the repository

```bash
git clone <repository-url>

cd exception-testing
```

Install Python dependencies

```bash
pip install openai pandas scipy
```

Set DeepSeek API Key

Linux

```bash
export DEEPSEEK_API_KEY=YOUR_API_KEY
```

Windows PowerShell

```powershell
$env:DEEPSEEK_API_KEY="YOUR_API_KEY"
```

---

# Running the Experiments

## 1. Generate tests with DeepSeek

```bash
python scripts/run_deepseek.py
```

This generates:

- Basic Prompt results
- Contextual Prompt results

---

## 2. Remove Markdown wrappers

```bash
python scripts/fix_markdown.py
```

---

## 3. Generate EvoSuite baseline

```bash
bash scripts/run_evosuite_all.sh
```

---

## 4. Evaluate Runnable%

```bash
python scripts/measure_runnable_v2.py
```

---

## 5. Evaluate Throw Coverage

```bash
python scripts/measure_throwcov_detailed.py
```

---

## 6. Detect Test Smells

```bash
python scripts/count_smells.py
```

---

# Results

The experimental results obtained in this study are summarized below.

| Metric | EvoSuite | DeepSeek Basic | DeepSeek Contextual |
|---------|----------|----------------|----------------------|
| Runnable% | 100.0% | 88.2% | 82.4% |
| ThrowCov% | 100.0% | 69.4% | 86.1% |
| Test Smells | ~1200+ | 83 | 31 |
| Smell Density | ~60 | 4.88 | 1.82 |

---

# Key Findings

- EvoSuite achieved the highest Runnable% and ThrowCov% on the selected dataset.

- Contextual prompting increased ThrowCov from **69.4%** to **86.1%**.

- Contextual prompting reduced detected test smells by approximately **62.7%**.

- Adding contextual information improved exception reasoning but slightly reduced compilation success.

---

# Reproducibility

To reproduce the experiments:

1. Install Java 11
2. Install Defects4J
3. Install EvoSuite
4. Configure the DeepSeek API key
5. Run the scripts in the order described above

All evaluation scripts are included in the `scripts/` directory.

---

# Limitations

This repository reflects the experimental setup described in our research.

Current limitations include:

- Evaluation on a subset of Defects4J classes
- DeepSeek used without fine-tuning
- Non-deterministic LLM outputs
- Custom Python implementation for part of the test smell analysis

---

# Citation

If you use this repository in your research, please cite:

```text
Ngo Quang Sang,
Le Dinh Nhat Long,
Le Hoai Sang,
Nguyen Hoang An.

Evaluating the Effectiveness of Generating Test Cases for Exceptions:
Comparing DeepSeek and EvoSuite.

FPT University, 2026.
```

---

# License

This project is released for **academic and research purposes**.

Please appropriately acknowledge the authors if you use any part of this repository.

---

# Acknowledgments

We would like to thank

- Binh Nguyen Nguyen
- The Defects4J Team
- The EvoSuite Team
- The authors of exLong
- The DeepSeek Team

<div align="center">

  <img src="moneyflow_icon.png" alt="MoneyFlow Pro Logo" width="130" style="margin-bottom: 15px;" />

  # 💸 MoneyFlow Pro
  
  **An intuitive, elegant, and secure desktop personal finance & cash flow tracking suite.**

  [![Java](https://img.shields.io/badge/Java-JDK_19+-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
  [![GUI](https://img.shields.io/badge/GUI-Java_Swing-007396?style=for-the-badge&logo=java&logoColor=white)](https://docs.oracle.com/javase/tutorial/uiswing/)
  [![Platform](https://img.shields.io/badge/Platform-Windows_x64-0078D6?style=for-the-badge&logo=windows&logoColor=white)](https://github.com/UnnamedPeople-Chin/Project-PBO-MoneyFlow/releases)
  [![License](https://img.shields.io/badge/License-MIT-blue.svg?style=for-the-badge)](LICENSE)
  [![Status](https://img.shields.io/badge/Build-Passing-brightgreen?style=for-the-badge)](https://github.com/UnnamedPeople-Chin/Project-PBO-MoneyFlow)

  <p align="center">
    <a href="https://github.com/UnnamedPeople-Chin/Project-PBO-MoneyFlow/releases"><strong>Download Windows Installer »</strong></a>
    <br />
    <br />
    <a href="#-key-features">Key Features</a> •
    <a href="#-visual-previews">Visual Previews</a> •
    <a href="#-system-architecture--tech-stack">Tech Stack</a> •
    <a href="#-getting-started">Getting Started</a> •
    <a href="#-team--credits">Team</a>
  </p>

</div>

---

## 📌 Executive Summary

**MoneyFlow Pro** is an offline-first desktop personal accounting solution engineered to simplify daily financial discipline. Developed as an exemplary Object-Oriented Programming (PBO) project, it tackles manual budget mismanagement through real-time balance calculations, custom transaction tagging, and 3D charts. User privacy is safeguarded natively through local-file serialization without cloud tracking.

---

## ✨ Visual Previews

<table>
  <tr>
    <td width="50%" align="center">
      <b>Dashboard & 3D Charts</b>
      <br/><br/>
      <img src="docs/dashboard.png" alt="MoneyFlow Pro dashboard with balance cards, a 3D bar chart and a 3D pie chart" style="border-radius: 8px; box-shadow: 0 4px 14px rgba(0,0,0,0.1);" />
      <br/>
      <em>Income, expense, and balance totals with 3D bar and pie charts by category.</em>
    </td>
    <td width="50%" align="center">
      <b>Transaction List</b>
      <br/><br/>
      <img src="docs/transactions.png" alt="MoneyFlow Pro transaction list with month and year filters" style="border-radius: 8px; box-shadow: 0 4px 14px rgba(0,0,0,0.1);" />
      <br/>
      <em>Every transaction in one table, filtered by month and year.</em>
    </td>
  </tr>
</table>

---

## 🚀 Key Features

### 💰 Transaction & Ledger Management
- **Instant Entry**: Log daily incomes and expenses with a date, a short description, and Rupiah formatting.
- **Dynamic Categorization**: Group finances with pre-configured icons/emojis (Food, Bills, Education, Investments).

### 📊 Rich 3D Visual Analytics
- **3D Expense Breakdown**: High-contrast 3D pie charts indicating spending distribution.
- **Category Comparison**: 3D bar charts comparing income and expenses by category, with month and year filters.

### 🔒 Privacy-First Local Persistence
- **Zero Cloud Leak**: Full offline autonomy powered by robust CSV serialization.
- **Portable Data**: Plain CSV files that are easy to back up and inspect, with no database drivers.
- **Report Export**: Save a financial report as an HTML file.

### 📦 Production Windows Installer
- **Turnkey Setup**: Includes a pre-compiled Windows executable (`.exe`) powered by Inno Setup with desktop shortcuts and uninstallation wizards.

---

## 🛠️ System Architecture & Tech Stack

```mermaid
graph LR
    A[Desktop User] -->|GUI Events| B[Java Swing View Layer]
    B -->|Actions & Models| C[Controller & Finance Business Logic]
    C -->|Chart Datasets| D[Custom Java 2D Chart Panels]
    C -->|Read / Write| E[CSV Storage Engine - data.csv]
```

| Layer | Technologies & Tools |
|---|---|
| **Core Language** | Java (JDK 19 or higher) |
| **GUI Framework** | Java Swing / AWT with custom-painted components |
| **Data Visualization** | Custom 3D pie and bar charts drawn with Java 2D (no chart library) |
| **Persistence** | Flat-File CSV Serialization Engine |
| **Packaging & Distribution** | Inno Setup Compiler (Stand-alone `.exe` Installer) |

---

## 📂 Project Directory Structure

```text
├── src/                             # Java source files
├── dist/                            # Compiled binaries & runnable artifacts
├── dist-installer/                  # Generated Windows installation packages
├── docs/                            # README screenshots
├── emojis/                          # Category icon assets
├── categories.csv                   # Category configuration dataset
├── data.csv                         # Local transactions database
├── build_jar.bat                    # Automation batch script to build JAR
├── build_app_image.bat              # Automation script for JPackage bundle
├── moneyflow_installer.iss          # Inno Setup compilation script
└── README.md                        # Documentation
```

---

## 💻 Getting Started

### Prerequisites
- [Java Development Kit (JDK) 19+](https://www.oracle.com/java/technologies/downloads/) installed and added to `PATH`.

### Quick Run (Source Code)
```bash
# 1. Clone repository
git clone https://github.com/UnnamedPeople-Chin/Project-PBO-MoneyFlow.git
cd Project-PBO-MoneyFlow

# 2. Build executable JAR
build_jar.bat

# 3. Launch application
java -jar MoneyFlow.jar
```

---

## 👥 Team & Credits

This project was developed collaboratively by the **PBO Engineering Team**:

<table>
  <tr>
    <td align="center" width="130px">
      <a href="https://github.com/UnnamedPeople-Chin">
        <img src="https://github.com/UnnamedPeople-Chin.png?size=90" width="90px;" alt="Jizdan Yuflikh R" style="border-radius: 50%;" /><br />
        <sub><b>Jizdan Yuflikh R</b></sub>
      </a><br />
      <sub>Lead Developer</sub>
    </td>
    <td align="center" width="130px">
      <a href="https://github.com/kfknfs">
        <img src="https://github.com/kfknfs.png?size=90" width="90px;" alt="Kafka Nafisa" style="border-radius: 50%;" /><br />
        <sub><b>Kafka Nafisa</b></sub>
      </a><br />
      <sub>UI/UX & Testing</sub>
    </td>
    <td align="center" width="130px">
      <a href="https://github.com/nzrlfrrs">
        <img src="https://github.com/nzrlfrrs.png?size=90" width="90px;" alt="Nazriel Farras" style="border-radius: 50%;" /><br />
        <sub><b>Nazriel Farras</b></sub>
      </a><br />
      <sub>Core Logic</sub>
    </td>
    <td align="center" width="130px">
      <a href="https://github.com/anisaaulia">
        <img src="https://github.com/anisaaulia.png?size=90" width="90px;" alt="Anisa Aulia" style="border-radius: 50%;" /><br />
        <sub><b>Anisa Aulia</b></sub>
      </a><br />
      <sub>Documentation & QA</sub>
    </td>
  </tr>
</table>

- **Lecturer / Mentor**: Bapak Arif Fitra Setyawan S.Pd., M.Kom.
- **Institution**: Politeknik Negeri Semarang (POLINES)

---
<div align="center">
  <sub>© 2026 MoneyFlow Pro. Designed with precision and clean architecture.</sub>
</div>

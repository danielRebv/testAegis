# 🚀 Enterprise Test Automation Framework

![Java](https://img.shields.io/badge/Java-21-red)
![Selenium](https://img.shields.io/badge/Selenium-4.x-brightgreen)
![Cucumber](https://img.shields.io/badge/Cucumber-BDD-green)
![Gradle](https://img.shields.io/badge/Build-Gradle-blue)
![LambdaTest](https://img.shields.io/badge/Cloud-LambdaTest-purple)
![Status](https://img.shields.io/badge/Status-Production%20Ready-success)

---

## 📌 Overview

Enterprise-grade E2E automation framework built with:

- Selenium WebDriver 4
- Cucumber (BDD)
- JUnit 5
- Gradle
- Extent Reports
- YAML-based multi-environment configuration
- Local & Cloud execution (LambdaTest)

Designed for scalability, CI/CD integration, and team collaboration.

---

## 🧠 Architecture Principles

This framework follows:

- ✅ Clean Architecture
- ✅ SOLID principles
- ✅ Factory Pattern (Driver management)
- ✅ ThreadLocal WebDriver
- ✅ Environment-based configuration (YAML)
- ✅ Parallel execution ready
- ✅ CI/CD friendly
- ✅ Cloud-ready execution
- ✅ Selenoid integration (In progress)

---

## 🏗 Project Structure

src
└── test
├── config → Environment configuration (YAML loader)
├── core → Base classes
├── driver → DriverFactory + Execution handling
├── hooks → Test lifecycle management
├── pages → Page Object Model
├── utils.reporting → Extent custom listener
├── runners → TestRunner
├── stepsdefinitions → Cucumber step definitions
└── resources
├── config → qa.yaml / dev.yaml / prod.yaml
└── features → .feature files



---

## 🌎 Multi-Environment Support

Each environment is defined via YAML:

resources/config/
qa.yaml
dev.yaml
prod.yam


### Example

yaml
environment: QA
baseUrl: https://www.google.com
browser: chrome
execution: local

timeouts:
  implicit: 5
  explicit: 10

Switch environments dynamically at runtime:

-Denv=qa
-Denv=prod

🧪 Test Execution
🔹 Local Execution (Single Thread)

gradle localSingle -Denv=qa -Dtags="@smoke"

🔹 Local Parallel Execution

gradle localParallel -Denv=qa -Dthreads=3

🔹 Remote Execution (LambdaTest)

gradle remoteSingle -Denv=prod

🔹 Remote Parallel Execution

gradle remoteParallel -Denv=qa -Dthreads=5

☁️ Cloud Execution (LambdaTest)

Environment variables required:

LT_USERNAME
LT_ACCESS_KEY

Dynamic build naming implemented:
Framework-QA-REMOTE-2026-02-14

Each test scenario is dynamically named in LambdaTest dashboard.

📊 Reporting
- Extent Reports (HTML)
- Screenshot attached per step
- Execution metadata:
- Environment
- Browser
- Execution type
- Duration

Reports location:

/reports/

🔄 CI/CD Ready

- Compatible with:
- GitHub Actions
- utils.azure DevOps
- Jenkins

Supports:

- Dynamic environments
- Dynamic tags
- Parallel configuration
- Remote execution
- Build metadata injection

🧩 Design Highlights

- DriverFactory pattern
- ExecutionType enum
- BrowserType enum
- ConfigLoader (SnakeYAML)
- EnvironmentConfig model
- Custom Cucumber listener (Extent)
- Thread-safe execution
- Clean console logging

🚀 Future Improvements

 - Docker containerization
 - Allure integration
 - API + UI unified framework
 - Test Data Builder pattern
 - Contract testing integration
 - utils.azure Test Plans integration



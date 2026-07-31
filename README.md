# AutoCFD 自动化计算流体力学平台 | Automated CFD Platform

[![GitHub stars](https://img.shields.io/github/stars/Robinzh2023/AutoCFD.svg?style=social&label=Stars)](https://github.com/Robinzh2023/AutoCFD)
[![License: GPL v3](https://img.shields.io/badge/License-GPLv3-blue.svg)](./LICENSE)

**AutoCFD** is an open-source platform that automates computational fluid dynamics (CFD) workflows — enabling automated task scheduling, result visualization, and point-cloud data processing for industrial CFD applications. 自动化工业计算流体力学工作流。

---

## Table of Contents | 目录

- [Features](#features)
- [Architecture](#architecture)
- [Quick Start](#quick-start)
- [Project Structure](#project-structure)
- [Tech Stack](#tech-stack)
- [Contributing](#contributing)
- [License](#license)

---

## Features | 主要特性

- **[✅] Automated CFD Task Management** — 自动化 CFD 仿真任务调度与管理
- **Web Admin Portal** — 基于 eladmin 的可视化后台管理，支持角色权限、实时监控
- **Point Cloud Processing** — 点云数据处理与分析 (autoCFD)
- **Image/Simulation Monitoring** — 实时图像与物理模拟监控
- **Multi-tier Architecture** — Vue.js frontend + Spring Boot backend + Python CFD tools

---

## Architecture | 系统架构

```
┌──────────────────┐     ┌─────────────────────┐     ┌──────────────────┐
│   autocfd-front  │◄───▶│ autoCFD Backend     │────▶│  cfd-api-tool    │
│   Vue.js SPA     │ REST│ Spring Boot + JPA   │ REST│  Python CFD SDK  │
│   Element UI     │ APIs│ JWT Auth / Redis    │ APIs│  PointCloud /    │
│                 └─────▶│ eladmin modules     │────▶│  Real-time monitor│
└──────────────────┘     └─────────────────────┘     └──────────────────┘
```

### Sub-modules | 子模块

| Name              | Tech                  | Description                            |
|-------------------|-----------------------|----------------------------------------|
| `autocfd-backend` | Java Spring Boot/JPA  | Server-side: task management, auth, admin |
| `autocfd-front`   | Vue.js 2.x / Element UI | Client-side dashboard & visualization |
| `cfd-api-tool`    | Python 3.8+          | CFD calculation toolkit              |

---

## Quick Start | 快速开始

### 1. Backend / 后端

```bash
cd autocfd-backend/autoCFD-20231128_new/

# Import SQL schema (choose MySQL or PostgreSQL)
mysql -u root -p < sql/eladmin.sql          # MySQL
# OR: psql -U postgres -d eladmin < sql/eladmin.sql  # PostgreSQL

# Build & run
mvn clean package -DskipTests
java -jar target/eladmin-system.jar
```

The backend listens on `http://localhost:8080`.  
默认端口 `8080`，访问 `http://localhost:8080/swagger-ui.html` 查看 API。

### 2. Frontend / 前端

```bash
cd autocfd-front/eladmin-web-newfront/

npm install
npm run dev        # Development — http://localhost:9527
npm run build      # Production build → dist/
```

Update `.env` to point to your backend API URL.  
编辑 `.env` 文件设置后端服务器地址。

### 3. CFD API Tool / Python 计算工具 (optional)

```bash
cd cfd-api-tool/cfd-api-tool-master/

pip install -r requirements.txt
python main.py                 # run default workflow
python photo2point/example.py  # point cloud demo
```

---

## Project Structure | 项目结构

```
cfdproject/
├── autoCFD-backend/               # Backend: Spring Boot + eladmin
│   └── autoCFD-20231128_new/
│       ├── pom.xml                # Maven parent
│       ├── sql/                   # Database scripts (MySQL / PostgreSQL)
│       ├── eladmin-system/        # Core app module (start here)
│       ├── eladmin-common/        # Shared utilities & annotations
│       ├── eladmin-generator/     # Code generator
│       └── eladmin-tools/         # Third-party: file storage, email...
├── autocfd-front/                 # Frontend: Vue.js SPA
│   └── eladmin-web-newfront/
├── cfd-api-tool/                  # Python CFD calculation toolkit
│   └── cfd-api-tool-master/
```

---

## Contributing | 贡献指南

We welcome all contributions! See [CONTRIBUTING.md](./CONTRIBUTING.md).  
**我们欢迎各种形式的贡献！详情请见 [CONTRIBUTING.md](./CONTRIBUTING.md)。**

---

## FAQ / 常见问题

| Question | Answer |
|----------|--------|
| Q: What Java version is required? | A: JDK 11 recommended |
| Q: How to switch DB from MySQL to PG? | A: Modify `application.yml` profiles (dev/prod) |
| Q: Do I need Python for CFD tooling? | A: Only if using the Python module; not needed for core back/front |

---

## License | 开源协议

This project is licensed under [GNU GPL v3](./LICENSE).  
See LICENSE file for terms.

---

*AutoCFD — Automate your CFD workflows, accelerate research & production.*

<br>

---

*项目地址：https://github.com/Robinzh2023/AutoCFD · 联系方式：robin.zhang.sh@gmail.com*

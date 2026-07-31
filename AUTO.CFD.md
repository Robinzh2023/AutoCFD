# AutoCFD — Automated Computational Fluid Dynamics Platform | 自动化计算流体力学平台

## Overview | 项目简介

AutoCFD is an open-source platform for automating computational fluid dynamics (CFD) simulations. The backend manages simulation tasks, user authentication, and resource scheduling via a web admin portal. The frontend provides an interactive dashboard for monitoring and controlling CFD workloads through point-cloud data analysis and visual results rendering.

**核心功能：**
- 基于 Vue.js + Spring Boot 的前后端分离架构
- 自动化 CFD 仿真任务调度与管理（支持网格化与点云数据处理）
- 用户权限系统、角色管理、在线监控
- Python CFD 计算工具集：点云处理、实时图像监控、物理模拟
- eladmin 后台管理系统，快速配置和运维

> The backend is built on top of the [eladmin](https://github.com/elunez/eladmin) admin framework. We encourage you to check it out for a generic low-code admin platform if AutoCFD's CFD-specific features aren't what you need.

---

## Architecture | 架构概览

```
┌──────────────────────┐     ┌──────────────────┐     ┌─────────────────┐
│   autocfd-front      │     │ autocfd-backend   │     │  cfd-api-tool   │
│   Vue.js SPA         │────▶│ Spring Boot + JPA │────▶│  Python CFD SDK  │
│   Element UI + Axios │     │ eladmin           │     │  PointCloud /    │
│   REST API client    │     │ JWT Auth          │     │  Photo2Point /   │
└──────────────────────┘     │ Redis Cache       │     │  Shock Monitor    │
                             └──────────────────┘     └─────────────────┘
```

---

## Quick Start | 快速开始

### Prerequisites | 前置条件
- **JDK 11+** (backend)
- **Maven 3.6+** (backend build)  
- **Node.js 14+ / npm** (frontend)
- **Python 3.8+** (API tool, optional)
- **MySQL 5.7+ or PostgreSQL** (database)

### Backend | 后端

```bash
cd autocfd-backend/autoCFD-20231128_new/

# Import the database schema (see sql/ folder for MySQL / PostgreSQL scripts)
# Then build:
mvn clean package -DskipTests
java -jar eladmin-system/target/eladmin-system.jar
```

The backend API is served at `http://localhost:8080`.

### Frontend | 前端

```bash
cd autocfd-front/autocfd-front-new/

npm install
npm run dev    # starts on http://localhost:9527
npm run build  # production build to dist/
```

Update your backend API URL in the frontend `.env` config.

### CFD API Tool | CFD 计算工具 (可选)

```bash
cd cfd-api-tool/cfd-api-tool-master/
pip install -r requirements.txt
python main.py    # or python test.py for examples
```

---

## Tech Stack | 技术栈

| Layer       | Technologies                                          |
|-------------|-------------------------------------------------------|
| Frontend    | Vue.js 2.x, Element UI, Vuex, Axios, Webpack          |
| Backend     | Spring Boot 2.1+, Spring Security, JWT, MyBatis/JPA   |
| Database    | MySQL / PostgreSQL                                    |
| Cache       | Redis                                                 |
| CFD Tooling | Python, NumPy, PointCloud processing                  |

---

## Project Structure | 项目结构

```
cfdproject/
├── autocfd-backend/          ← Backend: Spring Boot (eladmin-based)
│   └── autoCFD-20231128_new/
│       ├── pom.xml           ← Maven parent POM
│       ├── sql/              ← Database scripts
│       ├── eladmin-system/   ← Core application module
│       ├── eladmin-common/   ← Common utilities & config
│       ├── eladmin-generator/← Code generator module
│       └── eladmin-tools/    ← Third-party integrations (email, cloud)
├── autocfd-front/            ← Frontend: Vue.js SPA
│   └── autocfd-front-new/
├── cfd-api-tool/             ← Python CFD calculation toolkit
│   └── cfd-api-tool-master/  ← Image processing, ShockMonitor, etc.
├── .gitignore                ← Excludes build artifacts, IDE files, secrets
├── CONTRIBUTING.md           ← How to contribute (this file)
└── AUTO.CFD.md               ← README (you're reading it!)
```

---

## License | 开源协议

This project is dual-licensed:
- **Your custom terms** — see LICENSE file in the root directory  
- For eladmin's original code (the admin framework layer), Apache License 2.0 applies per their original repos.

---

## Contribution Guidelines | 贡献指南

See [CONTRIBUTING.md](./CONTRIBUTING.md) for details.

### Ways to contribute:
1. **Bug reports** — Open an Issue describing the problem
2. **Code contributions** — Fork → branch → PR with clear description
3. **Documentation** — Fix typos, add examples, translate
4. **Feature requests** — Share your use case!

---

## Community & Contact | 社区与联系方式

- **Issues**: https://github.com/Robinzh2023/AutoCFD/issues
- **Discussions**: Open a thread for questions or ideas
- **Maintainer**: Robin Zhang (robin.zhang.sh@gmail.com)

---

## Acknowledgments | 致谢

- [eladmin](https://github.com/elunez/eladmin) — the awesome admin framework foundation
- [OpenAI / Community contributors](https://github.com/Robinzh2023/AutoCFD/graphs/contributors)

---

*We welcome contributions from CFD researchers, developers, and the open-source community. Together we can make automated simulation more accessible!* | **我们欢迎来自计算流体力学研究者和开源社区的贡献，一起让自动化仿真更加普及！**

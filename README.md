# 计算机网络知识体系交互式展示系统

## 项目简介
本项目为《网络实习》课程设计，围绕计算机网络核心知识体系，设计并实现了一个集协议原理可视化、综合网络场景模拟、五层模型知识库及知识图谱于一体的交互式学习系统。系统旨在通过动态演示和用户交互，帮助学习者深入理解 TCP/IP 协议栈、路由转发、DNS 解析、ARP 以及 HTTP 通信过程。

## 技术栈
- **后端框架**：Spring Boot 3.2.0
- **前端模板**：Thymeleaf
- **数据库**：SQLite（通过 Hibernate + sqlite-jdbc）
- **前端UI**：Bootstrap 5.3、Font Awesome 6、ECharts 5.5
- **构建工具**：Maven
- **JDK 版本**：17

## 环境配置
- 操作系统：Windows / macOS / Linux
- JDK 17 或更高版本
- Maven 3.6+
- Git（用于克隆仓库）

## 安装依赖方法
1. 克隆本仓库到本地：
   ```bash
   git clone https://github.com/network-practice-2026/2023011561-yangwanting.git
   cd 2023011561-yangwanting/network-demo
   ```
2. 使用Maven下载依赖：
   ```bash
   mvn clean install
   ```

## 启动运行方法
1. 在IDE（如IntelliJ IDEA）中运行com.netlab.NetworkApplication类的main方法
2. 或使用命令行：
   ```bash
   mvn spring-boot:run
   ```
3. 启动成功后，在浏览器中访问：http://localhost:8080

## 主要功能
1. TCP 三次握手与四次挥手：逐步演示 SYN、SYN+ACK、ACK、FIN 报文传递，动态更新客户端/服务器 TCP 状态表。
2. 路由转发：模拟两个不同网段（192.168.1.0/24 和 192.168.2.0/24）之间的数据包转发，展示路由表查询过程和路径高亮。
3. 综合网络场景模拟：完整还原 H1 访问 www.abc.com 的 18 步通信过程（ARP、DNS 递归、TCP 握手、HTTP 请求），动态展示交换机 MAC 表、H1 的 ARP 表及拓扑图路径高亮。
4. 五层模型知识库：对应用层、传输层、网络层、数据链路层、物理层的知识点进行增删改查、模糊搜索和分页，数据持久化存储于 SQLite。
5. 知识图谱：基于 ECharts 构建层次化知识图谱，展示计算机网络各层协议、设备及概念之间的关系，点击节点可查看详情。

## 页面截图

### 首页导航
![首页导航](network-demo/screenshots/index.png)

### TCP 三次握手与四次挥手
![TCP 三次握手](network-demo/screenshots/tcp.png)

### 路由转发
![路由转发](network-demo/screenshots/route.png)

### 综合场景模拟
![综合场景模拟](network-demo/screenshots/scenario.png)

### 五层模型知识库
![五层模型知识库](network-demo/screenshots/knowledge.png)

### 知识图谱
![知识图谱](network-demo/screenshots/graph.png)

## 数据库说明
系统使用 SQLite 数据库，数据库文件为 network.db（位于项目根目录）。首次运行时，Hibernate 会自动创建表 knowledge_point，并通过 CommandLineRunner 预置各层知识点数据。您也可以使用数据库管理工具（如 IDEA Database）直接查看和编辑数据。

## 版权与引用
本项目为课程实习作品，仅供学习交流。部分图标来自 Font Awesome 和 Emoji，ECharts 使用 Apache 2.0 协议。

# 宿舍管理系统（DormitoryMS）

一个基于 JSP/Servlet + JDBC 的简易宿舍管理系统，支持宿舍楼管理、宿舍管理、学生管理、缺勤登记与查询、迁出登记与查询、管理员登录等功能。

- **项目名称**: dormitoryms
- **作者**: 田梓铭（20232066）、廖培坤（20232044）、李松涛（20232096）

---

## 功能概览
- **系统管理员**: 登录、宿舍楼管理、宿舍管理员管理、学生管理等
- **宿舍管理员**: 学生入住与迁出登记、缺勤登记与查询
- **查询统计**: 缺勤记录、迁出记录

---

## 技术栈
- **后端**: Java 8+, JSP/Servlet
- **数据库**: MySQL 8.x（JDBC）
- **依赖**:
  - JDBC 驱动：`web/WEB-INF/lib/mysql-connector-java-8.0.15.jar`
  - JSTL：`web/WEB-INF/lib/jstl.jar`, `web/WEB-INF/lib/standard.jar`
  - JSON 处理：`json-lib` 及其依赖
- **容器**: Apache Tomcat 8.5/9.x
- **构建/IDE**: IntelliJ IDEA 或 Eclipse（本项目为传统 Web 工程结构）

---

## 目录结构
```
dormitoryms/
  ├─ src/com/southwind/...            # 业务代码（controller/dao/service/entity/util 等）
  ├─ web/                             # Web 根目录
  │   ├─ *.jsp                        # 页面
  │   ├─ WEB-INF/web.xml              # Servlet 映射与配置
  │   └─ WEB-INF/lib/*.jar            # 运行时依赖
  └─ lib/                             # 额外的 JavaEE 规范 JAR（供编译）
```

---

## 环境要求
- JDK 8 或以上
- MySQL 8.x（或兼容版本）
- Apache Tomcat 8.5/9.x
- IDE（推荐 IntelliJ IDEA）

---

## 数据库配置
数据库连接在以下位置配置：
- `src/com/southwind/util/JDBCUtil.java`

请根据实际环境修改：数据库地址、库名、用户名与密码。例如：
```java
// com.southwind.util.JDBCUtil
private static final String URL = "jdbc:mysql://localhost:3306/dormitoryms?useSSL=false&serverTimezone=UTC&characterEncoding=utf8";
private static final String USERNAME = "root";
private static final String PASSWORD = "your_password";
```

如仓库未提供 SQL 初始化脚本，请先在 MySQL 中创建数据库 `dormitoryms`，并根据实体与 DAO 实现创建相应数据表（可参考 `src/com/southwind/entity/` 与 `src/com/southwind/dao/impl/`）。

---

## 运行步骤（Tomcat 部署）
1. 在 IDE 中导入本项目为“已有源码”或“Web 应用”
2. 确认 `Project SDK` 为 JDK 8+，并将 Tomcat 配置为应用服务器
3. 确认依赖 JAR 位于 `web/WEB-INF/lib/`（IDE 部署时会自动打包）
4. 配置 `JDBCUtil` 中的数据库连接信息，并确保 MySQL 正常运行
5. 配置 Tomcat 部署工件：将 `web` 目录作为 Web 根部署
6. 启动 Tomcat（默认端口 8080）：
   - 访问 `http://localhost:8080/`（按 IDE 的上下文路径设置，若配置了应用上下文，比如 `/dormitoryms`，则访问 `/dormitoryms/login.jsp`）
7. 首次登录的账号请参考系统管理员或宿舍管理员表中的初始数据

---

## 主要页面与入口
- `web/login.jsp`: 登录页
- `web/systemadmin.jsp`: 系统管理员首页
- `web/dormitoryadmin.jsp`: 宿舍管理员首页
- 其他功能页：`studentmanager.jsp`、`buildingmanager.jsp`、`dormitorymanager.jsp`、`absentregister.jsp`、`absentrecord.jsp`、`moveoutregister.jsp`、`moveoutrecord.jsp` 等

Servlet 映射见：`web/WEB-INF/web.xml`

---

## 常见问题
- **无法连接数据库**: 检查 `JDBCUtil` 的 URL、账号密码、数据库名称，以及 MySQL 是否允许本机连接
- **JAR 冲突/类找不到**: 确认依赖均放置在 `WEB-INF/lib/` 下且版本一致；避免容器全局库与项目库冲突
- **中文乱码**: 确认 JSP、过滤器和数据库连接均设置为 UTF-8，JDBC URL 中包含 `characterEncoding=utf8` 与 `serverTimezone`

---

## 许可
本项目用于学习与演示，若需商用或二次分发，请联系作者取得授权。

---

## 作者
- 田梓铭（20232066）
- 廖培坤（20232044）
- 李松涛（20232096） 
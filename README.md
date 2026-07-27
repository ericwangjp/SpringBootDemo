# SpringBootDemo

一个基于 **Spring Boot 4 + MyBatis-Plus + Aiven MySQL** 的产品查询演示项目，适合 Java / Spring Boot 初学者学习和参考。

## 功能

- 查询产品列表 — `GET /api/products/list`
- 按名称模糊查询产品 — `GET /api/products/queryByName?name=键盘`

## 技术栈

| 组件 | 版本 |
|------|------|
| Spring Boot | 4.1.0 |
| Java | 17 |
| MyBatis-Plus | 3.5.15 |
| MySQL Connector | 最新（mysql-connector-j） |
| 数据库 | Aiven Cloud MySQL |

## 项目结构

```
SpringBootDemo/
├── pom.xml                              # Maven 构建配置
├── src/
│   ├── main/
│   │   ├── java/com/example/SpringBootDemo/
│   │   │   ├── SpringBootDemoApplication.java   # 启动入口
│   │   │   ├── controller/
│   │   │   │   ├── HelloController.java         # 健康检查接口
│   │   │   │   └── ProductController.java       # 产品查询接口
│   │   │   ├── dto/
│   │   │   │   └── ProductDTO.java              # 数据传输对象
│   │   │   ├── entity/
│   │   │   │   └── Product.java                 # 实体类
│   │   │   ├── mapper/
│   │   │   │   └── ProductMapper.java           # MyBatis Mapper（注解版 SQL）
│   │   │   └── service/
│   │   │       └── ProductService.java          # 业务逻辑层
│   │   └── resources/
│   │       ├── application.yaml                 # 公共配置（提交到 git）
│   │       └── application-local.yaml           # 本地数据库配置（不提交，需自行创建）
│   └── test/
│       └── java/.../SpringBootDemoApplicationTests.java
├── .gitignore
└── README.md
```

## 快速开始

### 前置要求

- JDK 17+
- Maven 3.6+（或使用项目自带的 `mvnw`）
- 一个 MySQL 数据库（推荐 Aiven 免费实例）

### 1. 配置数据库

复制 `application-local.yaml` 到 `src/main/resources/` 目录（如果不存在的话），填入你自己的数据库连接信息：

```yaml
spring:
  datasource:
    url: "jdbc:mysql://你的HOST:端口/数据库名?sslMode=REQUIRED&characterEncoding=utf8&serverTimezone=Asia/Shanghai"
    username: 你的用户名
    password: 你的密码
```

> `application-local.yaml` 已被 `.gitignore` 排除，不会提交到 git，请放心使用。

### 2. 初始化数据库表

```sql
CREATE TABLE product (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    description VARCHAR(500),
    stock INT DEFAULT 0
);

INSERT INTO product (name, price, description, stock) VALUES
('机械键盘', 299.00, '青轴机械键盘，办公游戏两用', 50),
('无线鼠标', 89.00, '2.4G 无线静音鼠标', 120),
('27寸显示器', 1599.00, '4K IPS 超清显示器', 30);
```

### 3. 启动项目

```bash
# 使用 Maven 启动
mvn spring-boot:run

# 或使用项目自带的 Maven Wrapper
./mvnw spring-boot:run
```

### 4. 测试接口

```bash
# 查询所有产品
curl http://localhost:8080/api/products/list

# 按名称模糊查询
curl http://localhost:8080/api/products/queryByName?name=键盘
```

## 接口说明

| 方法 | 路径 | 参数 | 说明 |
|------|------|------|------|
| GET | `/api/products/list` | 无 | 获取所有产品列表 |
| GET | `/api/products/queryByName` | `name`（必填） | 按产品名称模糊搜索 |

## 开源协议

[MIT License](LICENSE)

本项目的初衷是帮助 Java 初学者快速上手 Spring Boot + MyBatis-Plus 开发。任何人都可以**免费学习、使用、修改和分发**。
# mes-cloud

基于 Spring Cloud 的 MES（制造执行系统）基础框架，提供以下能力：

- 注册中心（Eureka）
- API 网关（Spring Cloud Gateway）
- 生产执行微服务（制造工单）
- 质量管理微服务（质检并调用制造工单服务）
- 公共响应模型模块（mes-common）

## 技术栈

- Java 17
- Spring Boot 3.2.4
- Spring Cloud 2023.0.1
- Maven 多模块工程

## 模块结构

```text
mes-cloud
├── mes-common
├── mes-registry
├── mes-gateway
├── mes-manufacturing-service
└── mes-quality-service
```

## 启动顺序

1. 启动注册中心：

```bash
mvn -pl mes-registry spring-boot:run
```

2. 启动制造服务：

```bash
mvn -pl mes-manufacturing-service spring-boot:run
```

3. 启动质量服务：

```bash
mvn -pl mes-quality-service spring-boot:run
```

4. 启动网关：

```bash
mvn -pl mes-gateway spring-boot:run
```

## 示例接口

- 通过网关获取工单列表：`GET http://localhost:8080/api/manufacturing/work-orders`
- 通过网关执行质检：`GET http://localhost:8080/api/quality/inspections/WO-2026001`

## 后续可扩展方向

- 接入 Spring Cloud Config / Nacos 统一配置
- 引入 OAuth2 / JWT 做统一认证鉴权
- 对接 MySQL、Redis、Kafka 等中间件
- 完善领域模型（计划、报工、追溯、SPC、设备集成）

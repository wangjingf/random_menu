# 🍽️ 随机菜单生成器

一个基于前后端分离架构的随机菜单生成系统，帮助用户管理菜单并生成每日推荐菜单。

## 📋 项目概述

随机菜单生成器是一个现代化的Web应用程序，采用Vue.js前端和Spring Boot后端的分离式架构。用户可以添加、管理菜单项目，并基于现有菜单随机生成每日推荐菜单，包括早餐、午餐、晚餐和小食。

## 🏗️ 系统架构

### 技术栈

**前端 (Frontend)**
- **框架**: Vue.js 3.x
- **构建工具**: Vue CLI
- **HTTP客户端**: Axios
- **样式**: CSS3 + 响应式设计
- **端口**: 12000

**后端 (Backend)**
- **框架**: Spring Boot 2.7.17
- **Java版本**: Java 8
- **数据库**: H2 (内存数据库)
- **构建工具**: Maven 3.9.9
- **端口**: 12001

### 项目结构

```
random_menu/
├── backend/                    # Spring Boot 后端
│   ├── src/main/java/com/example/randommenu/
│   │   ├── RandomMenuApplication.java      # 主启动类
│   │   ├── config/
│   │   │   └── CorsConfig.java            # CORS跨域配置
│   │   ├── controller/
│   │   │   └── MenuController.java        # REST API控制器
│   │   ├── dto/
│   │   │   ├── MenuDTO.java              # 菜单数据传输对象
│   │   │   └── DailyMenuDTO.java         # 每日菜单数据传输对象
│   │   ├── entity/
│   │   │   └── Menu.java                 # 菜单实体类
│   │   ├── enums/
│   │   │   └── MenuType.java             # 菜单类型枚举
│   │   ├── repository/
│   │   │   └── MenuRepository.java       # 数据访问层
│   │   └── service/
│   │       └── MenuService.java          # 业务逻辑层
│   ├── src/main/resources/
│   │   ├── application.properties        # 应用配置
│   │   └── data.sql                      # 初始化数据
│   └── pom.xml                          # Maven配置文件
│
├── frontend/                   # Vue.js 前端
│   ├── src/
│   │   ├── components/         # 可复用组件
│   │   ├── views/
│   │   │   ├── MenuManagement.vue        # 菜单管理页面
│   │   │   └── RandomMenu.vue            # 随机菜单生成页面
│   │   ├── services/
│   │   │   └── api.js                    # API服务封装
│   │   ├── router/
│   │   │   └── index.js                  # 路由配置
│   │   ├── App.vue                       # 根组件
│   │   └── main.js                       # 应用入口
│   ├── public/
│   ├── package.json                      # 依赖配置
│   └── vue.config.js                     # Vue配置文件
│
└── README.md                   # 项目文档
```

## 🚀 功能特性

### 核心功能

1. **菜单管理**
   - ✅ 添加新菜单（名称、描述、类型）
   - ✅ 查看所有菜单列表
   - ✅ 按类型筛选菜单（早餐、午餐、晚餐、小食）
   - ✅ 删除菜单项目

2. **随机菜单生成**
   - ✅ 基于现有菜单随机生成每日推荐
   - ✅ 智能分配：早餐、午餐、晚餐各1道，小食可多道
   - ✅ 重新生成功能
   - ✅ 菜单复制到剪贴板

3. **用户界面**
   - ✅ 响应式设计，支持移动端
   - ✅ 直观的分类展示
   - ✅ 美观的卡片式布局
   - ✅ 实时数据更新

## 🛠️ 安装与运行

### 环境要求

- **Java**: JDK 8 或更高版本
- **Node.js**: 18.x 或更高版本
- **Maven**: 3.6 或更高版本

### 后端启动

```bash
# 进入后端目录
cd backend

# 编译项目
mvn clean compile

# 启动Spring Boot应用
mvn spring-boot:run
```

后端服务将在 `http://localhost:12001` 启动

### 前端启动

```bash
# 进入前端目录
cd frontend

# 安装依赖
npm install

# 启动开发服务器
npm run serve
```

前端应用将在 `http://localhost:12000` 启动

## 📡 API接口

### 菜单管理接口

| 方法 | 路径 | 描述 | 参数 |
|------|------|------|------|
| GET | `/api/menus` | 获取所有菜单 | - |
| GET | `/api/menus/type/{type}` | 按类型获取菜单 | type: BREAKFAST/LUNCH/DINNER/SNACK |
| POST | `/api/menus` | 添加新菜单 | MenuDTO对象 |
| DELETE | `/api/menus/{id}` | 删除菜单 | id: 菜单ID |

### 随机菜单接口

| 方法 | 路径 | 描述 | 返回 |
|------|------|------|------|
| GET | `/api/menus/random/daily` | 生成每日随机菜单 | DailyMenuDTO对象 |

### 数据模型

**MenuDTO**
```json
{
  "id": 1,
  "name": "宫保鸡丁",
  "description": "经典川菜，香辣可口",
  "type": "LUNCH"
}
```

**DailyMenuDTO**
```json
{
  "date": "2025-10-29",
  "breakfast": { "id": 1, "name": "蛋炒饭", "description": "简单美味", "type": "BREAKFAST" },
  "lunch": { "id": 2, "name": "宫保鸡丁", "description": "经典川菜，香辣可口", "type": "LUNCH" },
  "dinner": { "id": 3, "name": "红烧肉", "description": "传统家常菜", "type": "DINNER" },
  "snacks": [
    { "id": 4, "name": "水果沙拉", "description": "健康轻食", "type": "SNACK" }
  ]
}
```

## 🗄️ 数据库设计

### Menu表结构

| 字段 | 类型 | 约束 | 描述 |
|------|------|------|------|
| id | BIGINT | PRIMARY KEY, AUTO_INCREMENT | 主键ID |
| name | VARCHAR(100) | NOT NULL | 菜单名称 |
| description | VARCHAR(500) | - | 菜单描述 |
| type | VARCHAR(20) | NOT NULL | 菜单类型 |
| created_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | 创建时间 |
| updated_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP ON UPDATE | 更新时间 |

### 初始数据

系统预置了5道示例菜单：
- 🌅 **早餐**: 蛋炒饭 - 简单美味
- 🌞 **午餐**: 宫保鸡丁 - 经典川菜，香辣可口
- 🌙 **晚餐**: 红烧肉 - 传统家常菜；麻婆豆腐 - 经典川菜，麻辣鲜香
- 🍿 **小食**: 水果沙拉 - 健康轻食

## 🔧 配置说明

### 后端配置 (application.properties)

```properties
# 服务器配置
server.port=12001

# H2数据库配置
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=password

# H2控制台配置
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

# JPA配置
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true
spring.sql.init.mode=always
```

### 前端配置 (vue.config.js)

```javascript
module.exports = {
  devServer: {
    port: 12000,
    host: '0.0.0.0',
    allowedHosts: 'all',
    headers: {
      'X-Frame-Options': 'ALLOWALL'
    }
  }
}
```

## 🌐 跨域配置

系统已配置CORS支持，允许前端（端口12000）访问后端API（端口12001）：

```java
@Configuration
public class CorsConfig {
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOriginPatterns(Arrays.asList("*"));
        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(Arrays.asList("*"));
        configuration.setAllowCredentials(true);
        
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}
```

## 🧪 测试验证

### 功能测试清单

- [x] **后端API测试**
  - [x] 获取所有菜单 `GET /api/menus`
  - [x] 添加新菜单 `POST /api/menus`
  - [x] 删除菜单 `DELETE /api/menus/{id}`
  - [x] 生成随机菜单 `GET /api/menus/random/daily`

- [x] **前端功能测试**
  - [x] 菜单管理页面加载
  - [x] 添加菜单表单提交
  - [x] 菜单列表显示
  - [x] 随机菜单生成
  - [x] 菜单重新生成
  - [x] 菜单复制功能

- [x] **集成测试**
  - [x] 前后端通信正常
  - [x] CORS配置生效
  - [x] 数据持久化（会话期间）

## 🚀 部署说明

### 开发环境

1. 确保Java 8+和Node.js 18+已安装
2. 分别启动后端和前端服务
3. 访问 `http://localhost:12000` 使用应用

### 生产环境建议

1. **后端部署**
   - 使用 `mvn clean package` 构建JAR包
   - 配置外部数据库（MySQL/PostgreSQL）
   - 设置生产环境配置文件

2. **前端部署**
   - 使用 `npm run build` 构建生产版本
   - 部署到Nginx或Apache服务器
   - 配置反向代理到后端API

## 🤝 贡献指南

1. Fork本项目
2. 创建功能分支 (`git checkout -b feature/AmazingFeature`)
3. 提交更改 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 开启Pull Request

## 📝 更新日志

### v1.0.0 (2025-10-29)
- ✅ 完成基础架构搭建
- ✅ 实现菜单CRUD功能
- ✅ 实现随机菜单生成
- ✅ 完成前后端集成
- ✅ 添加响应式UI设计

## 📄 许可证

本项目采用MIT许可证 - 查看 [LICENSE](LICENSE) 文件了解详情

## 👥 作者

- **开发者**: OpenHands AI Assistant
- **项目维护**: wangjingf

## 🙏 致谢

感谢以下技术和工具的支持：
- Spring Boot - 强大的Java后端框架
- Vue.js - 渐进式JavaScript框架
- H2 Database - 轻量级内存数据库
- Maven - 项目构建工具
- Axios - HTTP客户端库

---

**🍽️ 享受您的美食之旅！**

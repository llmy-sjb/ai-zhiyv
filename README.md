# 项目名称
智语AI创作平台

## 项目概述
面向内容创作的 AI 智能平台，接入 DeepSeek 系列大语言模型，支持多轮对话、SSE 流式实时回复、多模态混合输入、Function Calling 工具调用、三层记忆管理、MCP 协议工具扩展、多 Agent 编排协作。

## 技术栈
- 前端：Vue 3.5 + TypeScript + Vite 6 + Element Plus + Pinia
- 后端：Spring Boot 3.2.2 + Spring WebFlux + Sa-Token + MyBatis-Plus
- 数据库：MySQL 8.0 + Redis + Redisson
- AI：DeepSeek API（OpenAI 兼容格式）+ SSE 流式响应 + Function Calling
- 高级特性：Skills 工具系统、MCP 协议客户端、三层记忆（工作/短期/长期）、多 Agent 编排
- 工具：Druid、Guava RateLimiter、Lombok、FastJSON2

## 项目结构
```
singleton/
├── application/     # 启动入口，聚合所有模块
├── common/          # 公共层：Entity、Mapper、配置、AOP、工具类
├── auth/            # 认证授权：登录注册、用户管理、兑换码
├── llm/             # AI 对话：skills/ mcp/ memory/ agent/ 子模块
│   ├── skills/      #   Function Calling 工具系统
│   ├── mcp/         #   MCP 协议客户端
│   ├── memory/      #   三层记忆管理
│   └── agent/       #   多 Agent 编排
├── comfyui/         # ComfyUI 工作流编排（可选）
├── oss/             # 阿里云 OSS 文件上传
├── notice/          # 邮件通知、站内公告
└── system/          # 管理后台：用户管理、数据统计
vue/                 # 前端工程（Vite + Vue 3）
```

## 编码规范
- 组件文件使用 PascalCase 命名，工具函数 camelCase
- API 路由返回统一格式：`{ code: number, msg: string, data?: any }`
- 数据库操作通过 MyBatis-Plus 执行
- 异常通过 `@ControllerAdvice` 全局拦截统一处理

## 当前开发状态
-  AI 对话核心功能完成（DeepSeek API 接入、SSE 流式、多轮记忆）
-  Function Calling 工具系统完成（内置计算器、日期时间、天气查询）
-  三层记忆管理完成（工作记忆/短期记忆/长期记忆）
-  MCP 协议客户端完成（支持外部工具扩展）
-  多 Agent 编排完成（Planner/Coder/Reviewer 串行链）
-  多模态输入完成（图片、PDF、音频）
-  认证与积分系统完成
-  ComfyUI 绘图模块待部署

## 快速开始

### 环境要求
JDK 21+、Maven 3.9+、MySQL 8.0+、Redis 6+、Node.js 18+

### 初始化数据库
执行 `singleton/.sql/table.sql` 和 `singleton/.sql/memory.sql` 创建表结构。

### 后端配置
编辑 `singleton/application/src/main/resources/application-dev.yml`：
```yaml
spring:
  datasource:
    url: jdbc:mysql://127.0.0.1:3306/ghosts?useUnicode=true&serverTimezone=Asia/Shanghai&characterEncoding=utf-8&useSSL=true
    username: root
    password: 123456
  data:
    redis:
      host: 127.0.0.1
      port: 6379
      password:

open-router:
  api-key: "你的 DeepSeek API Key"
  base-url: "https://api.deepseek.com"
  remote-registry:
    enabled: false
```

### 启动后端
IDEA 运行 `com.cn.Application`，端口 9000，context-path `/api`

### 启动前端
```bash
cd vue
npm install
npm run dev
```
访问 `http://localhost:8080`

### 登录
管理员：`admin@example.com` / `admin123`

## 注意事项
- DeepSeek API Key、数据库密码等敏感信息不要提交到 Git

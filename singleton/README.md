# 智语AI创作平台

[English](./README_en-US.md) | [简体中文](./README.md) | [日本語](./README_ja-JP.md)

<div align="center">

![Java](https://img.shields.io/badge/Java-21-orange?style=flat-square)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.2-brightgreen?style=flat-square)
![Vue](https://img.shields.io/badge/Vue-3.5-4FC08D?style=flat-square)
![DeepSeek](https://img.shields.io/badge/LLM-DeepSeek-blue?style=flat-square)
![License](https://img.shields.io/badge/License-Open%20Source-blue?style=flat-square)

**一个集成 AI 对话、Function Calling、MCP、三层记忆、多 Agent 编排的全栈平台**

[功能特性](#-功能特性) · [快速开始](#-快速开始) · [API 文档](#-api-文档) · [项目结构](#-项目结构)

</div>

---

## 📖 项目简介

智语AI创作平台是一个基于 Spring Boot 3.2.2 + Vue 3 的全栈 AI 对话平台，接入 DeepSeek API，实现了 **Skills（Function Calling）**、**MCP（Model Context Protocol）**、**三层记忆系统**、**多 Agent 编排**四大核心 AI 能力。

### 🎯 核心亮点

- 🤖 **Skills 系统** — Function Calling 工具调用，内置计算器、日期时间、天气查询等 Skill，自动检测并执行
- 🔗 **MCP 客户端** — 支持 HTTP 传输的 MCP Server 连接，`tools/list` + `tools/call`，工具自动注册到 Skill 注册中心
- 🧠 **三层记忆** — 工作记忆（Redis List）+ 短期记忆（Redis Hash）+ 长期记忆（MySQL），对话结束后异步提取关键事实
- 👥 **多 Agent 编排** — Planner → Coder → Reviewer 串行流水线，SSE 实时推送各阶段输出
- 💬 **AI 对话** — 基于 DeepSeek API 的流式 SSE 对话，支持文本/图片/PDF/音频多模态输入
- 🔐 **认证体系** — Sa-Token 权限管理、邮箱验证码登录、角色权限控制
- 🎨 **ComfyUI 工作流** — 工作流管理、任务队列、WebSocket 实时进度推送
- 🎁 **积分系统** — 兑换码管理、积分冻结/消费、交易记录

---

## ✨ 功能特性

### 1. Skills 系统（Function Calling）

- ✅ Skill 接口 + SkillRegistry 注册中心
- ✅ 内置 Skill：CalculatorSkill（数学计算）、DateTimeSkill（日期时间）、WeatherSkill（模拟天气）
- ✅ 自动检测 `tool_calls` → 执行 Skill → 回喂结果 → 继续生成回复
- ✅ 支持 MCP 工具自动适配为 Skill
- ✅ 可配置最大循环轮次，防止死循环

### 2. MCP 客户端（Model Context Protocol）

- ✅ HTTP 传输方式连接 MCP Server
- ✅ 启动时自动发现并注册 MCP 工具到 SkillRegistry
- ✅ 支持 `tools/list` 和 `tools/call` 两个核心方法
- ✅ 提供本地 MCP 测试服务器（Node.js Express，端口 3100）
- ✅ 内置测试工具：`mcp_weather`、`mcp_text_stats`

### 3. 三层记忆系统

| 层级 | 存储 | 说明 |
|------|------|------|
| 工作记忆 | Redis List `chat:{sessionId}` | 当前会话的完整对话历史 |
| 短期记忆 | Redis Hash `user:{userId}:memory` | 跨会话的近期交互摘要 |
| 长期记忆 | MySQL `user_memory` 表 | 对话结束后异步 LLM 提取关键事实 |

- ✅ 新会话开始时自动 `recall()` 注入相关记忆
- ✅ 相似记忆自动合并（key_field 相同则更新）
- ✅ 会话删除时级联清除关联记忆

### 4. 多 Agent 编排

- ✅ AgentDefinition + AgentOrchestrator 编排框架
- ✅ 内置 Agent：Planner（任务规划）、Coder（代码生成）、Reviewer（代码审查）
- ✅ **串行流水线**：Planner → Coder → Reviewer，前一阶段输出作为下一阶段输入
- ✅ SSE 实时推送 `agent_switch` 事件，前端展示各 Agent 输出
- ✅ Agent 路由：根据用户消息自动匹配最合适的 Agent

### 5. AI 对话模块

- ✅ 接入 DeepSeek API（OpenAI 兼容格式）
- ✅ SSE 流式响应，支持多模态输入（文本/图片/PDF/音频）
- ✅ 会话管理：创建、删除、历史查询
- ✅ 上下文截断估算，防止 token 溢出
- ✅ 深度思考模式（reasoning）

### 6. ComfyUI 工作流模块

- ✅ 工作流 JSON 解析、节点识别、表单配置
- ✅ 任务提交、进度追踪、取消/重做
- ✅ WebSocket 实时推送任务状态
- ✅ 多服务器负载均衡
- ✅ 积分冻结/消费机制

### 7. 用户系统

- ✅ 密码登录 + 邮箱验证码登录
- ✅ Sa-Token 权限管理（USER / ADMIN）
- ✅ 兑换码积分充值
- ✅ 管理员后台：用户管理、系统监控、公告管理

---

## 🏗️ 技术栈

| 技术 | 说明 |
|------|------|
| Java 21 | 编程语言 |
| Spring Boot 3.2.2 | 后端框架 |
| Spring WebFlux | 响应式 HTTP 客户端 |
| MyBatis Plus 3.5.5 | ORM |
| MySQL 8.0 | 关系型数据库 |
| Redis + Redisson | 缓存 + 分布式锁 |
| Sa-Token 1.38.0 | 权限认证 |
| Vue 3 + Vite | 前端框架 |
| Element Plus | UI 组件库 |
| Pinia | 状态管理 |
| DeepSeek API | 大语言模型 |

---

## 🚀 快速开始

### 环境要求

- JDK 21+
- Maven 3.6+
- MySQL 8.0+
- Redis 5.0+
- Node.js 18+（前端 + MCP Server）

### 1. 克隆项目

```bash
git clone https://github.com/dulaiduwang003/Conni-X-Pro.git
cd Conni-X-Pro
```

### 2. 初始化数据库

```sql
CREATE DATABASE ghosts CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

用 DataGrip 或 mysql 命令行导入表结构：

```bash
mysql -u root -p ghosts < singleton/.sql/table.sql
mysql -u root -p ghosts < singleton/.sql/memory.sql
```

### 3. 修改配置

编辑 `singleton/application/src/main/resources/application-dev.yml`：

```yaml
spring:
  datasource:
    username: root
    password: 你的MySQL密码
  data:
    redis:
      host: 127.0.0.1
      port: 6379
      password:          # 如果没有密码就留空

open-router:
  api-key: "你的DeepSeek API Key"
  base-url: "https://api.deepseek.com"
```

### 4. 启动后端

```bash
cd singleton
mvn clean package -DskipTests
java -jar application/target/application-1.0-SNAPSHOT.jar
```

后端运行在 **http://localhost:9000/api**

### 5. 启动前端

```bash
cd vue
npm install
npm run dev
```

前端运行在 **http://localhost:5173**

### 6. 启动 MCP Server（可选）

```bash
cd mcp-server
npm install
node server.js
```

MCP Server 运行在 **http://localhost:3100**

### 默认管理员

- 邮箱：`admin@example.com`
- 密码：`admin123`

---

## 📡 API 文档

### 统一响应格式

```json
{
  "code": 200,
  "message": "success",
  "data": {}
}
```

所有需要认证的接口在 Header 中携带：`Authorization: Bearer {token}`

### 认证接口

| 方法 | 路径 | 说明 |
|------|------|------|
| POST | `/api/auth/password-login` | 密码登录 |
| POST | `/api/auth/email-code-login` | 验证码登录 |
| POST | `/api/auth/register` | 用户注册 |
| POST | `/api/auth/forgot-password` | 忘记密码 |
| GET | `/api/user/info` | 获取用户信息 |

### AI 对话接口

| 方法 | 路径 | 说明 |
|------|------|------|
| POST | `/api/llm/chat/submit` | 提交消息（非流式） |
| GET | `/api/llm/chat/stream?sessionId=xxx&token=xxx` | SSE 流式对话 |
| POST | `/api/llm/chat/history` | 获取会话消息历史 |
| POST | `/api/llm/delete/session` | 删除会话（级联清除记忆） |

### Agent 编排接口

| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/api/llm/agent/list` | 获取可用 Agent 列表 |
| POST | `/api/llm/agent/route` | 根据消息路由 Agent |
| POST | `/api/llm/agent/pipeline` | 串行编排（非流式） |
| GET | `/api/llm/agent/chat/stream?agentName=xxx` | 指定 Agent 流式对话 |
| POST | `/api/llm/agent/pipeline/stream` | 串行编排 SSE（Planner→Coder→Reviewer） |

### ComfyUI 接口

| 方法 | 路径 | 说明 |
|------|------|------|
| POST | `/api/workflow/submit-task` | 提交工作流任务 |
| GET | `/api/workflow/get-task-progress` | 查询任务进度 |
| GET | `/api/workflow/get-workflows-page` | 获取工作流列表 |
| GET | `/api/workflow-result/page` | 获取作品列表 |

### 系统管理接口（需 ADMIN 角色）

| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/api/system/overview` | 系统概况（CPU/内存/磁盘/统计） |
| POST | `/api/system/user/page` | 用户列表 |
| POST | `/api/system/user/create` | 创建用户 |
| POST | `/api/system/redemption-code/create` | 生成兑换码 |

---

## 📦 项目结构

```
Conni-X-Pro/
├── singleton/                    # Spring Boot 后端（多模块 Maven）
│   ├── application/              # 启动入口 + 全局配置
│   │   └── src/main/resources/
│   │       ├── application.yml
│   │       └── application-dev.yml
│   ├── common/                   # 公共模块（实体/工具/配置）
│   ├── auth/                     # 认证模块
│   ├── llm/                      # AI 核心模块 ★
│   │   └── src/main/java/com/cn/llm/
│   │       ├── service/impl/LlmServiceImpl.java   # 主对话服务
│   │       ├── skills/           # Skills 系统（Function Calling）
│   │       │   ├── Skill.java
│   │       │   ├── SkillRegistry.java
│   │       │   └── builtin/      # 内置 Skill
│   │       ├── mcp/              # MCP 客户端
│   │       │   ├── McpDiscoveryService.java
│   │       │   └── McpHttpClient.java
│   │       ├── memory/           # 三层记忆系统
│   │       │   ├── MemoryService.java
│   │       │   └── MemoryServiceImpl.java
│   │       └── agent/            # 多 Agent 编排
│   │           ├── AgentOrchestrator.java
│   │           ├── AgentServiceImpl.java
│   │           └── AgentController.java
│   ├── comfyui/                  # ComfyUI 工作流模块
│   ├── system/                   # 系统管理模块
│   ├── oss/                      # 文件存储模块
│   ├── notice/                   # 通知模块
│   ├── .sql/
│   │   ├── table.sql             # 基础表结构
│   │   └── memory.sql            # 长期记忆表
│   └── database/                 # 数据库变更脚本
├── vue/                          # Vue 3 前端
│   └── src/
│       ├── views/ai/chat/        # AI 聊天页面
│       ├── router/               # 路由配置
│       └── layouts/              # 布局组件
└── mcp-server/                   # MCP 测试服务器（Node.js）
    └── server.js
```

---

## 🧠 核心架构说明

### Skills 调用流程

```
用户消息 → API 请求（带 tools 参数）
  → DeepSeek 返回 tool_calls
    → SSE 推送 tool_call 事件给前端
    → SkillRegistry 执行对应 Skill
    → 结果以 role:"tool" 注入消息历史
    → 再次调用 API 生成最终回复
    → SSE 推送 message 事件
```

### 三层记忆流程

```
新会话 → recall(): Redis短期记忆 + MySQL长期记忆 → 注入 system prompt
对话中 → 消息追加到 Redis List（工作记忆）
对话结束 → 异步 LLM 提取关键事实 → 保存 MySQL（长期记忆）
删除会话 → 级联删除 Redis List + Redis Hash + MySQL 关联记忆
```

### Agent 流水线

```
用户输入 → Planner Agent（拆解任务）
  → SSE: agent_switch → Coder Agent（实现代码）
    → SSE: agent_switch → Reviewer Agent（审查代码）
      → SSE: 最终结果
```

---

## 🔧 配置说明

### Skills 配置（application-dev.yml）

```yaml
open-router:
  skills:
    enabled: true
    max-rounds: 5        # 最大 tool_call 循环轮次
```

### MCP 配置

```yaml
open-router:
  mcp:
    enabled: true
    servers:
      - name: "local-tools"
        url: "http://localhost:3100"
        enabled: true
```

### 记忆配置

```yaml
open-router:
  memory:
    enabled: true
    short-term:
      max-facts: 10
    long-term:
      enabled: true
      extract-after-messages: 10
```

---

## 🔐 安全建议

1. **生产环境**务必修改默认管理员密码
2. 使用环境变量存储敏感配置（API Key、数据库密码）
3. 不要将 `.env`、`application-dev.yml` 中的真实密钥提交到 Git
4. `prisma/dev.db`、`.sql/` 中的敏感数据不要提交

---

## 📄 许可证

本项目采用开源许可证。

---

<div align="center">

**⭐ 如果这个项目对你有帮助，请给一个 Star！⭐**

</div>

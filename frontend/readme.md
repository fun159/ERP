# VEE ERP 管理后台前端

VEE ERP 系统的管理后台前端项目，提供完整的企业资源规划（ERP）管理界面。

## 技术栈

### 核心框架
- **Vue.js** 2.5.17 - 渐进式 JavaScript 框架
- **Vue Router** 3.0.2 - 官方路由管理器
- **Vuex** 3.0.1 - 状态管理模式

### UI 组件库
- **Element UI** 2.10.1 - 基于 Vue 2.0 的桌面端组件库

### 构建工具
- **Webpack** 4.16.5 - 模块打包器
- **Babel** 6.x - JavaScript 编译器
- **webpack-dev-server** 3.3.1 - 开发服务器

### 主要依赖
- **axios** 0.18.0 - HTTP 客户端
- **echarts** ^4.5.0 - 数据可视化图表库
- **mavon-editor** ^2.7.0 - Markdown 编辑器
- **wangeditor** >=3.0.0 - 富文本编辑器
- **xlsx** ^0.11.16 - Excel 文件处理
- **jsbarcode** ^3.11.0 - 条形码生成

## 项目架构

### 目录结构
```
vee-erp-admin-web/
├── build/                  # Webpack 构建配置
├── config/                 # 环境配置文件
│   ├── dev.env.js         # 开发环境配置
│   ├── test.env.js        # 测试环境配置
│   ├── prod.env.js        # 生产环境配置
│   └── wftest.env.js      # 工作流测试环境配置
├── src/
│   ├── api/               # API 接口定义
│   ├── assets/            # 静态资源
│   ├── components/        # 通用组件
│   ├── config/            # 应用配置
│   ├── icons/             # SVG 图标
│   ├── router/            # 路由配置
│   ├── store/             # Vuex 状态管理
│   ├── styles/            # 全局样式
│   ├── utils/             # 工具函数
│   ├── views/             # 页面组件
│   ├── App.vue            # 根组件
│   └── main.js            # 入口文件
├── static/                # 静态文件
└── package.json           # 项目依赖配置
```

### 架构特点
- **前后端分离**：通过 RESTful API 与后端通信
- **单页应用（SPA）**：使用 Vue Router 实现路由管理
- **组件化开发**：基于 Vue 组件系统构建
- **状态管理**：使用 Vuex 管理应用状态
- **权限控制**：基于 Token 的身份验证和权限管理

## API 接口配置

### 环境配置

#### 开发环境（dev）
- **管理端 API**: `http://localhost:8890`
- **工作流 API**: `http://134.175.110.180:8088`

#### 测试环境（test）
- **管理端 API**: `http://134.175.110.180:8890`
- **工作流 API**: `http://134.175.110.180:8088`

#### 生产环境（prod）
- **管理端 API**: `https://xyapi.weiyisoft.cn/`
- **工作流 API**: `http://134.175.110.180:8088`

### 接口调用流程
1. 前端通过 `axios` 发送 HTTP 请求
2. 请求拦截器添加认证 token 和签名
3. 调用后端 API 接口（vee-erp-admin-api）
4. 响应拦截器处理返回数据和错误

## 环境要求

- **Node.js**: >= 6.0.0
- **npm**: >= 3.0.0
- **浏览器**: > 1%, 最近 2 个版本, 不支持 IE <= 8

## 启动步骤

### 1. 安装依赖
```bash
npm install
```

### 2. 启动开发服务器
```bash
# 开发环境
npm run dev
```

开发服务器启动后，默认会在浏览器中自动打开 `http://localhost:端口号`

### 3. 构建生产版本
```bash
# 构建生产环境
npm run build

# 构建测试环境
npm run build-test
```

构建完成后，文件会输出到 `dist/` 目录

### 4. 代码检查
```bash
# 运行 ESLint 检查
npm run lint

# 自动修复代码风格问题
npm run lintfix
```

## 开发说明

### 安全机制
- **Token 认证**：每个请求携带 token 进行身份验证
- **请求签名**：使用签名机制防止接口篡改
- **会话管理**：Session 过期时间 2 天

### 跨域处理
开发环境通过 webpack-dev-server 的 proxy 配置处理跨域问题

### 图标使用
项目使用 SVG Sprite 方式管理图标：
```bash
# 优化 SVG 图标
npm run svgo
```

## 配置说明

### 客户端配置（src/config/index.js）
- **timeout**: 请求超时时间
- **clientInfo**: 客户端信息（来源、密钥等）

### 环境变量
在 `config/*.env.js` 中配置不同环境的变量：
- `NODE_ENV`: 运行环境
- `BASE_API`: 管理端 API 地址
- `WF_BASE_API`: 工作流 API 地址

## 常见问题

### 1. 端口冲突
如果默认端口被占用，webpack-dev-server 会自动寻找可用端口

### 2. 依赖安装失败
尝试清除缓存后重新安装：
```bash
rm -rf node_modules package-lock.json
npm install
```

### 3. 构建报错
检查 Node.js 版本是否符合要求，建议使用 LTS 版本

## 版本信息

- **当前版本**: 2.0.0
- **许可证**: Apache-2.0
- **作者**: lianglaiyang <lianglaiyang@163.com>

## 相关项目

- [vee-erp-system](../vee-erp-system) - 后端服务
- [vee_flow](../vee_flow) - 工作流引擎

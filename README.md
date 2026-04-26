# 汇易车 - 二手车交易平台（前后端分离版）

基于 **Spring Boot 3.4 + Vue 3** 的前后端分离二手车交易平台系统。

---

## 技术栈

### 后端技术栈
- Spring Boot 3.4.12
- MyBatis 3.0.5
- MySQL 8.0
- PageHelper 分页插件
- Apache Commons Codec (SHA256 加密)
- Commons FileUpload (文件上传)

### 前端技术栈
- Vue 3.4
- Vue Router 4.2
- Axios
- Bootstrap 5.3
- Bootstrap Icons
- Vite 5.0

---

## 项目目录结构

```
huiyiCar/
├── pom.xml                          # Maven 配置
├── huiyicar.sql                     # 数据库脚本
├── README.md                        # 本文档
│
├── src/                             # 后端源码
│   └── main/
│       ├── java/com/example/huiyicar/
│       │   ├── common/              # 通用类
│       │   │   └── Result.java      # 统一响应类
│       │   ├── config/              # 配置类
│       │   │   └── WebConfig.java   # 跨域/资源配置
│       │   ├── controller/          # 控制器 (REST API)
│       │   │   ├── admin/           # 管理端控制器
│       │   │   ├── UserController.java
│       │   │   ├── IndexController.java
│       │   │   └── AdminController.java
│       │   ├── entity/              # 实体类
│       │   ├── mapper/              # MyBatis Mapper
│       │   ├── service/             # 业务逻辑层
│       │   └── util/                # 工具类
│       │
│       └── resources/
│           ├── application.properties
│           └── mapper/              # MyBatis XML
│
└── frontend/                        # 前端源码 (Vue 3)
    ├── package.json
    ├── vite.config.js               # Vite 配置 (含代理)
    ├── index.html
    └── src/
        ├── main.js                   # 入口文件
        ├── App.vue                   # 根组件
        ├── router/
        │   └── index.js              # 路由配置
        ├── api/
        │   ├── request.js            # Axios 封装
        │   ├── user.js               # 用户 API
        │   ├── car.js                # 车辆 API
        │   └── admin.js              # 管理端 API
        ├── components/
        │   ├── Navbar.vue            # 导航栏组件
        │   ├── Footer.vue            # 页脚组件
        │   └── AdminLayout.vue       # 管理端布局
        └── views/
            ├── Home.vue              # 首页
            ├── Cars.vue              # 车辆列表
            ├── CarDetail.vue         # 车辆详情
            ├── Brands.vue            # 品牌列表
            ├── About.vue             # 关于我们
            ├── user/                 # 用户端页面
            │   ├── Login.vue
            │   ├── Register.vue
            │   ├── Profile.vue
            │   ├── Favorites.vue
            │   ├── History.vue
            │   └── Compare.vue
            └── admin/                # 管理端页面
                ├── Login.vue
                ├── Index.vue
                ├── car/              # 车辆管理
                │   ├── List.vue
                │   ├── Add.vue
                │   └── Edit.vue
                ├── brand/            # 品牌管理
                ├── series/           # 系列管理
                ├── user/             # 用户管理
                ├── admin/            # 管理员管理
                ├── dictionary/       # 数据字典
                └── favorite/         # 收藏管理
```

---

## 功能模块

### 用户端功能
- ✅ 用户注册/登录/退出
- ✅ 个人中心（查看和编辑个人信息）
- ✅ 车辆浏览（首页、列表、详情、品牌、系列）
- ✅ 我的收藏（收藏/取消收藏车辆）
- ✅ 浏览历史（支持游客模式）
- ✅ 车辆对比（支持多车对比，支持游客模式）
- ✅ 关于我们

### 管理端功能
- ✅ 品牌管理（增删改查）
- ✅ 系列管理（增删改查）
- ✅ 车辆信息管理（增删改查、图片上传、上架/下架）
- ✅ 用户管理（查看、禁用/启用用户）
- ✅ 管理员管理（增删改查）
- ✅ 数据字典管理（车况、变速箱、驱动方式等）
- ✅ 收藏管理（查看所有用户的收藏）

---

## 快速开始

### 环境要求
- JDK 17+
- Maven 3.6+
- MySQL 8.0+
- Node.js 16+ (仅前端开发需要)
- IDEA 或其他 Java IDE

---

## 开发模式启动（推荐）

### 第一步：配置数据库

1. 创建数据库并导入数据：
```sql
CREATE DATABASE huiyicar CHARACTER SET utf8mb4;
-- 然后在 MySQL 中执行 huiyicar.sql 文件
```

2. 修改数据库配置文件 `src/main/resources/application.properties`：
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/huiyicar?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai
spring.datasource.username=root
spring.datasource.password=你的密码
```

### 第二步：启动后端

**方式一：IDEA 启动**
1. 用 IDEA 打开项目根目录 `huiyiCar/`
2. 等待 Maven 自动下载依赖
3. 找到入口类 `HuiyiCarApplication.java`
   - 位置：`src/main/java/com/example/huiyicar/HuiyiCarApplication.java`
4. 右键运行 `main` 方法

**方式二：命令行启动**
```bash
# 在项目根目录 huiyiCar/ 下
mvn spring-boot:run
```

**后端信息：**
- 端口：`8080`
- API 前缀：`/` (所有接口)
- 上传文件访问：`http://localhost:8080/uploads/文件名`

### 第三步：启动前端

```bash
# 进入前端目录
cd frontend

# 安装依赖（首次运行需要）
npm install

# 启动开发服务器
npm run dev
```

**前端信息：**
- 端口：`3000`
- 访问地址：`http://localhost:3000`

---

## 访问地址

### 用户端
| 页面 | 开发模式 | 生产模式 |
|------|----------|----------|
| 首页 | http://localhost:3000/ | http://localhost:8080/ |
| 车辆列表 | http://localhost:3000/cars | http://localhost:8080/cars |
| 品牌列表 | http://localhost:3000/brands | http://localhost:8080/brands |
| 用户登录 | http://localhost:3000/user/login | http://localhost:8080/user/login |
| 用户注册 | http://localhost:3000/user/register | http://localhost:8080/user/register |

### 管理端
| 页面 | 开发模式 | 生产模式 |
|------|----------|----------|
| 登录 | http://localhost:3000/admin/login | http://localhost:8080/admin/login |
| 车辆管理 | http://localhost:3000/admin/car/list | http://localhost:8080/admin/car/list |
| 品牌管理 | http://localhost:3000/admin/brand/list | http://localhost:8080/admin/brand/list |

### 默认账号
**管理员账号：**
- 用户名：`admin`
- 密码：`123456` (数据库使用 SHA256 加密)

---

## 演示模式（少开进程）

如果你不想同时运行两个进程（后端 + 前端），可以将前端打包后由后端托管静态资源。

### 第一步：打包前端

```bash
cd frontend
npm run build
```

打包后的文件会生成在 `frontend/dist/` 目录。

### 第二步：配置后端托管静态资源

将 `frontend/dist/` 目录下的所有文件复制到 `src/main/resources/static/` 目录（需要手动创建）。

或者修改 `WebConfig.java` 添加额外的资源映射（已配置）：
```java
// 已在 WebConfig.java 中配置，支持从 classpath:/static/ 读取静态资源
registry.addResourceHandler("/static/**")
        .addResourceLocations("classpath:/static/");
```

### 第三步：修改路由模式（生产环境）

前端路由使用 `history` 模式，后端需要配置 fallback 到 index.html。

**方式一：创建一个 Controller 处理 404**
```java
@Controller
public class SpaController {
    @RequestMapping(value = "/{path:[^\\.]*}")
    public String redirect() {
        return "forward:/index.html";
    }
}
```

**方式二：使用 Nginx 反向代理（推荐生产环境）**

### 第四步：启动后端

```bash
mvn spring-boot:run
```

访问地址：`http://localhost:8080`

---

## API 接口说明

### 统一响应格式

所有接口返回统一的 JSON 格式：
```json
{
  "code": 200,
  "message": "success",
  "data": { ... }
}
```

| 字段 | 说明 |
|------|------|
| code | 状态码，200=成功，500=失败，401=未登录 |
| message | 提示信息 |
| data | 返回数据 |

### 用户端接口

| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/` | 首页数据 |
| GET | `/cars` | 车辆列表（支持分页搜索） |
| GET | `/car/{id}` | 车辆详情 |
| GET | `/brands` | 品牌列表 |
| GET | `/brand/{id}` | 品牌下的车辆 |
| GET | `/series/{id}` | 系列下的车辆 |
| POST | `/user/register` | 用户注册 |
| POST | `/user/login` | 用户登录 |
| GET | `/user/logout` | 用户退出 |
| GET | `/user/current` | 获取当前用户 |
| GET | `/user/favorites` | 我的收藏 |
| POST | `/user/favorite/add` | 添加收藏 |
| POST | `/user/favorite/remove` | 取消收藏 |
| GET | `/user/history` | 浏览历史 |
| POST | `/user/history/remove` | 删除历史 |
| POST | `/user/history/clear` | 清空历史 |
| GET | `/user/compare` | 对比列表 |
| POST | `/user/compare/add` | 添加对比 |
| POST | `/user/compare/remove` | 移除对比 |

### 管理端接口

| 方法 | 路径 | 说明 |
|------|------|------|
| POST | `/admin/login` | 管理员登录 |
| GET | `/admin/logout` | 管理员退出 |
| GET | `/admin/current` | 获取当前管理员 |
| GET | `/admin/car/list` | 车辆列表（管理端） |
| POST | `/admin/car/add` | 添加车辆 |
| POST | `/admin/car/update` | 更新车辆 |
| POST | `/admin/car/delete` | 删除车辆 |
| GET | `/admin/brand/list` | 品牌列表 |
| POST | `/admin/brand/add` | 添加品牌 |
| POST | `/admin/brand/update` | 更新品牌 |
| POST | `/admin/brand/delete` | 删除品牌 |
| ... | ... | 更多接口参照原有 Controller |

---

## 跨域配置说明

### 开发环境

前端 Vite 已配置代理，无需担心跨域：
```javascript
// vite.config.js 中的代理配置
proxy: {
  '/api': {
    target: 'http://localhost:8080',
    changeOrigin: true,
    rewrite: (path) => path.replace(/^\/api/, '')
  },
  '/uploads': {
    target: 'http://localhost:8080',
    changeOrigin: true
  }
}
```

前端请求时使用 `/api` 前缀：
```javascript
// 示例
axios.get('/api/cars')  // 实际请求: http://localhost:8080/cars
```

### 生产环境

后端已配置 CORS 允许跨域：
```java
// WebConfig.java
registry.addMapping("/**")
        .allowedOriginPatterns("*")
        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
        .allowedHeaders("*")
        .allowCredentials(true)  // 允许携带 Cookie
        .maxAge(3600);
```

**注意：** 生产环境建议将 `allowedOriginPatterns("*")` 改为具体的域名，如 `allowedOrigins("https://yourdomain.com")`

---

## Cookie 与登录状态管理

### Session 机制

项目使用 **HttpSession** 维护登录状态：

1. 用户登录成功后，用户信息存入 Session：
```java
session.setAttribute("user", user);  // 普通用户
session.setAttribute("admin", admin); // 管理员
```

2. 后续请求通过 Cookie 中的 `JSESSIONID` 识别用户

### 前端请求配置

必须开启 `withCredentials: true` 才能携带 Cookie：
```javascript
// request.js 中已配置
const request = axios.create({
  withCredentials: true  // 关键配置
})
```

### 路由守卫

前端路由守卫会检查登录状态：
```javascript
// 访问需要登录的页面时，会请求 /user/current 或 /admin/current
// 如果返回 401，则跳转到登录页
```

### 注意事项

1. **前后端分离时**：Session 依赖 Cookie，必须确保：
   - 后端开启 `allowCredentials: true`
   - 前端开启 `withCredentials: true`
   - 域名相同或使用代理

2. **开发环境**：使用 Vite 代理，前端请求 `/api/xxx` 会被代理到后端，Cookie 会自动传递

3. **生产环境**：
   - 方案一：前后端同域名（推荐，无需考虑跨域）
   - 方案二：不同域名，需要配置 CORS 和 SameSite

---

## 简化说明

### 已实现的功能
1. **后端 REST API 重构**：所有核心 Controller 已改为返回统一 JSON 格式
2. **跨域配置**：WebConfig 已配置 CORS，允许前端跨域请求
3. **Vue 3 项目结构**：完整的前端项目结构，包含路由、API 封装、组件
4. **核心页面**：首页、登录、注册、车辆列表、车辆详情、品牌列表、管理端车辆列表

### 待完善的页面
以下页面已在路由中配置，但实现相对简化，可以参照现有页面扩展：

**用户端：**
- `Profile.vue` - 个人中心
- `Favorites.vue` - 我的收藏
- `History.vue` - 浏览历史
- `Compare.vue` - 车辆对比
- `About.vue` - 关于我们
- `BrandCars.vue` - 品牌车辆列表
- `SeriesCars.vue` - 系列车辆列表

**管理端：**
- 品牌管理的 Add/Edit 页面
- 系列管理的全部页面
- 用户管理页面
- 管理员管理页面
- 数据字典页面
- 收藏管理页面

### 扩展建议
1. 参照 `Cars.vue` 和 `CarDetail.vue` 的模式实现其他列表和详情页
2. 参照 `admin/car/List.vue` 的模式实现其他管理端列表页
3. 添加表单验证（可以使用 VeeValidate 或手动验证）
4. 添加状态管理（Pinia 或 Vuex）统一管理用户信息

---

## 原 Thymeleaf 页面参考

原项目的 Thymeleaf 模板位于 `src/main/resources/templates/`，可以参考：
- 用户端页面：`templates/user/`
- 管理端页面：`templates/admin/`
- 布局文件：`templates/layout/`

重构时保持了相同的 Bootstrap 5 样式和 Bootstrap Icons 图标风格，尽量 1:1 还原。

---

## 许可证

MIT License

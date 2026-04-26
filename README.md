# 汇易车 - 二手车交易平台

基于 Spring Boot + MyBatis + Thymeleaf 开发的二手车交易平台系统。

## 技术栈

- Spring Boot 3.4.12
- MyBatis 3.0.5
- Thymeleaf
- MySQL 8.0
- PageHelper 分页插件
- Bootstrap 5.3.0

## 功能模块

### 用户端功能
- 用户注册/登录/退出
- 个人中心（查看和编辑个人信息）
- 车辆浏览（首页、列表、详情、品牌、系列）
- 我的收藏（收藏/取消收藏车辆）
- 浏览历史（支持游客模式）
- 车辆对比（支持多车对比，支持游客模式）
- 关于我们

### 管理端功能
- 品牌管理（增删改查）
- 系列管理（增删改查）
- 车辆信息管理（增删改查、图片上传、上架/下架）
- 用户管理（查看、禁用/启用用户）
- 管理员管理（增删改查）
- 数据字典管理（车况、变速箱、驱动方式等）
- 收藏管理（查看所有用户的收藏）

## 数据库配置

1. 导入 `huiyicar.sql` 到 MySQL 数据库
2. 修改 `src/main/resources/application.properties` 中的数据库连接信息：
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/huiyicar?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai
   spring.datasource.username=root
   spring.datasource.password=root
   ```

## 默认管理员账号

- 用户名：admin
- 密码：123456（需要根据数据库中的实际密码，数据库中使用的是 SHA256 加密）

## 运行项目

1. 确保已安装 JDK 17 和 Maven
2. 配置数据库连接
3. 运行 `HuiyiCarApplication.java`
4. 访问：
   - 用户端：http://localhost:8080
   - 管理端：http://localhost:8080/admin/login

## 文件上传

上传的文件会保存在项目根目录的 `uploads/` 文件夹中，访问路径为 `/uploads/文件名`

## 注意事项

- 密码使用 SHA256 加密
- 游客模式下的浏览历史和对比功能使用 session 存储（实际项目中建议使用 Redis）
- 文件上传路径需要确保有写入权限


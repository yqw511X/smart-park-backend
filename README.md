## 注意事项
1 配置修改
修改【ruoyi-admin】模块中的`application-druid.yml`与`application.yml`标有TODO的数据库与项目端口号配置

2 开发中注意
若需要修改文件上传大小，请看【ruoyi-admin【模块中`application.yml`中servlet配置项的TODO注释

3 项目中已集成【knife4j】至【ruoyi-admin】模块中，注意接口文档的书写规范，标明出入参！

# Smart Park Management System

基于 RuoYi 3.6 和 Spring Boot 开发的智能园区管理系统，面向园区运营场景，实现租户管理、合同管理、账单管理以及在线缴费等核心功能，提高园区数字化管理效率。

## ✨ 功能模块

- 🔐 用户登录注册（JWT 身份认证）
- 👥 租户申请、审批与管理
- 📄 合同创建、编辑、续签及退租管理
- 💰 周期账单与临时费用生成
- 💳 集成支付宝沙箱支付，实现在线缴费
- 📊 后台管理系统（基于 RuoYi 3.6）

## 🛠 技术栈

- RuoYi 3.6
- Spring Boot
- Spring Security
- MyBatis
- MySQL
- Redis
- JWT
- Maven
- Alipay Sandbox API

## 📌 项目特点

- 基于 RuoYi 权限框架快速开发
- 前后端分离架构
- 支持在线支付业务流程
- 面向智能园区运营管理场景

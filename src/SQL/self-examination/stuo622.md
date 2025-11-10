### 概要介绍系统
#### 本系统名为：学生选课考试信息系统
#### 技术栈为：
##### 后端：springboot+mybtis-plus
##### 前端为：vue2
##### 后端mysql 我设计了六张表 身份表admin student teacher date(日期事件) course(课程表设置了外键tid 与teacher的主键关联) 
##### stucourse表(课程学生关系表 外键cid 与 course主键关联，sid 与 student主键 关联)
### 后端Springboot 首先有
 1. #### 代码生成器CodeGenerator类
 2. #### mybatisplus提供的分页工具  MybatisPlusConfig. public MybatisPlusInterceptor mybatisPlusInterceptor()方法
 3. #### mybatisplus提供的分页工具  Mypage对分页数的分装
 4. #### 对结果集的封装Result类,提供了code状态码，msg状态信息，total数据条数，Object data结果集。
 5. ####  CorsConfig 跨域异常处理axios 
 6. #### 后端自定校验器 校验密码异常PasswordValidator类 在controller中使用
 7. #### 实体类CourseCustom类集成了Course类是针对多表查询的，在后端是持久层与业务层交互的工具，映射mysql中的字段属性 ，在前端是前端发送数据给后端分装的容器

### 前端vue2 所有的页面都会在StuHome.vue 中展示单页面
1. #### StuHome 中有StuHeader组件，StuAside组件，StuFoot组件，这些都是工具组件，用于搭建框架，主要的是Main
2. #### Main的各个组件是主要的，用于去展现业务主要逻辑的，由 <!-- 主体内容区（子路由渲染位置） --> <router-view/> router-view 去渲染配和StuAside，
3. #### router文件加下index.js 是写路由跳转的逻辑的StuLogin,StuHome和他的子路由StudentManger,TeacherManger等
4. #### eventbus文件加下evenbus.js 是创建了一个全局的事件总线，可以被各个组件映入后去使用
<img alt="图片" height="400" src="img.png" width="400"/>
<img src="img_1.png" height="400" width="400" alt="图片">


    
####    //触发事件eventBus.$emit('toggle-aside'); //监听切换事件，更新图标eventBus.$on('toggle-aside'}
5. #### App.vue全局Home必不可少的<router-view></router-view> 所有的组件都要在这导航
6. #### main.js全局的js库axios,router要在这里去引入才能被使用,也可以在这里定义全局变量this.$httpUrl被引用 Vue.prototype.$httpUrl='http://localhost:8045'创建
    
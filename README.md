# Java 学习笔记与代码仓库

> 记录 Java 学习历程，持续整理课件、课堂代码、练习、笔记与思维导图。

本仓库是个人学习 Java 后端开发的学习记录，内容覆盖：

- **JavaSE**：Java 基础语法、面向对象、常用工具类、集合、IO 流、多线程、Lambda 表达式与函数式编程、反射与注解
- **数据库**：MySQL 入门、子查询与 SQL 练习
- **持久层与构建工具**：JDBC、Maven、MyBatis
- **JavaWeb 前端基础**：HTML、CSS、JavaScript 基础、事件、BOM、DOM、表单操作，以及 jQuery 与 Ajax

## 学习内容

### JavaSE 与数据库

| 模块 | 主要内容 |
| --- | --- |
| Java 基础 | 初识 Java、数据类型、流程控制、数组与数组补充 |
| 面向对象 | OOP 基础、OOP 进阶、多态与抽象类、内部类与异常处理 |
| 常用工具类与集合 | 常用工具类、工具类补充、泛型与集合框架 |
| IO 与多线程 | IO 流、多线程、多线程补充 |
| 函数式编程 | Lambda 表达式、函数式编程 |
| 反射与注解 | 反射、注解 |
| MySQL | MySQL 入门、子查询、SQL 练习题 |
| JDBC | JDBC 基础与数据库访问练习 |
| Maven | Maven 多模块项目练习 |
| MyBatis | MyBatis 配置、Mapper 与基础练习 |

### JavaWeb 前端基础

| 专题目录 | 主要内容 | 配套资料 |
| --- | --- | --- |
| `HTML+CSS/HTML` | 基础语法、常用标签、超链接、图片、表格、表单、字符实体 | HTML 示例、`笔记.md`、`HTML.xmind` |
| `HTML+CSS/CSS` | 基础语法、选择器、背景/文本/字体、display、浮动、盒子模型 | CSS 示例、`笔记.md`、`CSS.xmind` |
| `HTML+CSS/resume` | 个人简历页面综合练习 | 静态页面代码 |
| `JS` | 基本用法、变量与数据类型、类型转换、数组、函数、内置对象、对象、序列化与反序列化 | JS 示例、`笔记.md`、`JavaScript.xmind` |
| `JS事件` | 事件流（冒泡与捕获）、事件处理程序、常用事件 | 示例、`笔记.md`、`JS事件.xmind` |
| `JS Bom对象` | 系统对话框、打开/关闭窗口、时间函数、history、location | 示例、`笔记.md`、`JS Bom对象.xmind` |
| `JS Dom对象` | 节点类型、获取节点、创建/插入/查找/删除节点 | 示例、`笔记.md`、`JS Dom对象.xmind` |
| `JS表单` | 获取表单及表单元素、单选/多选/下拉选项、提交表单、表单校验 | 示例、`笔记.md`、`JS表单.xmind` |
| [Jquery](./JavaWeb/Jquery/) | 13 个示例：DOM 与 jQuery 对象、选择器、元素操作、遍历、事件绑定 | [笔记](./JavaWeb/Jquery/笔记.md) · [思维导图](./JavaWeb/Jquery/Jquery.xmind) |
| [JqueryAjax](./JavaWeb/JqueryAjax/) | 3 个示例：`$.ajax()`、`$.get()` 与 `$.post()`、`$.getJSON()` | [笔记](./JavaWeb/JqueryAjax/笔记.md) · [思维导图](./JavaWeb/JqueryAjax/JqueryAjax.xmind) |

## 仓库结构

```text
Study/
├── JavaSE/
│   ├── 1.初识JAVA/ ... 17.Mysql_子查询/   # 按学习顺序编号的 JavaSE 专题
│   ├── MySQL入门-1/ ... MySQL入门-4/     # MySQL 入门资料
│   ├── MySQL资料/                        # SQL 练习题与补充资料
│   ├── JDBC1218/                         # JDBC 练习工程
│   ├── maven1219/                        # Maven 多模块练习
│   └── Mybatis1221/                      # MyBatis 练习工程
├── JavaWeb/
│   ├── HTML+CSS/
│   │   ├── HTML/
│   │   ├── CSS/
│   │   └── resume/
│   ├── JS/
│   ├── JS事件/
│   ├── JS Bom对象/
│   ├── JS Dom对象/
│   ├── JS表单/
│   ├── Jquery/
│   └── JqueryAjax/
└── README.md
```

## 资料说明

### JavaSE

- `课件/`：课程 PDF 课件
- `课堂笔记/`：课堂笔记文档
- `课堂代码/`、`上课代码/`：课堂练习源码
- `作业/`：课后作业
- 部分专题还包含 `课堂素材/`、`资料/` 等补充目录

### JavaWeb

- `.html`：对应知识点的示例页面，按文件名中的编号学习
- `笔记.md`：该专题的知识点整理
- `.xmind`：与笔记对应的思维导图，可用 Xmind 打开
- `img/`、`css/`、`js/`：页面所需的静态资源

JavaScript 专题的 HTML 文件只保留代码，原注释已整理到对应的 `笔记.md`；部分较长的代码示例放在对应思维导图主题的备注（Notes）中。

## 如何使用

- **查看网页示例**：用浏览器打开编号页面，按 `F12` 查看控制台输出。两个 jQuery 项目均自带 jQuery 4.1.0，无需额外安装。
- **运行 Ajax 示例**：通过编辑器的本地 HTTP 预览功能打开页面，在开发者工具的“网络”面板查看请求。项目只提供静态数据，测试 `$.post()` 需要支持 POST 的服务端接口。
- **复习知识点**：阅读各专题的 `笔记.md`，或使用 Xmind 打开对应的 `.xmind` 思维导图。
- **运行 JavaSE 代码**：使用 IntelliJ IDEA 打开对应的源码目录或工程，Maven、MyBatis 工程可通过 `pom.xml` 导入依赖。
- **运行数据库示例**：JDBC、MyBatis 示例运行前，需要先准备本地 MySQL 数据库并修改对应的数据库连接配置。

## 学习进度

- [x] JavaSE 基础与进阶
- [x] MySQL、JDBC、Maven、MyBatis
- [x] HTML + CSS
- [x] JavaScript 基础
- [x] JavaScript 事件、BOM、DOM、表单
- [x] jQuery 基础：选择器、元素操作与事件绑定
- [x] jQuery Ajax：请求配置、数据读取与 JSON 解析

后续学习内容会继续补充到本仓库。

## 远程仓库

- **GitHub**：<https://github.com/Juan706-hyx/Study.git>
- **Gitee**：<https://gitee.com/Juan0706Hu/Study.git>

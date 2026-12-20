# FreeFlight
一个简单的模组，让你能够不用烟花火箭直接飞行

## 开发启动

需要 Java 21。根项目的 `freeflight runs` 任务组提供四个客户端启动入口：

| 任务 | 加载器 | Minecraft |
| --- | --- | --- |
| `runFabricClient121` | Fabric | 1.21 |
| `runFabricClient1211` | Fabric | 1.21.1 |
| `runNeoForgeClient121` | NeoForge | 1.21 |
| `runNeoForgeClient1211` | NeoForge | 1.21.1 |

在 IntelliJ IDEA 的 Gradle 工具窗口重新加载项目后，可在 `FreeFlight > Tasks > freeflight runs` 中双击启动，也可以在终端运行，例如：

```powershell
.\gradlew.bat runFabricClient121
.\gradlew.bat runNeoForgeClient121
```

四个入口共用同一套源码，各自解析对应版本的 Minecraft 和加载器依赖。运行文件位于加载器模块的 `run/<版本>/`，编译输出位于根目录的 `build/launch/<版本>/`，互不覆盖。常规构建仍使用 [gradle.properties](gradle.properties) 中的 1.21.1 基线。

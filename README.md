# FreeFlight
一个简单的模组，让你能够不用烟花火箭直接飞行

## 版本支持

需要 Java 21。构建命令：

```powershell
.\gradlew.bat build
```

发布产物由 [gradle.properties](gradle.properties) 中的 1.21.1 基线构建，同一 jar 覆盖 Minecraft 1.21-1.21.3；1.21.2 与 1.21.3 与基线共用同一加载器版本（Fabric Loader 0.16.14 / NeoForge 21.x），不再提供单独的多版本开发启动项。

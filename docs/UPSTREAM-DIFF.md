# 平台关系与功能差异

项目作者与代码来源见 [项目沿革与致谢](ACKNOWLEDGEMENTS.md)。YunX-Z 面向 macOS，在既有 Mac 工程上补齐桌面功能，并提供 X 解析扩展。

| 范围 | YunX-Z 的处理 |
| --- | --- |
| Android 系统能力 | 使用 macOS 文件系统、JCEF 登录、JDBC、菜单栏和系统通知替代 Android 专属接口。 |
| 桌面功能补齐 | 整合 Windows 桌面功能体系中的视频/媒体、多账号、浏览器助手、镜像与下载能力；详见 [适配说明](MACOS-PARITY.md)。 |
| Windows 专属调用 | 按 Mac 能力处理 Finder、代理、凭证保护、休眠和进度；不使用 Win32 嵌窗与通知实现。 |
| 媒体引擎 | 区分 Apple Silicon 与 Intel，提供 FFmpeg 私有安装与 JavaFX 预览；独立 FFplay 需另行安装。 |
| X 公开媒体 | 本项目新增解析与浏览器下载入口，支持视频、动图和原图。 |
| 数据兼容 | 保留既有 Mac 数据目录与密钥读取兼容，补充账号迁移与备份处理。 |
| 发布 | 两种 Mac 架构分别测试、打包与启动检查，提供 DMG / PKG。 |

功能可用性及已知差异见 [功能清单](FEATURES.md)、[适配说明](MACOS-PARITY.md) 和 [验证说明](VALIDATION.md)。

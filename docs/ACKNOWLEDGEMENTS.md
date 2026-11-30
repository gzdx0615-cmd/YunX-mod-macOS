# 项目沿革与致谢

## YunX-Z 的维护与完善

[gzdx0615-cmd](https://github.com/gzdx0615-cmd) 持续维护 YunX-Z，完善桌面功能整合与 macOS 适配，加入 X 解析、抖音 MP3 音频保存，并维护测试和版本发布。

YunX-Z 在已有 macOS 工程基础上，对照 Windows 桌面版更完整的功能体系推进整合，处理平台依赖、系统调用、媒体引擎、凭证兼容及构建分发差异。新增 X 公开帖子解析与下载入口、抖音视频解析后保存 MP3 音频，并补充测试和双架构发布流程。功能实现与验证边界分别见 [适配说明](MACOS-PARITY.md) 和 [验证说明](VALIDATION.md)。

## 开源沿革

| 项目 / 作者 | 与本项目的关系 |
| --- | --- |
| [CYQawa / YunX](https://github.com/CYQawa/YunX) | Android 原始项目，提供 YunX 项目的早期基础与相关实现。 |
| [tidain / YunX-Desktop](https://github.com/tidain/YunX-Desktop) | Windows 桌面项目，是本次桌面功能补齐的重要代码来源与功能对照依据。 |
| [QYss777 / YunX-macOS](https://github.com/QYss777/YunX-macOS) | 既有 macOS 移植项目，提供本项目起步时的 Mac 工程和平台适配基础。 |

三位作者的工作构成项目的重要基础。YunX-Z 在此基础上持续推进 macOS 功能整合和扩展；既有实现的作者归属不因整合而改变。

## 代码来源记录

本次整合使用 macOS 基线 `b6456090b49953b161f95146d7dc9ead97df58e4` 与 Windows 基线 `00a030f778a65840e9be65baecb15497a94b04ec`。更早的历史关系保留在 Git 历史中。

项目继续遵循 [AGPL-3.0](../LICENSE)，保留源码中的版权和许可声明，参见 [NOTICE](../NOTICE)。第三方组件适用各自的许可证。

## GitHub Contributors 的含义

Contributors 根据默认分支的提交历史及 GitHub 关联身份自动统计，并有缓存延迟。它不等于项目作者列表，也不能完整衡量功能设计、整合、移植和维护工作。提交整理后数量会变化，来源与分工以本说明和代码记录共同体现。

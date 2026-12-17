# OriginOS 7 透明底第三方图标包（双风格工程合集）

![OriginOS 7 透明底第三方图标包双风格预览](./assets/preview.png)

适用于 vivo **OriginOS 7**（同时兼容标准 ADW / Nova / ColorOS 等第三方图标包协议）的安卓透明底异形图标包源码与预编译 APK 合集。

两套图标包采用**独立包名（`applicationId`）**，可同时安装在手机上随时切换；全部图标均为去背景透明底 PNG（256×256），且已移除会触发 OriginOS 7 空白方框遮挡的 `iconback` / `iconmask` / `iconupon` 标签。

## 收录内容

| 风格 | 工程目录 | 应用名 | 包名（`applicationId`） | 图标 / 映射数量 | 预编译 APK |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **大眼萌猫透明底（v2 精修）** | `OriginOS_CatTransparentPack/` | 大眼萌猫透明图标 | `com.custom.caticons` | 205 个 PNG / 213 条映射 | `release-apks/OriginOS_CatTransparentPack_v2-debug.apk` |
| **灵魂涂鸦透明底** | `OriginOS_DoodleTransparentPack/` | 灵魂涂鸦透明图标 | `com.custom.doodleicons` | 205 个 PNG / 213 条映射 | `release-apks/OriginOS_DoodleTransparentPack-debug.apk` |

> 各子工程内另附 `bonus_鱼眼魔性透明底_9个/` 透明底混搭图标（共 9 个），需要时可直接拷贝覆盖到对应工程的 `app/src/main/res/drawable-nodpi/` 目录后重新编译。

## 直接安装（免编译）

直接从 [`release-apks/`](./release-apks/) 下载对应 APK 安装，或通过 ADB 覆盖安装：

```bash
adb install -r release-apks/OriginOS_CatTransparentPack_v2-debug.apk
adb install -r release-apks/OriginOS_DoodleTransparentPack-debug.apk
```

### 在 OriginOS 7 上启用
1. 打开手机 **设置 > 桌面、锁屏与壁纸 > 图标 > 已下载**。
2. 如之前装过旧版图标包，建议先切换一次**系统默认风格**清除桌面图标缓存，再切回 **大眼萌猫透明图标** 或 **灵魂涂鸦透明图标**。

## 从源码编译

环境要求：**JDK 17+**、**Android SDK**（`compileSdk = 35`，`minSdk = 26`，`targetSdk = 35`）。

以编译「大眼萌猫透明底」为例：

```bash
cd OriginOS_CatTransparentPack
# 如未设置 ANDROID_HOME，可在当前目录创建 local.properties 写入 sdk.dir=<你的 Android SDK 路径>
./gradlew :app:assembleDebug
```

Windows PowerShell：

```powershell
cd OriginOS_CatTransparentPack
.\gradlew.bat :app:assembleDebug
```

编译产物位于 `app/build/outputs/apk/debug/app-debug.apk`。

## 目录结构

```text
OriginOS-Transparent-IconPack/
├── .gitignore
├── README.md
├── assets/
│   └── preview.png                    # 双风格预览海报
├── release-apks/
│   ├── OriginOS_CatTransparentPack_v2-debug.apk
│   └── OriginOS_DoodleTransparentPack-debug.apk
├── OriginOS_CatTransparentPack/       # 大眼萌猫透明底 v2 精修源码（含 Gradle Wrapper 8.9）
└── OriginOS_DoodleTransparentPack/    # 灵魂涂鸦透明底源码（含 Gradle Wrapper 8.9）
```

# RemoteTencentTV —— 腾讯视频遥控器外壳

一个 Android TV 启动器外壳，用于在电视/盒子上启动「腾讯视频HD/车机版」(`com.tencent.qqlivepad`)，
复用你已有的**手机 VIP** 账号，并做基础遥控器（D-pad）适配。本工程不重写播放器，只负责「启动 + 按键映射」。

> ⚠️ 风险提示：此用法违反腾讯视频服务条款；腾讯可能通过设备特征识别 TV 并限制 VIP 播放，
> 方案可能随时因腾讯更新失效。第三方车机版 APK 需自行校验安全。仅作个人技术尝试。

## 1. 准备目标 APK（自行下载，本工程不内置）

- 包名：`com.tencent.qqlivepad`，版本：`v3.4.3.5402`
- 获取：第三方镜像站（如 3673.com / 6ll.com 的「腾讯视频HD」入口）
- **安全校验**：安装前务必比对 MD5，应等于
  `e32650557013e7d593566fff313886d6`
  建议用杀软扫描后再安装。
- 想用官方手机版 `com.tencent.qqlive` 也可，在「设置」里改包名即可（布局偏手机，横屏+方向键基本可用）。

## 2. 构建

本机需装有 Android SDK / Android Studio（或用 `./gradlew`）。

- Android Studio：打开 `RemoteTencentTV/` 目录 → Sync → Build → Generate Signed APK
- 命令行（需 gradle wrapper）：
  ```
  ./gradlew assembleRelease
  ```

## 3. 安装与验证

```bash
adb install app/build/outputs/apk/release/app-release.apk
# 侧载目标 APK（从 U 盘或 adb）
adb install com.tencent.qqlivepad_v3.4.3.5402.apk
```

模拟遥控器验证（无需真机）：
```bash
adb shell input keyevent KEYCODE_DPAD_CENTER
adb shell input keyevent KEYCODE_DPAD_UP
adb shell input keyevent KEYCODE_MENU
```

## 4. 使用

1. 电视首页会出现「腾讯视频遥控器外壳」卡片，进入后：
   - 已装目标 APK → 点「打开腾讯视频HD」直接启动；
   - 未装 → 点「安装APK」，从 U 盘/存储选 APK 安装。
2. 设置里可切换目标包名、开启「按键助手」。
3. 开启助手后，进入系统 **设置 → 无障碍**，启用本服务，方可拦截按键。

## 5. 遥控器按键映射

车机版自身已支持键盘/方向键，导航（上下左右、OK 选片）由腾讯视频自己处理，本外壳不干预。

开启「按键助手」后额外映射（在设置中可逐项开关，默认仅开启菜单键→播放/暂停，不影响导航）：

| 遥控器按键 | 映射为 | 默认 |
|---|---|---|
| 菜单键 (MENU) | 播放/暂停 (MEDIA_PLAY_PAUSE) | 开 |
| 上/下方向键 | 音量加减 | 关（开启会占用上下导航） |

> 说明：确认键(OK/DPAD_CENTER)刻意不拦截，否则会破坏选片导航。
> 若你的遥控器有独立播放/暂停键，系统会直接送达播放器，无需本助手。

## 6. TV 检测规避（取决于你的设备）

目标 App 通过系统 `android.software.leanback` 特性判断是否电视。

- **非 Leanback 认证的普通安卓盒子**：基本不会被限，推荐。
- **真 Android TV / Google TV**：可能识别为 TV 并限制 VIP 播放，需 root 后将该 system feature 伪装为 false
  （超出本外壳范围）。

## 7. 已知限制

- 违反腾讯 ToS；方案随时可能失效。
- 车机版停留在老版本（v3.4.3.5402），部分新剧源/接口可能异常。
- banner/icon 为占位蓝色块，可在 `res/drawable` 替换为正式图。

# KMMTodo

## 目的

Android と iOS 向けのシンプルな Kotlin Multiplatform (KMP) プロジェクト
主な目的は、Room を用いた共通のデータベース実装と、Compose Multiplatform を用いた共通のUI実装の簡単なサンプル

## 技術スタック (想定)

*   **Kotlin Multiplatform (KMP)**: Android と iOS 間でのコード共有
*   **Kotlin**: 略
*   **Compose Multiplatform**: Android と iOS で共有されるUIの構築
*   **Room**: 共通データベースソリューション (KMP対応版)

## プロジェクト構成

*   `composeApp/`: 共通ロジックと共通UIを含む Kotlin Multiplatform モジュール
    *   `commonMain/`: 全プラットフォームで共有されるコード (UI、Roomエンティティ、DAO、リポジトリなど)
    *   `androidMain/`: Android 固有のコード (RoomデータベースのAndroid向けセットアップ、Activityなど)
    *   `iosMain/`: iOS 固有のコード (RoomデータベースのiOS向けセットアップ、ViewControllerなど)
*   `iosApp/`: iOS アプリケーションの Xcode プロジェクト (主に `composeApp` をホスト)

## セットアップと実行

1.  **リポジトリをクローン**: `git clone https://github.com/yasuda-donuts/KMMTodo.git`
2.  **Android Studioで開く**: プロジェクトのルートディレクトリを Android Studio で開く
3.  **必要なプラグインの確認**: Kotlin Multiplatform Mobile プラグインなどが正しくインストールされていることを確認
4.  **Gradle Sync**: プロジェクトを開いた後、Gradle の同期を行う

### Android アプリケーション

*   Android Studio の実行構成から `composeApp` (または該当するAndroidアプリケーションモジュール名) を選択
*   エミュレータまたは実機で実行

<img src="/screenshots/androidAppScreenshot.png" alt="Android App Screenshot" width="300"/>

### iOS アプリケーション

*   **Android Studioから実行**: Android Studio の実行構成から `iosApp` (または該当するiOSアプリケーションターゲット名) を選択し、iOSシミュレータまたは実機で実行。
*   **Xcodeから実行 (代替またはデバッグ時)**:
    *   ターミナルで `iosApp` ディレクトリに移動し、必要に応じて `./gradlew :composeApp:embedAndSignAppleFrameworkForXcode` を実行してフレームワークをビルド。
    *   `iosApp` ディレクトリ内の `.xcodeproj` または `.xcworkspace` ファイルを Xcode で開く
    *   Xcode でビルドし、シミュレータまたは実機で実行

<img src="/screenshots/iosAppScreenshot.png" alt="iOS App Screenshot" width="300"/>
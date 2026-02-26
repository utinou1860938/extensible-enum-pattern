# Enum Options API Demo

Spring Bootを使用したEnumオプション公開APIのデモアプリケーションです。

## 概要

`@ExposedOptions`アノテーションを付与したEnumクラスを自動的にスキャンし、フロントエンド向けのセレクトオプション形式でAPIとして公開します。

## 動作環境

- Java 25
- Spring Boot 4.0.3

## 起動方法

```bash
./gradlew bootRun
```

## API

### GET /api/options

全ての公開Enumオプションを取得します。

**レスポンス例:**

```json
{
  "approval-status": {
    "values": ["PENDING", "APPROVED", "REJECTED"],
    "labels": {"PENDING": "申請中", "APPROVED": "承認済", "REJECTED": "却下"}
  },
  "payment-method": {
    "values": ["CREDIT", "CASH"],
    "labels": {"CREDIT": "クレジット", "CASH": "現金"}
  }
}
```

## 使い方

### 1. Enumを作成して `@ExposedOptions` を付与

```java
@ExposedOptions
public enum ApprovalStatus {
    PENDING,
    APPROVED,
    REJECTED
}
```

### 2. ラベルを設定ファイルに定義

`src/main/resources/constants/business-labels.yml`:

```yaml
business:
  labels:
    approval-status:        # Enum名をkebab-caseに変換したキー
      PENDING: "申請中"
      APPROVED: "承認済"
      REJECTED: "却下"
```

### 3. スキャン対象パッケージを設定

`src/main/resources/constants/business-labels.yml`:

```yaml
app:
  option-enum:
    base-package: com.example.demo  # スキャン対象のルートパッケージ
```

## プロジェクト構成

```
src/main/java/com/example/demo/
├── DemoApplication.java          # メインクラス
├── OptionsController.java        # REST APIコントローラー
├── HelloController.java          # 動作確認用コントローラー
└── enums/
    ├── ApprovalStatus.java       # サンプルEnum
    ├── PaymentMethod.java        # サンプルEnum
    └── config/
        ├── ExposedOptions.java       # マーカーアノテーション
        ├── ExposedEnumRegistry.java  # Enumスキャン・登録
        ├── EnumLabelsProperties.java # ラベル設定プロパティ
        ├── EnumLabelInitializer.java # ラベル初期化
        ├── EnumLabelStore.java       # ラベル保持ストア
        └── OptionsBundle.java        # レスポンス用レコード
```

## 設定ファイル

| ファイル | 説明 |
|---------|------|
| `application.properties` | Spring Boot設定、外部YAMLのインポート |
| `constants/business-labels.yml` | Enumラベル定義、スキャンパッケージ設定 |
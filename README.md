# java-inventory-manager

[日本語](#日本語) | [English](#english)

---

## 日本語

コマンドラインで使える、Java製の在庫管理ツールです。商品の登録・在庫数の増減・検索・在庫不足の確認ができ、データはCSVファイルに保存されます。

### 主な機能

- **一覧表示**：全商品と在庫金額（数量 × 単価）の合計を表示
- **商品登録**：ID・商品名・カテゴリ・数量・単価・在庫警告ライン（この数量以下で警告）を入力
- **在庫数の変更**：入庫は `3`、出庫は `-1` のように増減を入力。在庫がマイナスになる変更は受け付けません
- **検索**：ID・商品名・カテゴリで部分一致検索（大文字・小文字を区別しない）
- **在庫不足の確認**：警告ライン以下の商品を一覧表示（一覧では `<< low` と表示）
- **削除**：IDを指定して商品を削除
- **入力チェック**：ID・商品名の空欄、数量・単価のマイナス値、数字以外の入力、IDの重複を防ぎます

### 使用技術

- Java（標準ライブラリのみ、外部ライブラリなし）
- データ保存：CSVファイル（`inventory_data.csv`）

### フォルダ構成

```
src/
├── Main.java                   # メニュー表示と入力処理
├── model/Product.java          # 商品データ（CSVとの変換もここ）
├── service/InventoryService.java  # 登録・更新・検索などの処理
└── util/CsvStorage.java        # CSVファイルの読み込み・保存
```

画面（`Main`）、処理（`InventoryService`）、データ（`Product`）、保存（`CsvStorage`）を分けて作りました。

### 実行方法

Java 11以上が必要です。プロジェクトのフォルダで次を実行します。

```bash
javac -d out $(find src -name "*.java")
java -cp out Main
```

初回起動時はサンプル商品が4件登録されます。データは実行したフォルダの `inventory_data.csv` に保存され、次回起動時に読み込まれます。

### 工夫した点

- 変更があるたびにCSVへ保存するので、途中で終了してもデータが残ります
- CSVの壊れた行は読み飛ばし、ツールが止まらないようにしました
- 商品名にカンマが含まれるとCSVが崩れるため、保存時にカンマを取り除いています

---

## English

A command-line inventory manager written in Java. You can add products, change stock levels, search, and check for low stock. Data is saved to a CSV file.

### Features

- **List** all products with the total stock value (quantity × price)
- **Add** a product: ID, name, category, quantity, price, and a low-stock warning level
- **Change quantity**: enter `3` for incoming stock or `-1` for outgoing. Changes that would make stock negative are rejected
- **Search** by ID, name or category (partial match, case-insensitive)
- **Low stock**: lists products at or below their warning level (marked `<< low` in the list)
- **Delete** a product by ID
- **Input checks**: empty ID or name, negative quantity or price, non-numeric input and duplicate IDs are all rejected

### Built with

- Java (standard library only, no external libraries)
- Storage: CSV file (`inventory_data.csv`)

### Structure

```
src/
├── Main.java                   # menu and user input
├── model/Product.java          # product data (and CSV conversion)
├── service/InventoryService.java  # add, update, search, etc.
└── util/CsvStorage.java        # reading and writing the CSV file
```

The menu (`Main`), logic (`InventoryService`), data (`Product`) and storage (`CsvStorage`) are kept in separate classes.

### How to run

Requires Java 11 or newer. From the project folder:

```bash
javac -d out $(find src -name "*.java")
java -cp out Main
```

On the first run, four sample products are added. Data is saved to `inventory_data.csv` in the folder you run it from and loaded again next time.

### Notes

- The CSV is saved after every change, so nothing is lost if the program is closed
- Broken rows in the CSV are skipped instead of crashing the tool
- Commas are removed from names when saving, because they would break the CSV format

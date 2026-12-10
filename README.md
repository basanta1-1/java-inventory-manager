# java-inventory-manager

[日本語](#日本語) | [English](#english)

## 日本語

Javaで作った、コマンドラインの在庫管理ツールです。Javaの練習のために作りました。

### できること

- 商品の一覧（在庫金額の合計も表示）
- 商品の登録・削除
- 在庫数の変更（入庫は `3`、出庫は `-1` のように入力）
- ID・商品名・カテゴリで検索
- 在庫が少ない商品の確認
- データはCSVファイル（`inventory_data.csv`）に保存

### フォルダ

```
src/
├── Main.java
├── model/Product.java
├── service/InventoryService.java
└── util/CsvStorage.java
```

### 実行方法

Java 11以上で動きます。

```bash
javac -d out $(find src -name "*.java")
java -cp out Main
```

最初に起動したときはサンプルの商品が4つ入ります。

---

## English

A command-line inventory manager I made in Java to practice.

### Features

- list products (with the total stock value)
- add and delete products
- change stock (type `3` for incoming, `-1` for outgoing)
- search by ID, name or category
- show products with low stock
- data is saved to a CSV file (`inventory_data.csv`)

### Folders

```
src/
├── Main.java
├── model/Product.java
├── service/InventoryService.java
└── util/CsvStorage.java
```

### How to run

Needs Java 11 or newer.

```bash
javac -d out $(find src -name "*.java")
java -cp out Main
```

The first time you run it, 4 sample products are added.

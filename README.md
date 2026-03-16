# Study Task Manager

Study Task Manager は、学習教材・ToDo・学習記録をひとまとめに管理するための学習用 Web アプリです。  
Spring Boot 3、Thymeleaf、Spring Data JPA、H2 Database を使って、MVC の基本構成を追いながら実際に動くアプリとして学べるように作っています。

このプロジェクトは、次のような人を想定しています。

- Java と Spring Boot の基本構成を学びたい
- Controller / Service / Repository の役割分担を実際のコードで理解したい
- 学習記録アプリを題材に CRUD を一通り体験したい
- 学習しながら少しずつ機能追加できる土台がほしい

## 1. このアプリでできること

MVP として、まず必要な機能に絞って実装しています。

- 教材一覧表示
- 教材登録
- 教材編集
- 教材削除
- タスク一覧表示
- タスク登録
- タスクの完了 / 未完了切り替え
- タスク削除
- 学習記録一覧表示
- 学習記録登録
- ホーム画面での簡易集計
- 学習記録 CSV 出力
- Python スクリプトでの CSV 集計

## 2. まず最初にどう使うか

最初は次の順番で触ると分かりやすいです。

1. ホーム画面を開く
2. 教材を1件登録する
3. その教材に対してタスクを1件登録する
4. 学習記録を1件登録する
5. ホーム画面に戻って件数や学習時間が増えていることを確認する
6. 学習記録一覧から CSV を出力する
7. Python スクリプトで CSV を集計する

この順番で触ると、「教材 -> タスク -> 学習記録 -> 集計」の流れがつながって見えます。

## 3. 画面一覧

- `/`
  - ホーム画面
  - 未完了タスク数、今日の学習時間、今月の学習時間、教材数を表示
- `/books`
  - 教材一覧画面
- `/books/new`
  - 教材登録画面
- `/books/{id}/edit`
  - 教材編集画面
- `/tasks`
  - タスク一覧画面
- `/tasks/new`
  - タスク登録画面
- `/records`
  - 学習記録一覧画面
- `/records/new`
  - 学習記録登録画面
- `/records/export`
  - 学習記録 CSV 出力

## 4. 起動方法

### Windows

このプロジェクトには Maven Wrapper を入れているので、Maven を別で入れていなくても動かせます。

```powershell
cd C:\Users\user\Documents\Playground\study-task-manager
.\mvnw.cmd spring-boot:run
```

起動後、ブラウザで次を開いてください。

- アプリ: [http://localhost:8080](http://localhost:8080)
- H2 Console: [http://localhost:8080/h2-console](http://localhost:8080/h2-console)

### Linux / macOS

```bash
cd /path/to/study-task-manager
chmod +x mvnw
./mvnw spring-boot:run
```

## 5. jar を作って実行する方法

```powershell
.\mvnw.cmd clean package
java -jar target/study-task-manager-0.0.1-SNAPSHOT.jar
```

Linux では次の形でも実行できます。

```bash
./mvnw clean package
java -jar target/study-task-manager-0.0.1-SNAPSHOT.jar
```

## 6. Python 集計スクリプトの使い方

学習記録 CSV を教材別・月別に集計する補助スクリプトを入れています。

対象ファイル:

- [scripts/aggregate_csv.py](./scripts/aggregate_csv.py)
- [docs/sample-study-records.csv](./docs/sample-study-records.csv)

実行例:

```powershell
python scripts/aggregate_csv.py docs/sample-study-records.csv
```

出力例:

- 教材別の合計学習時間
- 月別の合計学習時間

## 7. コード品質チェックの使い方

このプロジェクトでは、Java と Python のコード品質を自動で見られるように設定しています。

### Java で使っているもの

- Spotless
  - 自動整形
  - インデント、改行、import 整理、全体のコードスタイルをそろえる
- Checkstyle
  - 命名規則
  - 未使用 import
  - 基本的な書き方のルール確認
- PMD
  - 危ない書き方
  - バグにつながりやすいコードの検出
- Error Prone
  - コンパイル時により厳しめの危険パターンを検出

### Python で使っているもの

- Ruff
  - 未使用 import
  - import 並び順
  - 命名
  - 危ない書き方
- Black
  - 自動整形
  - インデントや改行位置の統一

### Java のチェック方法

通常の Java チェックは次でまとめて実行できます。

```powershell
.\mvnw.cmd verify
```

Linux / macOS:

```bash
./mvnw verify
```

### Java の自動整形

Java の整形だけ行いたい場合は次です。

```powershell
.\mvnw.cmd spotless:apply
```

### Error Prone を使った追加チェック

Error Prone は少し重めなので、通常の `verify` とは分けて profile で実行できるようにしています。

```powershell
.\mvnw.cmd -Perrorprone -DskipTests compile
```

### Python のチェック方法

最初にツールを入れます。

```powershell
python -m pip install -r requirements-dev.txt
```

Ruff:

```powershell
python -m ruff check scripts
```

Black:

```powershell
python -m black --check scripts
```

整形も含めて Black を反映したい場合:

```powershell
python -m black scripts
```

### まとめてチェックするスクリプト

Windows:

```powershell
.\scripts\check_all.ps1
```

Linux / macOS:

```bash
chmod +x scripts/check_all.sh
./scripts/check_all.sh
```

このスクリプトは次の順で実行します。

1. Java の `verify`
2. Python の `ruff check`
3. Python の `black --check`

## 8. データの関係

このアプリの中心になるテーブルは 3 つです。

### books

教材そのものを管理します。

- タイトル
- カテゴリ
- 学習状況
- メモ

### tasks

教材にひもづく作業を管理します。

- どの教材のタスクか
- タスク名
- 優先度
- 期限
- 完了 / 未完了

### study_records

1 回の学習を 1 件の記録として保存します。

- どの教材を学習したか
- いつ学習したか
- 何分学習したか
- 何を学習したか

## 9. ディレクトリ構成

```text
study-task-manager/
├─ .mvn/
├─ docs/
├─ scripts/
├─ src/
│  └─ main/
│     ├─ java/com/example/studytaskmanager/
│     │  ├─ controller/
│     │  ├─ dto/
│     │  ├─ entity/
│     │  ├─ exception/
│     │  ├─ form/
│     │  ├─ repository/
│     │  ├─ service/
│     │  └─ StudyTaskManagerApplication.java
│     └─ resources/
│        ├─ static/css/
│        ├─ templates/
│        └─ application.yml
├─ mvnw
├─ mvnw.cmd
├─ pom.xml
└─ README.md
```

## 10. 各フォルダの役割

### `controller`

URL を受け取り、画面を返す層です。  
フォーム入力の受付もここで行いますが、業務処理そのものは Service に任せます。

### `service`

アプリの業務ロジックを置く層です。  
「教材を登録する」「タスク状態を切り替える」「学習時間を集計する」といった処理を担当します。

### `repository`

DB アクセスを担当します。  
Spring Data JPA を使って、Entity の保存・検索・集計を行います。

### `entity`

DB テーブルと対応するクラスです。  
`books` `tasks` `study_records` の 3 つが中心です。

### `form`

画面入力を受けるためのクラスです。  
バリデーションもここに書いています。

### `dto`

画面表示や返却用のデータをまとめるクラスです。  
Entity をそのまま View に渡しすぎないために使っています。

### `templates`

Thymeleaf の HTML テンプレートです。  
画面はここで構成しています。

### `static`

CSS などの静的ファイルを置く場所です。

## 11. 代表的なファイルの見方

最初は全部読もうとせず、次の順番がおすすめです。

1. [src/main/java/com/example/studytaskmanager/StudyTaskManagerApplication.java](./src/main/java/com/example/studytaskmanager/StudyTaskManagerApplication.java)
2. [src/main/java/com/example/studytaskmanager/controller/HomeController.java](./src/main/java/com/example/studytaskmanager/controller/HomeController.java)
3. [src/main/java/com/example/studytaskmanager/controller/BookController.java](./src/main/java/com/example/studytaskmanager/controller/BookController.java)
4. [src/main/java/com/example/studytaskmanager/service/BookService.java](./src/main/java/com/example/studytaskmanager/service/BookService.java)
5. [src/main/java/com/example/studytaskmanager/repository/BookRepository.java](./src/main/java/com/example/studytaskmanager/repository/BookRepository.java)
6. [src/main/java/com/example/studytaskmanager/entity/Book.java](./src/main/java/com/example/studytaskmanager/entity/Book.java)
7. [src/main/resources/templates/books/list.html](./src/main/resources/templates/books/list.html)

この順番で追うと、「URL を受ける -> 業務処理をする -> DB を触る -> 画面を返す」の流れが見えやすいです。

## 12. このプロジェクトで意識していること

### KISS

最初から複雑な機能は入れず、まずは確実に動く MVP に絞っています。

### YAGNI

通知、権限管理、複数ユーザー、AI 分析などは今回入れていません。  
今必要なものだけにしています。

### DRY

バリデーションは Form、DB アクセスは Repository、業務処理は Service にまとめて、処理の重複を減らしています。

### SOLID

完全ではありませんが、少なくとも次は意識しています。

- Controller は画面遷移に集中する
- Service は業務処理に集中する
- Repository は DB アクセスに集中する
- 例外処理は GlobalExceptionHandler にまとめる

## 13. エラー時の考え方

このプロジェクトでは、正常系だけではなく異常系も意識しています。

- 存在しない ID を更新・削除しようとしたら例外にする
- 不正な入力値は Form バリデーションで弾く
- 関連データがある教材は削除できないようにする
- 予期しない例外は 500 エラーページで受ける

## 14. 学習用として見てほしいポイント

- `@Controller` と `@Service` の役割の違い
- `@Valid` と `BindingResult` の使い方
- `JpaRepository` を使った CRUD の書き方
- `@EntityGraph` を使った N+1 対策の入口
- `@Transactional` を付ける場所
- DTO / Form を分ける意味
- `application.yml` に設定を逃がす意味

## 15. 今後の拡張候補

- タスク編集機能
- 学習記録の教材別絞り込み
- 学習記録の日付別絞り込み
- 月別集計画面
- テストコード追加
- MySQL 対応
- Flyway によるスキーマ管理
- ログ出力の改善

## 16. 補足

この README は、コードを読む前に全体像をつかみやすくするために書いています。  
細かい実装は各クラスにコメントも追加しているので、README とコードを行き来しながら読むと理解しやすいです。

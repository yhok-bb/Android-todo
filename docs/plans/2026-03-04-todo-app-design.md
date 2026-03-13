# TODOアプリ 設計ドキュメント

作成日：2026-03-04

---

## 機能定義

| 操作 | 詳細 |
|------|------|
| 追加 | タイトルを入力してタスクを作成 |
| 表示 | 作成日時の新しい順にリスト表示 |
| 完了 | チェックで `isDone` を切り替え（取り消しも可） |
| 編集 | タスクをタップ → BottomSheet がそのタスクの内容で開く |
| 削除 | スワイプ or 削除ボタンで削除 |
| 検索 | Phase 4 で実装（それまでは非表示） |

---

## データモデル

```kotlin
data class Task(
    val id: Int = 0,
    val title: String,
    val isDone: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)
```

`id = 0` は Room 自動採番のためのデフォルト値。

---

## 画面構成

```
TaskListScreen
  ├── SearchBar（Phase 4 まで非表示）
  ├── LazyColumn
  │     └── TaskItem × n
  │           ├── Checkbox（完了切り替え）
  │           ├── タイトルテキスト
  │           └── 削除ボタン
  ├── FAB（+ ボタン → BottomSheet を開く）
  └── TaskBottomSheet
        ├── TextField（タイトル入力）
        └── 保存ボタン
```

### 操作フロー

- FAB タップ → BottomSheet が空で開く（追加モード）
- TaskItem タップ → BottomSheet がそのタスクの内容で開く（編集モード）
- Checkbox タップ → 即座に完了状態を切り替え
- 削除ボタン → 即削除（確認ダイアログはスコープ外）

---

## アーキテクチャ

### レイヤー構成

```
UI Layer
  TaskListScreen（Composable）
    └── TaskViewModel
          ├── tasks: StateFlow<List<Task>>
          └── bottomSheetState: StateFlow<BottomSheetState>

Data Layer
  TaskRepository
    └── TaskDao（Room）
```

### BottomSheetState

```kotlin
sealed interface BottomSheetState {
    data object Hidden : BottomSheetState
    data object AddMode : BottomSheetState
    data class EditMode(val task: Task) : BottomSheetState
}
```

### フェーズごとの差し替え計画

| Phase | 状態管理 | データ永続化 |
|-------|---------|------------|
| 1〜2 | `mutableStateOf`（Composable内） | in-memory リスト |
| 3 | `StateFlow`（ViewModel） | in-memory リスト |
| 5 | `StateFlow`（ViewModel） | Room + Flow DAO |

---

## スコープ外

- カテゴリ・タグ・期限
- 並び替えUI（新しい順固定）
- 削除確認ダイアログ
- Phase 6 Navigation Compose（現状はBottomSheet、Phase 6で別画面に移行体験）

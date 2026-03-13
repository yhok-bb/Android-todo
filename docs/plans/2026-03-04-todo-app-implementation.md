# TODOアプリ 実装マイルストーン

**Goal:** Compose + StateFlow + Room を段階的に積み上げながら動くTODOアプリを作る

各Phaseの詳細な進め方は会話の中で決める。

---

## Phase 1：Compose 入門

**習得目標：** `@Composable` / `remember` / `mutableStateOf` / State Hoisting / Recomposition

**マイルストーン：**
- `Task` データクラス ✅
- `TaskItem` Composable（タイトル表示のみ）
- `TaskListScreen`（LazyColumn + in-memoryリスト）
- FAB → `TaskBottomSheet`（追加のみ）

---

## Phase 2：Compose UI 本実装

**習得目標：** LazyColumn の key / TextField状態管理 / Material 3コンポーネント / State Hoisting徹底

**マイルストーン：**
- `TaskItem` に Checkbox・削除ボタン・取り消し線
- `BottomSheetMode`（AddMode / EditMode）
- タスクをタップして編集できる

---

## Phase 3：ViewModel + StateFlow

**習得目標：** StateFlow / `collectAsState()` / sealed interface / `data object`

**マイルストーン：**
- `lifecycle-viewmodel-compose` 依存追加
- `TaskViewModel`（StateFlow で tasks と bottomSheetMode を管理）
- `TaskListScreen` の `remember` を `viewModel()` + `collectAsState()` に差し替え

---

## Phase 4：Coroutines 深掘り + 検索

**習得目標：** Flow オペレーター（map / filter / combine） / エラーハンドリング

**マイルストーン：**
- `searchQuery: StateFlow<String>` を ViewModel に追加
- `combine` で絞り込み済みリストを生成
- `SearchBar` Composable を追加

---

## Phase 5：Room 深掘り

**習得目標：** Flow DAO / CRUD全操作 / Repositoryパターン

**マイルストーン：**
- Room + KSP 依存追加
- `TaskEntity` / `TaskDao` / `TaskDatabase`
- `TaskRepository`
- ViewModel を in-memory から Repository に差し替え

---

## Phase 6：Navigation Compose

**習得目標：** NavHost / バックスタック / Type-safe Navigation

**マイルストーン：**
- Navigation Compose 依存追加
- BottomSheet → 別画面（NavDestination）に移行
- Type-safe ルート定義

---

## Phase 7：テスト

**習得目標：** ViewModel ユニットテスト / Room インメモリテスト / Compose UI テスト

---

## Phase 8：Hilt

**習得目標：** DI の概念 / `@HiltViewModel` / `@Inject`

**マイルストーン：**
- Hilt 依存追加
- 手動 DI → Hilt に移行

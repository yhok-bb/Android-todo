# TODO アプリ 学習ロードマップ

現在フェーズ：**Phase 6（Navigation Compose）**

---

## 前提：天気アプリで習得済み

Java→Kotlin移行 / Thread+Callback / Retrofit+OkHttp / Coroutines基礎（viewModelScope.launch）/ LiveData+ViewModel / Sealed Class / Room基礎（キャッシュ）

---

## Phase 0：企画・設計（0.5日）

### 機能定義
- タスクの追加・表示・完了・削除
- 最小機能に絞る（カテゴリ・期限は後回し）

### 画面設計
- リスト画面（タスク一覧）
- 追加/編集画面（BottomSheet or 別画面）

### データモデル
```kotlin
data class Task(
    val id: Int,
    val title: String,
    val isDone: Boolean,
    val createdAt: Long
)
```

**振り返りポイント：** 天気アプリは「1画面+1APIレスポンス」だったが、TODOはCRUD全操作+複数画面が必要。

---

## Phase 1：Jetpack Compose 入門（1日）

**新規習得：** `@Composable` / State / Recomposition / `remember` / State Hoisting

### 体験する問題
- `remember`なしだと状態がリセットされ続ける
- `@Composable`の外で状態を持てない
- `setText()`がない → どうやって更新する？

**振り返りポイント：** XMLは「どう見えるか」、Composeは「状態に応じて何を描くか」

---

## Phase 2：Compose UI 本実装（1.5日）

**新規習得：** LazyColumn / TextField状態管理 / Material 3 / State Hoisting徹底

### 体験する問題
- `key`なしで削除すると表示がバグる
- 追加後にテキストが残る（`text = ""`のタイミング問題）

**振り返りポイント：** Composeの「単方向データフロー」が体で分かる。まだViewModelと繋がっていない。

---

## Phase 3：ViewModel + StateFlow（1日）

**新規習得：** StateFlow / `collectAsState()` / sealed interface / `data object`

### LiveData → StateFlow の理由
- ComposeはFlowネイティブ（`collectAsState()`）
- LiveDataはAndroid依存 → テストしにくい
- StateFlowはKotlin標準 → どこでも使える

**振り返りポイント：** `LiveData + observe` → `StateFlow + collectAsState` の置き換え完了。

---

## Phase 4：Coroutines 深掘り（1.5日）

天気アプリでは「使えた」レベル → ここで「理解した」レベルへ

**新規習得：** Flow基礎（cold/hot）/ Flowオペレーター（map/filter/combine）/ catchによるエラーハンドリング / キャンセルとライフサイクル

### 体験する問題
- `GlobalScope.launch`を使うと画面を閉じても動き続ける → メモリリーク

**振り返りポイント：** Flowは「時間軸があるList」。Room+Flowの組み合わせが次フェーズで爆発的に楽になる。

---

## Phase 5：Room 深掘り（1.5日）

天気アプリでは「キャッシュ用」→ ここで「メインDB」として使う

**新規習得：** Flow DAO（変化監視）/ CRUD全操作 / Repositoryパターン / Migration

### 天気アプリとの違い
```kotlin
// 天気アプリ：suspend fun（1回取得）
suspend fun getTasks(): List<Task>

// TODOアプリ：Flow（変化のたびに流れてくる）
fun getTasks(): Flow<List<Task>>
```

### 体験する問題
- タスクを追加してもリストが更新されない → FlowでないDAOを使っているから

**振り返りポイント：** Room+Flowで「DBの変化→UIの自動更新」が全自動になる。

---

## Phase 6：Navigation Compose（1日）

**新規習得：** NavHost / バックスタック / 引数渡し / Type-safe Navigation

### Type-safe Navigationの利点
```kotlin
// 旧：文字列でルート指定 → typoに気づかない
navController.navigate("detail/$id")

// 新：data classでルート定義 → コンパイル時にエラー検知
@Serializable
data class DetailRoute(val taskId: Int)
navController.navigate(DetailRoute(taskId = id))
```

---

## Phase 7：テスト入門（1日）

**新規習得：** ViewModelユニットテスト / Compose UIテスト / Roomテスト

**振り返りポイント：** State Hoisting + Repositoryパターンにしておくとテストが簡単。設計の良し悪しがテストのしやすさに直結することを体感する。

---

## Phase 8：深掘り・仕上げ（1〜2日）

**新規習得：** Composeパフォーマンス最適化 / Kotlin言語機能深掘り / Hilt（DI）入門

### Hilt導入の効果
```kotlin
// 導入前：手動で依存を組み立てる
val db = Room.databaseBuilder(...).build()
val dao = db.taskDao()
val repository = TaskRepository(dao)

// 導入後：自動で解決される
@HiltViewModel
class TaskViewModel @Inject constructor(
    private val repository: TaskRepository
) : ViewModel()
```

---

## 全体スケジュール

| Phase | 内容 | 日数 | 状態 |
|-------|------|------|------|
| 0 | 企画・設計 | 0.5日 | ✅ 完了 |
| 1 | Compose入門 | 1日 | ✅ 完了 |
| 2 | Compose UI実装 | 1.5日 | ✅ 完了 |
| 3 | ViewModel + StateFlow | 1日 | ✅ 完了 |
| 4 | Coroutines深掘り | 1.5日 | ✅ 完了（Phase 5で実地体験） |
| 5 | Room深掘り | 1.5日 | ✅ 完了 |
| 6 | Navigation Compose | 1日 | 🔄 進行中 |
| 7 | テスト入門 | 1日 | ⬜ |
| 8 | 深掘り・仕上げ | 1〜2日 | ⬜ |
| 合計 | | 8〜10日 | |

---

## 挫折しないためのルール

1. Phase 1〜2はComposeだけに集中（RoomやFlowは`mutableStateOf(listOf())`でごまかす）
2. 問題を体験してから解決する
3. Phase 4のFlowは急がない
4. テストは最後でいい


# StateLayout

一个轻量的 Android 状态布局组件，用于在同一个容器中切换 `success`、`loading`、`empty`、`error` 四种页面状态。

## 接入

在根项目仓库中添加 JitPack：

```kotlin
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven { url = uri("https://jitpack.io") }
    }
}
```

在业务模块中添加依赖：

```kotlin
dependencies {
    implementation("com.github.gegeName:stateLayout:0.0.3")
}
```

## XML 使用

`StateLayout` 只能有一个直接子 View，直接子 View 会作为成功状态内容展示。

```xml
<com.chat.statelayout.StateLayout
    android:id="@+id/stateLayout"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    app:stlDefaultState="loading"
    app:stlEmptyText="暂无数据"
    app:stlErrorText="加载失败"
    app:stlRetryText="重试">

    <androidx.recyclerview.widget.RecyclerView
        android:id="@+id/list"
        android:layout_width="match_parent"
        android:layout_height="match_parent" />

</com.chat.statelayout.StateLayout>
```

常用属性：

| 属性 | 说明 |
| --- | --- |
| `stlDefaultState` | 初始状态：`success`、`loading`、`empty`、`error` |
| `stlLoadingLayout` | 自定义 loading 布局 |
| `stlLoadingText` | 加载中文案 |
| `stlEmptyLayout` | 自定义 empty 布局 |
| `stlErrorLayout` | 自定义 error 布局 |
| `stlEmptyText` | 空状态文案 |
| `stlErrorText` | 错误状态文案 |
| `stlRetryText` | 重试按钮文案 |
| `stlStateBackground` | 状态层背景色或 drawable |
| `stlMarginTop` / `stlMarginBottom` / `stlMarginStart` / `stlMarginEnd` | 状态层边距，常用于让出顶部栏、底部栏或侧边栏 |

## 代码使用

```kotlin
stateLayout.showPageLoading()
stateLayout.showEmpty()
stateLayout.showError()
stateLayout.showSuccess()

stateLayout.setLoadingText(R.string.loading)
stateLayout.setEmptyText("暂无内容")
stateLayout.setErrorText("网络异常")
stateLayout.setRetryText("重新加载")
stateLayout.setOnRetryClickListener {
    loadData()
}
```

也可以动态包裹已有 View：

```kotlin
val stateLayout = contentView.wrapWithStateLayout(
    topMarginPx = toolbar.height,
    stateBackgroundRes = R.color.state_background_default,
    onRetry = { loadData() }
)
```

Activity / Fragment 根布局包裹：

```kotlin
val stateLayout = installStateLayout(
    stateBackgroundRes = R.color.state_background_default,
    onRetry = { loadData() }
)
```

## 多语言文案

默认文案集中在 `StateLayoutTexts` 中，业务方可以在 `Application` 初始化时替换成自己的多语言资源：

```kotlin
StateLayoutTexts.setDefault(
    StateLayoutTexts(
        loadingTextRes = R.string.common_loading,
        emptyTextRes = R.string.common_empty,
        errorTextRes = R.string.common_load_error,
        retryTextRes = R.string.common_retry
    )
)
```

然后在业务模块中按 Android 标准资源目录提供多语言：

```text
res/values/strings.xml
res/values-en/strings.xml
```

单个 `StateLayout` 也可以独立设置：

```kotlin
stateLayout.setTexts(
    StateLayoutTexts(
        loadingTextRes = R.string.page_loading,
        emptyTextRes = R.string.page_empty,
        errorTextRes = R.string.page_error,
        retryTextRes = R.string.page_retry
    )
)
```

## 使用规则

- `StateLayout` 只能包含一个直接子 View，这个子 View 会作为 `success` 状态内容。
- `loading`、`empty`、`error` 状态层由组件按需创建，业务侧不要手动添加这些状态 View 到 `StateLayout` 内部。
- `stlDefaultState` 只在 XML inflate 完成后生效一次，后续状态切换统一调用 `showPageLoading()`、`showEmpty()`、`showError()`、`showSuccess()` 或 `setState(...)`。
- 自定义状态布局可以替换整体布局资源，但如需组件自动设置文案或绑定重试事件，需要保留约定 id。
- `stlMarginTop`、`stlMarginBottom`、`stlMarginStart`、`stlMarginEnd` 只作用于状态层，不影响成功内容布局。
- `stlStateBackground` 只设置状态层背景；传 `0` 或不设置时，状态层保持透明。
- 通过 AAR 依赖接入时不需要手动复制混淆规则；只有源码接入或 consumer rules 未生效时才需要添加最小规则。
- 不建议 keep 整个 `com.chat.statelayout.**` 包，避免过度混淆配置影响 R8 收缩和优化。

## 自定义状态布局规则

自定义 empty / error 布局时，如果希望组件自动写入文案或绑定重试按钮，请保留以下 id：

| 布局 | 可识别 id | 用途 |
| --- | --- | --- |
| loading 布局 | `@id/tvPageStateLoading` | 显示加载中文案 |
| empty 布局 | `@id/tvPageStateEmpty` | 显示空状态文案 |
| error 布局 | `@id/tvPageStateError` | 显示错误状态文案 |
| error 布局 | `@id/btnPageStateRetry` | 显示重试文案并绑定点击事件 |

如果不需要自动处理文案或重试，可以不使用这些 id，由业务自行控制自定义布局内容。

## 混淆规则

通过 AAR 依赖接入时，库内的 `consumer-rules.pro` 会自动应用，业务方一般不需要额外添加混淆规则。

如果是复制源码、源码模块接入，或业务工程没有消费 AAR 的 consumer rules，只需要添加以下最小规则。不要使用 `com.chat.statelayout.** { *; }` 这类过宽规则，避免影响 R8 正常优化。

```proguard
# XML inflate 需要稳定的 View 类名和构造器。
-keep,allowoptimization public class com.chat.statelayout.StateLayout {
    public <init>(android.content.Context);
    public <init>(android.content.Context, android.util.AttributeSet);
    public <init>(android.content.Context, android.util.AttributeSet, int);
}

# 自定义属性读取只需要本库 StateLayout 对应的 styleable 字段。
-keepclassmembers,allowoptimization,allowobfuscation class com.chat.statelayout.R$styleable {
    public static int[] StateLayout;
    public static int StateLayout_*;
}
```


## 许可证

本项目基于 [Apache License 2.0](https://www.apache.org/licenses/LICENSE-2.0) 开源。Apache 2.0 自带"按现状提供、不作担保、不承担责任"的条款，并额外包含专利授权与责任限制条款。

## 免责声明 / Disclaimer

本项目（以下简称"本软件"）是一个通用的媒体选择工具，仅供学习、研究和合法用途使用。

1. 本软件按"现状"提供，作者不对其适用性、可靠性、安全性作任何明示或暗示的担保。
2. 使用者应自行遵守所在国家/地区的法律法规。对于使用者利用本软件从事的任何违法、侵权或其他不当行为，作者不承担由此产生的任何责任。
3. 本软件不针对任何违法用途设计，作者不认可、不支持将其用于任何违反法律法规的用途。
4. 在适用法律允许的最大范围内，作者不对因使用或无法使用本软件而导致的任何直接或间接损失承担责任。
5. 使用本软件即表示使用者已知悉并接受以上条款。

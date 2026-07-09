# statelayout consumer ProGuard rules.
# 业务方接入此 AAR 时自动应用；规则只覆盖 XML inflate 和自定义属性读取所需边界。

# 自定义 View 可能在 XML 中以 <com.chat.statelayout.StateLayout> 引用。
# LayoutInflater 依赖原始类名和 View 构造器，其余 API 交给 R8 正常收缩/混淆。
-keep,allowoptimization public class com.chat.statelayout.StateLayout {
    public <init>(android.content.Context);
    public <init>(android.content.Context, android.util.AttributeSet);
    public <init>(android.content.Context, android.util.AttributeSet, int);
}

# 仅保留本库 StateLayout 的 styleable 字段，避免扩大到业务方所有 R.styleable。
-keepclassmembers,allowoptimization,allowobfuscation class com.chat.statelayout.R$styleable {
    public static int[] StateLayout;
    public static int StateLayout_*;
}

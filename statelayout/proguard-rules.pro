# statelayout 自身 release minify 时的混淆规则。
# AAR 默认不开 minify；这里与 consumer-rules 保持同样的最小保护范围。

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

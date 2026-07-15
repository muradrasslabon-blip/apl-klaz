package com.caverock.androidsvg;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class f1 {
    private static final /* synthetic */ f1[] $VALUES;
    public static final f1 Blink;
    public static final f1 LineThrough;
    public static final f1 None;
    public static final f1 Overline;
    public static final f1 Underline;

    static {
        f1 f1Var = new f1("None", 0);
        None = f1Var;
        f1 f1Var2 = new f1("Underline", 1);
        Underline = f1Var2;
        f1 f1Var3 = new f1("Overline", 2);
        Overline = f1Var3;
        f1 f1Var4 = new f1("LineThrough", 3);
        LineThrough = f1Var4;
        f1 f1Var5 = new f1("Blink", 4);
        Blink = f1Var5;
        $VALUES = new f1[]{f1Var, f1Var2, f1Var3, f1Var4, f1Var5};
    }

    public static f1 valueOf(String str) {
        return (f1) Enum.valueOf(f1.class, str);
    }

    public static f1[] values() {
        return (f1[]) $VALUES.clone();
    }
}

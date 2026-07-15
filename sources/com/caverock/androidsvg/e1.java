package com.caverock.androidsvg;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e1 {
    private static final /* synthetic */ e1[] $VALUES;
    public static final e1 End;
    public static final e1 Middle;
    public static final e1 Start;

    static {
        e1 e1Var = new e1("Start", 0);
        Start = e1Var;
        e1 e1Var2 = new e1("Middle", 1);
        Middle = e1Var2;
        e1 e1Var3 = new e1("End", 2);
        End = e1Var3;
        $VALUES = new e1[]{e1Var, e1Var2, e1Var3};
    }

    public static e1 valueOf(String str) {
        return (e1) Enum.valueOf(e1.class, str);
    }

    public static e1[] values() {
        return (e1[]) $VALUES.clone();
    }
}

package com.caverock.androidsvg;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class g1 {
    private static final /* synthetic */ g1[] $VALUES;
    public static final g1 LTR;
    public static final g1 RTL;

    static {
        g1 g1Var = new g1("LTR", 0);
        LTR = g1Var;
        g1 g1Var2 = new g1("RTL", 1);
        RTL = g1Var2;
        $VALUES = new g1[]{g1Var, g1Var2};
    }

    public static g1 valueOf(String str) {
        return (g1) Enum.valueOf(g1.class, str);
    }

    public static g1[] values() {
        return (g1[]) $VALUES.clone();
    }
}

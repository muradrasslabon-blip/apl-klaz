package com.caverock.androidsvg;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class g0 {
    private static final /* synthetic */ g0[] $VALUES;
    public static final g0 pad;
    public static final g0 reflect;
    public static final g0 repeat;

    static {
        g0 g0Var = new g0("pad", 0);
        pad = g0Var;
        g0 g0Var2 = new g0("reflect", 1);
        reflect = g0Var2;
        g0 g0Var3 = new g0("repeat", 2);
        repeat = g0Var3;
        $VALUES = new g0[]{g0Var, g0Var2, g0Var3};
    }

    public static g0 valueOf(String str) {
        return (g0) Enum.valueOf(g0.class, str);
    }

    public static g0[] values() {
        return (g0[]) $VALUES.clone();
    }
}

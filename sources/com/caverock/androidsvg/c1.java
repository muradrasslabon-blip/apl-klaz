package com.caverock.androidsvg;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c1 {
    private static final /* synthetic */ c1[] $VALUES;
    public static final c1 Bevel;
    public static final c1 Miter;
    public static final c1 Round;

    static {
        c1 c1Var = new c1("Miter", 0);
        Miter = c1Var;
        c1 c1Var2 = new c1("Round", 1);
        Round = c1Var2;
        c1 c1Var3 = new c1("Bevel", 2);
        Bevel = c1Var3;
        $VALUES = new c1[]{c1Var, c1Var2, c1Var3};
    }

    public static c1 valueOf(String str) {
        return (c1) Enum.valueOf(c1.class, str);
    }

    public static c1[] values() {
        return (c1[]) $VALUES.clone();
    }
}

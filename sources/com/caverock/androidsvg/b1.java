package com.caverock.androidsvg;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b1 {
    private static final /* synthetic */ b1[] $VALUES;
    public static final b1 Butt;
    public static final b1 Round;
    public static final b1 Square;

    static {
        b1 b1Var = new b1("Butt", 0);
        Butt = b1Var;
        b1 b1Var2 = new b1("Round", 1);
        Round = b1Var2;
        b1 b1Var3 = new b1("Square", 2);
        Square = b1Var3;
        $VALUES = new b1[]{b1Var, b1Var2, b1Var3};
    }

    public static b1 valueOf(String str) {
        return (b1) Enum.valueOf(b1.class, str);
    }

    public static b1[] values() {
        return (b1[]) $VALUES.clone();
    }
}

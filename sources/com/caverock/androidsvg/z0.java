package com.caverock.androidsvg;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class z0 {
    private static final /* synthetic */ z0[] $VALUES;
    public static final z0 EvenOdd;
    public static final z0 NonZero;

    static {
        z0 z0Var = new z0("NonZero", 0);
        NonZero = z0Var;
        z0 z0Var2 = new z0("EvenOdd", 1);
        EvenOdd = z0Var2;
        $VALUES = new z0[]{z0Var, z0Var2};
    }

    public static z0 valueOf(String str) {
        return (z0) Enum.valueOf(z0.class, str);
    }

    public static z0[] values() {
        return (z0[]) $VALUES.clone();
    }
}

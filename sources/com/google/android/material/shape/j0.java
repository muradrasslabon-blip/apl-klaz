package com.google.android.material.shape;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j0 {
    private static final /* synthetic */ j0[] $VALUES;
    public static final j0 PERCENT;
    public static final j0 PIXELS;

    static {
        j0 j0Var = new j0("PERCENT", 0);
        PERCENT = j0Var;
        j0 j0Var2 = new j0("PIXELS", 1);
        PIXELS = j0Var2;
        $VALUES = new j0[]{j0Var, j0Var2};
    }

    public static j0 valueOf(String str) {
        return (j0) Enum.valueOf(j0.class, str);
    }

    public static j0[] values() {
        return (j0[]) $VALUES.clone();
    }
}

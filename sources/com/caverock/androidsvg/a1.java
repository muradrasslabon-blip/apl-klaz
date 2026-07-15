package com.caverock.androidsvg;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a1 {
    private static final /* synthetic */ a1[] $VALUES;
    public static final a1 Italic;
    public static final a1 Normal;
    public static final a1 Oblique;

    static {
        a1 a1Var = new a1("Normal", 0);
        Normal = a1Var;
        a1 a1Var2 = new a1("Italic", 1);
        Italic = a1Var2;
        a1 a1Var3 = new a1("Oblique", 2);
        Oblique = a1Var3;
        $VALUES = new a1[]{a1Var, a1Var2, a1Var3};
    }

    public static a1 valueOf(String str) {
        return (a1) Enum.valueOf(a1.class, str);
    }

    public static a1[] values() {
        return (a1[]) $VALUES.clone();
    }
}

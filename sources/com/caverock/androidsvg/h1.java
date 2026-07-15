package com.caverock.androidsvg;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class h1 {
    private static final /* synthetic */ h1[] $VALUES;
    public static final h1 NonScalingStroke;
    public static final h1 None;

    static {
        h1 h1Var = new h1("None", 0);
        None = h1Var;
        h1 h1Var2 = new h1("NonScalingStroke", 1);
        NonScalingStroke = h1Var2;
        $VALUES = new h1[]{h1Var, h1Var2};
    }

    public static h1 valueOf(String str) {
        return (h1) Enum.valueOf(h1.class, str);
    }

    public static h1[] values() {
        return (h1[]) $VALUES.clone();
    }
}

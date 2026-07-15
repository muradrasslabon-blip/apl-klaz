package com.caverock.androidsvg;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d1 {
    private static final /* synthetic */ d1[] $VALUES;
    public static final d1 auto;
    public static final d1 optimizeQuality;
    public static final d1 optimizeSpeed;

    static {
        d1 d1Var = new d1("auto", 0);
        auto = d1Var;
        d1 d1Var2 = new d1("optimizeQuality", 1);
        optimizeQuality = d1Var2;
        d1 d1Var3 = new d1("optimizeSpeed", 2);
        optimizeSpeed = d1Var3;
        $VALUES = new d1[]{d1Var, d1Var2, d1Var3};
    }

    public static d1 valueOf(String str) {
        return (d1) Enum.valueOf(d1.class, str);
    }

    public static d1[] values() {
        return (d1[]) $VALUES.clone();
    }
}

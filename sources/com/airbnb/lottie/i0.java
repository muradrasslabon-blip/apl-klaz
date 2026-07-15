package com.airbnb.lottie;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class i0 {
    private static final /* synthetic */ i0[] $VALUES;
    public static final i0 AUTOMATIC;
    public static final i0 HARDWARE;
    public static final i0 SOFTWARE;

    static {
        i0 i0Var = new i0("AUTOMATIC", 0);
        AUTOMATIC = i0Var;
        i0 i0Var2 = new i0("HARDWARE", 1);
        HARDWARE = i0Var2;
        i0 i0Var3 = new i0("SOFTWARE", 2);
        SOFTWARE = i0Var3;
        $VALUES = new i0[]{i0Var, i0Var2, i0Var3};
    }

    public static i0 valueOf(String str) {
        return (i0) Enum.valueOf(i0.class, str);
    }

    public static i0[] values() {
        return (i0[]) $VALUES.clone();
    }
}

package com.google.common.util.concurrent;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class i0 {
    private static final /* synthetic */ i0[] $VALUES;
    public static final i0 CANCELLED;
    public static final i0 NOT_RUN;
    public static final i0 STARTED;

    static {
        i0 i0Var = new i0("NOT_RUN", 0);
        NOT_RUN = i0Var;
        i0 i0Var2 = new i0("CANCELLED", 1);
        CANCELLED = i0Var2;
        i0 i0Var3 = new i0("STARTED", 2);
        STARTED = i0Var3;
        $VALUES = new i0[]{i0Var, i0Var2, i0Var3};
    }

    public static i0 valueOf(String str) {
        return (i0) Enum.valueOf(i0.class, str);
    }

    public static i0[] values() {
        return (i0[]) $VALUES.clone();
    }
}

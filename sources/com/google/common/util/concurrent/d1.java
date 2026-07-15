package com.google.common.util.concurrent;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d1 {
    private static final /* synthetic */ d1[] $VALUES;
    public static final d1 IDLE;
    public static final d1 QUEUED;
    public static final d1 QUEUING;
    public static final d1 RUNNING;

    static {
        d1 d1Var = new d1("IDLE", 0);
        IDLE = d1Var;
        d1 d1Var2 = new d1("QUEUING", 1);
        QUEUING = d1Var2;
        d1 d1Var3 = new d1("QUEUED", 2);
        QUEUED = d1Var3;
        d1 d1Var4 = new d1("RUNNING", 3);
        RUNNING = d1Var4;
        $VALUES = new d1[]{d1Var, d1Var2, d1Var3, d1Var4};
    }

    public static d1 valueOf(String str) {
        return (d1) Enum.valueOf(d1.class, str);
    }

    public static d1[] values() {
        return (d1[]) $VALUES.clone();
    }
}

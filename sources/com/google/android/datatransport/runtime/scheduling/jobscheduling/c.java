package com.google.android.datatransport.runtime.scheduling.jobscheduling;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c {
    private static final /* synthetic */ c[] $VALUES;
    public static final c DEVICE_CHARGING;
    public static final c DEVICE_IDLE;
    public static final c NETWORK_UNMETERED;

    static {
        c cVar = new c("NETWORK_UNMETERED", 0);
        NETWORK_UNMETERED = cVar;
        c cVar2 = new c("DEVICE_IDLE", 1);
        DEVICE_IDLE = cVar2;
        c cVar3 = new c("DEVICE_CHARGING", 2);
        DEVICE_CHARGING = cVar3;
        $VALUES = new c[]{cVar, cVar2, cVar3};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }
}

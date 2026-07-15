package com.microsoft.clarity.observers;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    private static final /* synthetic */ c[] $VALUES;
    public static final c ON_ANY;
    public static final c ON_CREATE;
    public static final c ON_PAUSE;
    public static final c ON_RESUME;
    public static final c ON_START;
    public static final c ON_STOP;

    static {
        c cVar = new c("ON_CREATE", 0);
        ON_CREATE = cVar;
        c cVar2 = new c("ON_START", 1);
        ON_START = cVar2;
        c cVar3 = new c("ON_RESUME", 2);
        ON_RESUME = cVar3;
        c cVar4 = new c("ON_PAUSE", 3);
        ON_PAUSE = cVar4;
        c cVar5 = new c("ON_STOP", 4);
        ON_STOP = cVar5;
        c cVar6 = new c("ON_ANY", 5);
        ON_ANY = cVar6;
        $VALUES = new c[]{cVar, cVar2, cVar3, cVar4, cVar5, cVar6};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }
}

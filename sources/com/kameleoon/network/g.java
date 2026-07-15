package com.kameleoon.network;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    private static final /* synthetic */ g[] $VALUES;
    public static final g SENT;
    public static final g TRANSMITTING;
    public static final g UNSENT;

    static {
        g gVar = new g("UNSENT", 0);
        UNSENT = gVar;
        g gVar2 = new g("TRANSMITTING", 1);
        TRANSMITTING = gVar2;
        g gVar3 = new g("SENT", 2);
        SENT = gVar3;
        $VALUES = new g[]{gVar, gVar2, gVar3};
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) $VALUES.clone();
    }
}

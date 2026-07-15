package com.kameleoon.data;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h {
    private static final /* synthetic */ h[] $VALUES;
    public static final h DESKTOP;
    public static final h PHONE;
    public static final h TABLET;

    static {
        h hVar = new h("PHONE", 0);
        PHONE = hVar;
        h hVar2 = new h("TABLET", 1);
        TABLET = hVar2;
        h hVar3 = new h("DESKTOP", 2);
        DESKTOP = hVar3;
        $VALUES = new h[]{hVar, hVar2, hVar3};
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) $VALUES.clone();
    }
}

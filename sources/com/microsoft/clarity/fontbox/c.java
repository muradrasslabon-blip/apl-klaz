package com.microsoft.clarity.fontbox;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    private static final /* synthetic */ c[] $VALUES;
    public static final c OTF;
    public static final c TTC;
    public static final c TTF;
    public static final c UNSUPPORTED;

    static {
        c cVar = new c("TTF", 0);
        TTF = cVar;
        c cVar2 = new c("OTF", 1);
        OTF = cVar2;
        c cVar3 = new c("TTC", 2);
        TTC = cVar3;
        c cVar4 = new c("UNSUPPORTED", 3);
        UNSUPPORTED = cVar4;
        $VALUES = new c[]{cVar, cVar2, cVar3, cVar4};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }
}

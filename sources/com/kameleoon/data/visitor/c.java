package com.kameleoon.data.visitor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    private static final /* synthetic */ c[] $VALUES;
    public static final c GIVEN;
    public static final c NOT_GIVEN;
    public static final c UNKNOWN;

    static {
        c cVar = new c("UNKNOWN", 0);
        UNKNOWN = cVar;
        c cVar2 = new c("GIVEN", 1);
        GIVEN = cVar2;
        c cVar3 = new c("NOT_GIVEN", 2);
        NOT_GIVEN = cVar3;
        $VALUES = new c[]{cVar, cVar2, cVar3};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }
}

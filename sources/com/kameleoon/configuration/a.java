package com.kameleoon.configuration;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    private static final /* synthetic */ a[] $VALUES;
    public static final a COMPLETELY_BLOCKED;
    public static final a PARTIALLY_BLOCKED;

    static {
        a aVar = new a("PARTIALLY_BLOCKED", 0);
        PARTIALLY_BLOCKED = aVar;
        a aVar2 = new a("COMPLETELY_BLOCKED", 1);
        COMPLETELY_BLOCKED = aVar2;
        $VALUES = new a[]{aVar, aVar2};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }
}

package com.google.gson;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class y {
    private static final /* synthetic */ y[] $VALUES;
    public static final y LEGACY_STRICT;
    public static final y LENIENT;
    public static final y STRICT;

    static {
        y yVar = new y("LENIENT", 0);
        LENIENT = yVar;
        y yVar2 = new y("LEGACY_STRICT", 1);
        LEGACY_STRICT = yVar2;
        y yVar3 = new y("STRICT", 2);
        STRICT = yVar3;
        $VALUES = new y[]{yVar, yVar2, yVar3};
    }

    public static y valueOf(String str) {
        return (y) Enum.valueOf(y.class, str);
    }

    public static y[] values() {
        return (y[]) $VALUES.clone();
    }
}

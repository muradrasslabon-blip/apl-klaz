package com.kameleoon.utils;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {
    private static final /* synthetic */ e[] $VALUES;
    public static final e BOOLEAN;
    public static final e CSS;
    public static final e JS;
    public static final e JSON;
    public static final e NUMBER;
    public static final e STRING;
    public static final e UNKNOWN;

    static {
        e eVar = new e("BOOLEAN", 0);
        BOOLEAN = eVar;
        e eVar2 = new e("STRING", 1);
        STRING = eVar2;
        e eVar3 = new e("NUMBER", 2);
        NUMBER = eVar3;
        e eVar4 = new e("JSON", 3);
        JSON = eVar4;
        e eVar5 = new e("JS", 4);
        JS = eVar5;
        e eVar6 = new e("CSS", 5);
        CSS = eVar6;
        e eVar7 = new e("UNKNOWN", 6);
        UNKNOWN = eVar7;
        $VALUES = new e[]{eVar, eVar2, eVar3, eVar4, eVar5, eVar6, eVar7};
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) $VALUES.clone();
    }
}

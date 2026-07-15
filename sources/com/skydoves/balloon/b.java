package com.skydoves.balloon;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;
    public static final b BOTTOM;
    public static final a Companion;
    public static final b END;
    public static final b START;
    public static final b TOP;

    static {
        b bVar = new b("BOTTOM", 0);
        BOTTOM = bVar;
        b bVar2 = new b("TOP", 1);
        TOP = bVar2;
        b bVar3 = new b("START", 2);
        START = bVar3;
        b bVar4 = new b("END", 3);
        END = bVar4;
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4};
        $VALUES = bVarArr;
        $ENTRIES = new kotlin.enums.b(bVarArr);
        Companion = new a();
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }
}

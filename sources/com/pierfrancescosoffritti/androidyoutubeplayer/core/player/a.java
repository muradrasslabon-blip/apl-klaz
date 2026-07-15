package com.pierfrancescosoffritti.androidyoutubeplayer.core.player;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;
    public static final a DEFAULT;
    public static final a HD1080;
    public static final a HD720;
    public static final a HIGH_RES;
    public static final a LARGE;
    public static final a MEDIUM;
    public static final a SMALL;
    public static final a UNKNOWN;

    static {
        a aVar = new a("UNKNOWN", 0);
        UNKNOWN = aVar;
        a aVar2 = new a("SMALL", 1);
        SMALL = aVar2;
        a aVar3 = new a("MEDIUM", 2);
        MEDIUM = aVar3;
        a aVar4 = new a("LARGE", 3);
        LARGE = aVar4;
        a aVar5 = new a("HD720", 4);
        HD720 = aVar5;
        a aVar6 = new a("HD1080", 5);
        HD1080 = aVar6;
        a aVar7 = new a("HIGH_RES", 6);
        HIGH_RES = aVar7;
        a aVar8 = new a("DEFAULT", 7);
        DEFAULT = aVar8;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8};
        $VALUES = aVarArr;
        $ENTRIES = new kotlin.enums.b(aVarArr);
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }
}

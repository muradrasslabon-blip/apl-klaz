package com.pierfrancescosoffritti.androidyoutubeplayer.core.player;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;
    public static final b RATE_0_25;
    public static final b RATE_0_5;
    public static final b RATE_0_75;
    public static final b RATE_1;
    public static final b RATE_1_25;
    public static final b RATE_1_5;
    public static final b RATE_1_75;
    public static final b RATE_2;
    public static final b UNKNOWN;

    static {
        b bVar = new b("UNKNOWN", 0);
        UNKNOWN = bVar;
        b bVar2 = new b("RATE_0_25", 1);
        RATE_0_25 = bVar2;
        b bVar3 = new b("RATE_0_5", 2);
        RATE_0_5 = bVar3;
        b bVar4 = new b("RATE_0_75", 3);
        RATE_0_75 = bVar4;
        b bVar5 = new b("RATE_1", 4);
        RATE_1 = bVar5;
        b bVar6 = new b("RATE_1_25", 5);
        RATE_1_25 = bVar6;
        b bVar7 = new b("RATE_1_5", 6);
        RATE_1_5 = bVar7;
        b bVar8 = new b("RATE_1_75", 7);
        RATE_1_75 = bVar8;
        b bVar9 = new b("RATE_2", 8);
        RATE_2 = bVar9;
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, bVar9};
        $VALUES = bVarArr;
        $ENTRIES = new kotlin.enums.b(bVarArr);
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }
}

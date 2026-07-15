package de.kleinanzeigen.liberty.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;
    public static final a BING;
    public static final a DFP;
    public static final a ECG_NATIVE;
    public static final a PLATINUM;
    public static final a PRO_SELLER;
    public static final a UNIFIED_AUCTION;

    static {
        a aVar = new a("DFP", 0);
        DFP = aVar;
        a aVar2 = new a("ECG_NATIVE", 1);
        ECG_NATIVE = aVar2;
        a aVar3 = new a("PRO_SELLER", 2);
        PRO_SELLER = aVar3;
        a aVar4 = new a("UNIFIED_AUCTION", 3);
        UNIFIED_AUCTION = aVar4;
        a aVar5 = new a("BING", 4);
        BING = aVar5;
        a aVar6 = new a("PLATINUM", 5);
        PLATINUM = aVar6;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5, aVar6};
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

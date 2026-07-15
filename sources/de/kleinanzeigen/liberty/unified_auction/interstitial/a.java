package de.kleinanzeigen.liberty.unified_auction.interstitial;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;
    public static final a INTERSTITIAL_CLOSED;
    public static final a INTERSTITIAL_IMPRESSION_RECORDED;
    public static final a INTERSTITIAL_OPENED;
    public static final a NOT_LOADED;

    static {
        a aVar = new a("NOT_LOADED", 0);
        NOT_LOADED = aVar;
        a aVar2 = new a("INTERSTITIAL_IMPRESSION_RECORDED", 1);
        INTERSTITIAL_IMPRESSION_RECORDED = aVar2;
        a aVar3 = new a("INTERSTITIAL_OPENED", 2);
        INTERSTITIAL_OPENED = aVar3;
        a aVar4 = new a("INTERSTITIAL_CLOSED", 3);
        INTERSTITIAL_CLOSED = aVar4;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4};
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

package de.kleinanzeigen.liberty.plugin.base;

import com.amazon.device.ads.DtbDeviceDataRetriever;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;
    public static final b BING;
    public static final a Companion;
    public static final b DFP;
    public static final b ECG_NATIVE;
    public static final b PLATINUM;
    public static final b PRO_SELLER;
    public static final b PRO_SELLER_RENDERING;
    public static final b UNIFIED_AUCTION;
    public static final b UNKNOWN;
    private static String specificDfpType;
    private final String configId;

    static {
        b bVar = new b("BING", 0, "bing");
        BING = bVar;
        b bVar2 = new b("DFP", 1, "display");
        DFP = bVar2;
        b bVar3 = new b("ECG_NATIVE", 2, "ignite");
        ECG_NATIVE = bVar3;
        b bVar4 = new b("PLATINUM", 3, "platinum_mobile");
        PLATINUM = bVar4;
        b bVar5 = new b("PRO_SELLER", 4, "pro_seller");
        PRO_SELLER = bVar5;
        b bVar6 = new b("PRO_SELLER_RENDERING", 5, "pro_seller_rendering");
        PRO_SELLER_RENDERING = bVar6;
        b bVar7 = new b("UNIFIED_AUCTION", 6, "display_app_unified_auction");
        UNIFIED_AUCTION = bVar7;
        b bVar8 = new b("UNKNOWN", 7, DtbDeviceDataRetriever.ORIENTATION_UNKNOWN);
        UNKNOWN = bVar8;
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8};
        $VALUES = bVarArr;
        $ENTRIES = new kotlin.enums.b(bVarArr);
        Companion = new a();
    }

    public b(String str, int i, String str2) {
        this.configId = str2;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }

    public final String c() {
        return this.configId;
    }
}

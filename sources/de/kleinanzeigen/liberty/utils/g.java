package de.kleinanzeigen.liberty.utils;

import com.amazon.device.ads.DtbDeviceDataRetriever;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ g[] $VALUES;
    public static final g LANDSCAPE;
    public static final g PORTRAIT;
    private final String value;

    static {
        g gVar = new g("PORTRAIT", 0, DtbDeviceDataRetriever.ORIENTATION_PORTRAIT);
        PORTRAIT = gVar;
        g gVar2 = new g("LANDSCAPE", 1, DtbDeviceDataRetriever.ORIENTATION_LANDSCAPE);
        LANDSCAPE = gVar2;
        g[] gVarArr = {gVar, gVar2};
        $VALUES = gVarArr;
        $ENTRIES = new kotlin.enums.b(gVarArr);
    }

    public g(String str, int i, String str2) {
        this.value = str2;
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) $VALUES.clone();
    }

    public final String a() {
        return this.value;
    }
}

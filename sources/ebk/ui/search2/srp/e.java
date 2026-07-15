package ebk.ui.search2.srp;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class e {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[de.kleinanzeigen.liberty.plugin.base.b.values().length];
        try {
            iArr[de.kleinanzeigen.liberty.plugin.base.b.BING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[de.kleinanzeigen.liberty.plugin.base.b.ECG_NATIVE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[de.kleinanzeigen.liberty.plugin.base.b.UNIFIED_AUCTION.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[de.kleinanzeigen.liberty.plugin.base.b.PRO_SELLER_RENDERING.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[de.kleinanzeigen.liberty.plugin.base.b.DFP.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        a = iArr;
        int[] iArr2 = new int[ebk.core.tracking.meridian.constants.f.values().length];
        try {
            iArr2[ebk.core.tracking.meridian.constants.f.ResultsSearch.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[ebk.core.tracking.meridian.constants.f.ResultsBrowse.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        b = iArr2;
    }
}

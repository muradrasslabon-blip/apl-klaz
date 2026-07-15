package ebk.ui.home.vm;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class w {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[de.kleinanzeigen.liberty.plugin.base.b.values().length];
        try {
            iArr[de.kleinanzeigen.liberty.plugin.base.b.DFP.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[de.kleinanzeigen.liberty.plugin.base.b.UNIFIED_AUCTION.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[de.kleinanzeigen.liberty.plugin.base.b.ECG_NATIVE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[de.kleinanzeigen.liberty.plugin.base.b.PLATINUM.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr;
    }
}

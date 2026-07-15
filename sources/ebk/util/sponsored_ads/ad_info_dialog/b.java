package ebk.util.sponsored_ads.ad_info_dialog;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class b {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[ebk.util.sponsored_ads.ad_info_dialog.state.c.values().length];
        try {
            iArr[ebk.util.sponsored_ads.ad_info_dialog.state.c.Info.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ebk.util.sponsored_ads.ad_info_dialog.state.c.Feedback.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
    }
}

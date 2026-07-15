package ebk.ui.post_ad.usecases;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class k {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[ebk.ui.post_ad.drafts.k.values().length];
        try {
            iArr[ebk.ui.post_ad.drafts.k.DRAFT_UNAVAILABLE_POST_AD.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ebk.ui.post_ad.drafts.k.DRAFT_LIMIT_REACHED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
    }
}

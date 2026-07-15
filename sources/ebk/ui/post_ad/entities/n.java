package ebk.ui.post_ad.entities;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class n {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[ebk.data.entities.models.ad.pro_quota.q.values().length];
        try {
            iArr[ebk.data.entities.models.ad.pro_quota.q.UPGRADE_PACKAGE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ebk.data.entities.models.ad.pro_quota.q.EDIT_ADS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ebk.data.entities.models.ad.pro_quota.q.RE_PARTNER.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
    }
}

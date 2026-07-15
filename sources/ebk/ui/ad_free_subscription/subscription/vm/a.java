package ebk.ui.ad_free_subscription.subscription.vm;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class a {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[ebk.ui.ad_free_subscription.subscription.d.values().length];
        try {
            iArr[ebk.ui.ad_free_subscription.subscription.d.CHECKOUT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ebk.ui.ad_free_subscription.subscription.d.MANAGE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
    }
}

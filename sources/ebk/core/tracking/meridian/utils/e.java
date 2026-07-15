package ebk.core.tracking.meridian.utils;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class e {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[ebk.core.tracking.meridian.tracking_models.a.values().length];
        try {
            iArr[ebk.core.tracking.meridian.tracking_models.a.WithFinancingSuccessFields.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ebk.core.tracking.meridian.tracking_models.a.WithOnlyProvider.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
    }
}

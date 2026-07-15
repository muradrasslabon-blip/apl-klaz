package ebk.ui.user_profile.ads.composables;

import ebk.data.entities.models.ad.k7;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class y0 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[k7.values().length];
        try {
            iArr[k7.PRIVATE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[k7.COMMERCIAL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
    }
}

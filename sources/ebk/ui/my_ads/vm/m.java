package ebk.ui.my_ads.vm;

import ebk.data.entities.models.ad.n3;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class m {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[n3.values().length];
        try {
            iArr[n3.CAN_BE_EXTENDED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[n3.CAN_BE_EXTENDED_WITH_AUTO_EXT_FEE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[n3.CAN_BE_EXTENDED_WITH_REALESTATE_EXT_FEE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[n3.CAN_BE_EXTENDED_WITH_FEE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr;
    }
}

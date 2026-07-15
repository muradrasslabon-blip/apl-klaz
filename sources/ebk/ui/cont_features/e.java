package ebk.ui.cont_features;

import ebk.data.entities.models.user_profile.GaUserAccountType;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class e {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[GaUserAccountType.values().length];
        try {
            iArr[GaUserAccountType.COMMERCIAL_PRO_PREMIUM.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[GaUserAccountType.COMMERCIAL_REAL_ESTATE_PREMIUM.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[GaUserAccountType.COMMERCIAL_PRO_POWER.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[GaUserAccountType.COMMERCIAL_REAL_ESTATE_PRO.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr;
    }
}

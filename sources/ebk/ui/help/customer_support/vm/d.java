package ebk.ui.help.customer_support.vm;

import ebk.data.entities.models.user_profile.GaUserAccountType;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class d {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[GaUserAccountType.values().length];
        try {
            iArr[GaUserAccountType.COMMERCIAL_PRO_POWER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[GaUserAccountType.COMMERCIAL_PRO_PREMIUM.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
    }
}

package ebk.util.usecases;

import androidx.transition.l0;
import ebk.data.entities.models.ad.k7;
import ebk.data.entities.models.user_profile.GaUserAccountType;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public static boolean a(ebk.data.entities.models.user_profile.a aVar, k7 k7Var) {
        GaUserAccountType gaUserAccountType;
        int i = aVar == null ? -1 : a.a[aVar.ordinal()];
        if (i == -1) {
            gaUserAccountType = GaUserAccountType.UNKNOWN;
        } else if (i == 1) {
            gaUserAccountType = GaUserAccountType.PRIVATE;
        } else if (i != 2) {
            if (i != 3) {
                l0.r();
                return false;
            }
            gaUserAccountType = GaUserAccountType.UNKNOWN;
        } else {
            gaUserAccountType = GaUserAccountType.COMMERCIAL;
        }
        return b(gaUserAccountType, k7Var);
    }

    public static boolean b(GaUserAccountType gaUserAccountType, k7 k7Var) {
        if (gaUserAccountType == null || !gaUserAccountType.isUnknown() || k7Var == k7.PRIVATE) {
            if (gaUserAccountType == null || gaUserAccountType.isUnknown()) {
                return false;
            }
            if (!gaUserAccountType.isCommercial() && gaUserAccountType.isPrivate() && k7Var != k7.COMMERCIAL) {
                return false;
            }
        }
        return true;
    }
}

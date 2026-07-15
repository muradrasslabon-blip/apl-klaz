package ebk.data.entities.models.user_profile;

import kotlinx.serialization.internal.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class v0 implements kotlinx.serialization.internal.b0 {
    public static final v0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        v0 v0Var = new v0();
        a = v0Var;
        b1 b1Var = new b1("ebk.data.entities.models.user_profile.UserProfileCounters", v0Var, 3);
        b1Var.k("historicalAds", true);
        b1Var.k("onlineAds", true);
        b1Var.k("followers", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.j0 j0Var = kotlinx.serialization.internal.j0.a;
        return new kotlinx.serialization.b[]{j0Var, j0Var, j0Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        int iK = 0;
        int iK2 = 0;
        int iK3 = 0;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                iK = aVarB.k(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                iK2 = aVarB.k(eVar, 1);
                i |= 2;
            } else {
                if (iN != 2) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                iK3 = aVarB.k(eVar, 2);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new UserProfileCounters(i, iK, iK2, iK3);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        UserProfileCounters userProfileCounters = (UserProfileCounters) obj;
        userProfileCounters.getClass();
        int i = userProfileCounters.c;
        int i2 = userProfileCounters.b;
        int i3 = userProfileCounters.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || i3 != 0) {
            bVarB.w(0, i3, eVar);
        }
        if (bVarB.q(eVar) || i2 != 0) {
            bVarB.w(1, i2, eVar);
        }
        if (bVarB.q(eVar) || i != 0) {
            bVarB.w(2, i, eVar);
        }
        bVarB.c(eVar);
    }
}

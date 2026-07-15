package ebk.data.entities.models.user_profile;

import kotlinx.serialization.internal.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class x0 implements kotlinx.serialization.internal.b0 {
    public static final x0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        x0 x0Var = new x0();
        a = x0Var;
        b1 b1Var = new b1("ebk.data.entities.models.user_profile.UserProfileRatings", x0Var, 1);
        b1Var.k("averageRating", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{kotlinx.serialization.internal.u.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        double dC = 0.0d;
        boolean z = true;
        int i = 0;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else {
                if (iN != 0) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                dC = aVarB.C(eVar, 0);
                i = 1;
            }
        }
        aVarB.c(eVar);
        return new UserProfileRatings(i, dC);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        UserProfileRatings userProfileRatings = (UserProfileRatings) obj;
        userProfileRatings.getClass();
        double d = userProfileRatings.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || Double.compare(d, 0.0d) != 0) {
            bVarB.D(eVar, 0, d);
        }
        bVarB.c(eVar);
    }
}

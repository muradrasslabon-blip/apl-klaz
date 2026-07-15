package ebk.data.entities.models.user_profile;

import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h0 implements kotlinx.serialization.internal.b0 {
    public static final h0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        h0 h0Var = new h0();
        a = h0Var;
        b1 b1Var = new b1("ebk.data.entities.models.user_profile.UserAddress", h0Var, 2);
        b1Var.k("location", true);
        b1Var.k("street", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(p0.a), io.ktor.utils.io.charsets.b.d(o1.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        UserLocationModel userLocationModel = null;
        String str = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                userLocationModel = (UserLocationModel) aVarB.A(eVar, 0, p0.a, userLocationModel);
                i |= 1;
            } else {
                if (iN != 1) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                str = (String) aVarB.A(eVar, 1, o1.a, str);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new UserAddress(i, userLocationModel, str);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        UserAddress userAddress = (UserAddress) obj;
        userAddress.getClass();
        String str = userAddress.b;
        UserLocationModel userLocationModel = userAddress.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || userLocationModel != null) {
            bVarB.k(eVar, 0, p0.a, userLocationModel);
        }
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 1, o1.a, str);
        }
        bVarB.c(eVar);
    }
}

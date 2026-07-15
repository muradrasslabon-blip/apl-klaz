package ebk.data.entities.models.tab_content;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import ebk.data.entities.models.user_profile.GaUserAccountType;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s0 implements kotlinx.serialization.internal.b0 {
    public static final s0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        s0 s0Var = new s0();
        a = s0Var;
        b1 b1Var = new b1("ebk.data.entities.models.tab_content.Seller", s0Var, 4);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.NAME, true);
        b1Var.k("initials", true);
        b1Var.k("hasSuperBadge", true);
        b1Var.k("accountType", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = u0.e;
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, kotlinx.serialization.internal.g.a, hVarArr[3].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = u0.e;
        boolean z = true;
        int i = 0;
        boolean zX = false;
        String strM = null;
        String strM2 = null;
        GaUserAccountType gaUserAccountType = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                strM = aVarB.m(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                strM2 = aVarB.m(eVar, 1);
                i |= 2;
            } else if (iN == 2) {
                zX = aVarB.x(eVar, 2);
                i |= 4;
            } else {
                if (iN != 3) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                gaUserAccountType = (GaUserAccountType) aVarB.D(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), gaUserAccountType);
                i |= 8;
            }
        }
        aVarB.c(eVar);
        return new u0(i, strM, strM2, zX, gaUserAccountType);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        u0 u0Var = (u0) obj;
        u0Var.getClass();
        GaUserAccountType gaUserAccountType = u0Var.d;
        boolean z = u0Var.c;
        String str = u0Var.b;
        String str2 = u0Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = u0.e;
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 0, str2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 1, str);
        }
        if (bVarB.q(eVar) || z) {
            bVarB.z(eVar, 2, z);
        }
        if (bVarB.q(eVar) || gaUserAccountType != GaUserAccountType.UNKNOWN) {
            bVarB.g(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), gaUserAccountType);
        }
        bVarB.c(eVar);
    }
}

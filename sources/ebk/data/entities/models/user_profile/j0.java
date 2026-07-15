package ebk.data.entities.models.user_profile;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j0 implements kotlinx.serialization.internal.b0 {
    public static final j0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        j0 j0Var = new j0();
        a = j0Var;
        b1 b1Var = new b1("ebk.data.entities.models.user_profile.UserBadge", j0Var, 3);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.NAME, false);
        b1Var.k("level", false);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.VALUE, true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{UserBadge.d[0].getValue(), io.ktor.utils.io.charsets.b.d(kotlinx.serialization.internal.j0.a), io.ktor.utils.io.charsets.b.d(o1.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = UserBadge.d;
        boolean z = true;
        int i = 0;
        m0 m0Var = null;
        Integer num = null;
        String str = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                m0Var = (m0) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), m0Var);
                i |= 1;
            } else if (iN == 1) {
                num = (Integer) aVarB.A(eVar, 1, kotlinx.serialization.internal.j0.a, num);
                i |= 2;
            } else {
                if (iN != 2) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                str = (String) aVarB.A(eVar, 2, o1.a, str);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new UserBadge(i, m0Var, num, str);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        UserBadge userBadge = (UserBadge) obj;
        userBadge.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlinx.serialization.b bVar = (kotlinx.serialization.b) UserBadge.d[0].getValue();
        m0 m0Var = userBadge.a;
        String str = userBadge.c;
        bVarB.g(eVar, 0, bVar, m0Var);
        bVarB.k(eVar, 1, kotlinx.serialization.internal.j0.a, userBadge.b);
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.k(eVar, 2, o1.a, str);
        }
        bVarB.c(eVar);
    }
}

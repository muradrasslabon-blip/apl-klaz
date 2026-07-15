package ebk.data.entities.models.messagebox;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a1 implements kotlinx.serialization.internal.b0 {
    public static final a1 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        a1 a1Var = new a1();
        a = a1Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.messagebox.RateUser", a1Var, 2);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.VALUE, false);
        b1Var.k("reasons", false);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{kotlinx.serialization.internal.u.a, c1.c[1].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = c1.c;
        double dC = 0.0d;
        boolean z = true;
        int i = 0;
        List list = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                dC = aVarB.C(eVar, 0);
                i |= 1;
            } else {
                if (iN != 1) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                list = (List) aVarB.D(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), list);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new c1(i, dC, list);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        c1 c1Var = (c1) obj;
        c1Var.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = c1.c;
        bVarB.D(eVar, 0, c1Var.a);
        bVarB.g(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), c1Var.b);
        bVarB.c(eVar);
    }
}

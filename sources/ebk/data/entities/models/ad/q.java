package ebk.data.entities.models.ad;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import ebk.data.entities.models.ad.AdDisplayOptions;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class q implements kotlinx.serialization.internal.b0 {
    public static final q a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        q qVar = new q();
        a = qVar;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.ad.AdDisplayOptions.BooleanDisplayOption", qVar, 3);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.NAME, false);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.VALUE, true);
        b1Var.k("action", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{kotlinx.serialization.internal.o1.a, kotlinx.serialization.internal.g.a, io.ktor.utils.io.charsets.b.d(n.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        boolean zX = false;
        String strM = null;
        AdDisplayOptionAction adDisplayOptionAction = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                strM = aVarB.m(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                zX = aVarB.x(eVar, 1);
                i |= 2;
            } else {
                if (iN != 2) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                adDisplayOptionAction = (AdDisplayOptionAction) aVarB.A(eVar, 2, n.a, adDisplayOptionAction);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new AdDisplayOptions.BooleanDisplayOption(i, strM, zX, adDisplayOptionAction);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        AdDisplayOptions.BooleanDisplayOption booleanDisplayOption = (AdDisplayOptions.BooleanDisplayOption) obj;
        booleanDisplayOption.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        String str = booleanDisplayOption.b;
        AdDisplayOptionAction adDisplayOptionAction = booleanDisplayOption.d;
        boolean z = booleanDisplayOption.c;
        bVarB.B(eVar, 0, str);
        if (bVarB.q(eVar) || z) {
            bVarB.z(eVar, 1, z);
        }
        if (bVarB.q(eVar) || adDisplayOptionAction != null) {
            bVarB.k(eVar, 2, n.a, adDisplayOptionAction);
        }
        bVarB.c(eVar);
    }
}

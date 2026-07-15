package ebk.data.entities.models.showcase;

import androidx.transition.l0;
import com.adjust.sdk.plugin.AdjustSociomantic;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements b0 {
    public static final a a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        a aVar = new a();
        a = aVar;
        b1 b1Var = new b1("ebk.data.entities.models.showcase.UserShowcaseAd", aVar, 5);
        b1Var.k("id", false);
        b1Var.k("title", true);
        b1Var.k(AdjustSociomantic.SCMSalePrice, true);
        b1Var.k("image", true);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.ACTIVE, true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(kotlinx.serialization.internal.g.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        String strM = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        Boolean bool = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                strM = aVarB.m(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                str = (String) aVarB.A(eVar, 1, o1.a, str);
                i |= 2;
            } else if (iN == 2) {
                str2 = (String) aVarB.A(eVar, 2, o1.a, str2);
                i |= 4;
            } else if (iN == 3) {
                str3 = (String) aVarB.A(eVar, 3, o1.a, str3);
                i |= 8;
            } else {
                if (iN != 4) {
                    l0.e(iN);
                    return null;
                }
                bool = (Boolean) aVarB.A(eVar, 4, kotlinx.serialization.internal.g.a, bool);
                i |= 16;
            }
        }
        aVarB.c(eVar);
        return new c(i, strM, str, str2, str3, bool);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        c cVar = (c) obj;
        cVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        String str = cVar.a;
        Boolean bool = cVar.e;
        String str2 = cVar.d;
        String str3 = cVar.c;
        String str4 = cVar.b;
        bVarB.B(eVar, 0, str);
        if (bVarB.q(eVar) || str4 != null) {
            bVarB.k(eVar, 1, o1.a, str4);
        }
        if (bVarB.q(eVar) || str3 != null) {
            bVarB.k(eVar, 2, o1.a, str3);
        }
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 3, o1.a, str2);
        }
        if (bVarB.q(eVar) || bool != null) {
            bVarB.k(eVar, 4, kotlinx.serialization.internal.g.a, bool);
        }
        bVarB.c(eVar);
    }
}

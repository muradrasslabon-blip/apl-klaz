package ebk.data.entities.models.tab_content;

import ebk.data.entities.models.tab_content.FilterOption;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class q implements kotlinx.serialization.internal.b0 {
    public static final q a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        q qVar = new q();
        a = qVar;
        b1 b1Var = new b1("Date", qVar, 5);
        b1Var.k("id", false);
        b1Var.k("localizedLabel", true);
        b1Var.k("min", true);
        b1Var.k("max", true);
        b1Var.k("isAttribute", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, io.ktor.utils.io.charsets.b.d(o1Var), o1Var, o1Var, kotlinx.serialization.internal.g.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        boolean zX = false;
        int i = 0;
        String strM = null;
        String str = null;
        String strM2 = null;
        String strM3 = null;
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
                strM2 = aVarB.m(eVar, 2);
                i |= 4;
            } else if (iN == 3) {
                strM3 = aVarB.m(eVar, 3);
                i |= 8;
            } else {
                if (iN != 4) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                zX = aVarB.x(eVar, 4);
                i |= 16;
            }
        }
        aVarB.c(eVar);
        return new FilterOption.Date(strM, str, strM2, strM3, zX, i);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        FilterOption.Date date = (FilterOption.Date) obj;
        date.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        String str = date.b;
        boolean z = date.h;
        String str2 = date.e;
        String str3 = date.d;
        String str4 = date.c;
        bVarB.B(eVar, 0, str);
        if (bVarB.q(eVar) || str4 != null) {
            bVarB.k(eVar, 1, o1.a, str4);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str3, "")) {
            bVarB.B(eVar, 2, str3);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 3, str2);
        }
        if (bVarB.q(eVar) || z) {
            bVarB.z(eVar, 4, z);
        }
        bVarB.c(eVar);
    }
}

package ebk.data.entities.models.location;

import androidx.transition.l0;
import ebk.data.entities.models.o4;
import java.util.List;
import kotlin.collections.g0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements kotlinx.serialization.internal.b0 {
    public static final c a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        c cVar = new c();
        a = cVar;
        b1 b1Var = new b1("ebk.data.entities.models.location.LocationJson", cVar, 7);
        b1Var.k("id", true);
        b1Var.k("localized-name", true);
        b1Var.k("latitude", true);
        b1Var.k("longitude", true);
        b1Var.k("radius", true);
        b1Var.k("regions", true);
        b1Var.k("location", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = e.h;
        return new kotlinx.serialization.b[]{o1.a, io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[1].getValue()), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[2].getValue()), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[3].getValue()), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[4].getValue()), io.ktor.utils.io.charsets.b.d(a0.a), hVarArr[6].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = e.h;
        Object obj = null;
        boolean z = true;
        int i = 0;
        String strM = null;
        o4 o4Var = null;
        o4 o4Var2 = null;
        o4 o4Var3 = null;
        o4 o4Var4 = null;
        c0 c0Var = null;
        List list = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    strM = aVarB.m(eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    o4Var = (o4) aVarB.A(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), o4Var);
                    i |= 2;
                    break;
                case 2:
                    o4Var2 = (o4) aVarB.A(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), o4Var2);
                    i |= 4;
                    break;
                case 3:
                    o4Var3 = (o4) aVarB.A(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), o4Var3);
                    i |= 8;
                    break;
                case 4:
                    o4Var4 = (o4) aVarB.A(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), o4Var4);
                    i |= 16;
                    break;
                case 5:
                    c0Var = (c0) aVarB.A(eVar, 5, a0.a, c0Var);
                    i |= 32;
                    break;
                case 6:
                    list = (List) aVarB.D(eVar, 6, (kotlinx.serialization.b) hVarArr[6].getValue(), list);
                    i |= 64;
                    break;
                default:
                    l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new e(i, strM, o4Var, o4Var2, o4Var3, o4Var4, c0Var, list);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        e eVar = (e) obj;
        eVar.getClass();
        List list = eVar.g;
        c0 c0Var = eVar.f;
        o4 o4Var = eVar.e;
        o4 o4Var2 = eVar.d;
        o4 o4Var3 = eVar.c;
        o4 o4Var4 = eVar.b;
        String str = eVar.a;
        kotlinx.serialization.descriptors.e eVar2 = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar2);
        kotlin.h[] hVarArr = e.h;
        if (bVarB.q(eVar2) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar2, 0, str);
        }
        if (bVarB.q(eVar2) || o4Var4 != null) {
            bVarB.k(eVar2, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), o4Var4);
        }
        if (bVarB.q(eVar2) || o4Var3 != null) {
            bVarB.k(eVar2, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), o4Var3);
        }
        if (bVarB.q(eVar2) || o4Var2 != null) {
            bVarB.k(eVar2, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), o4Var2);
        }
        if (bVarB.q(eVar2) || o4Var != null) {
            bVarB.k(eVar2, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), o4Var);
        }
        if (bVarB.q(eVar2) || c0Var != null) {
            bVarB.k(eVar2, 5, a0.a, c0Var);
        }
        if (bVarB.q(eVar2) || !kotlin.jvm.internal.n.d(list, g0.a)) {
            bVarB.g(eVar2, 6, (kotlinx.serialization.b) hVarArr[6].getValue(), list);
        }
        bVarB.c(eVar2);
    }
}

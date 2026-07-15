package ebk.data.entities.models.payment.pudo;

import androidx.transition.l0;
import java.util.List;
import kotlin.collections.g0;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class t implements b0 {
    public static final t a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        t tVar = new t();
        a = tVar;
        b1 b1Var = new b1("ebk.data.entities.models.payment.pudo.PudoWeeklyOpeningHoursResponse", tVar, 7);
        b1Var.k("monday", true);
        b1Var.k("tuesday", true);
        b1Var.k("wednesday", true);
        b1Var.k("thursday", true);
        b1Var.k("friday", true);
        b1Var.k("saturday", true);
        b1Var.k("sunday", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = v.h;
        return new kotlinx.serialization.b[]{hVarArr[0].getValue(), hVarArr[1].getValue(), hVarArr[2].getValue(), hVarArr[3].getValue(), hVarArr[4].getValue(), hVarArr[5].getValue(), hVarArr[6].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = v.h;
        Object obj = null;
        boolean z = true;
        int i = 0;
        List list = null;
        List list2 = null;
        List list3 = null;
        List list4 = null;
        List list5 = null;
        List list6 = null;
        List list7 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    list = (List) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), list);
                    i |= 1;
                    break;
                case 1:
                    list2 = (List) aVarB.D(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), list2);
                    i |= 2;
                    break;
                case 2:
                    list3 = (List) aVarB.D(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), list3);
                    i |= 4;
                    break;
                case 3:
                    list4 = (List) aVarB.D(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), list4);
                    i |= 8;
                    break;
                case 4:
                    list5 = (List) aVarB.D(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), list5);
                    i |= 16;
                    break;
                case 5:
                    list6 = (List) aVarB.D(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), list6);
                    i |= 32;
                    break;
                case 6:
                    list7 = (List) aVarB.D(eVar, 6, (kotlinx.serialization.b) hVarArr[6].getValue(), list7);
                    i |= 64;
                    break;
                default:
                    l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new v(i, list, list2, list3, list4, list5, list6, list7);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        v vVar = (v) obj;
        vVar.getClass();
        List list = vVar.g;
        List list2 = vVar.f;
        List list3 = vVar.e;
        List list4 = vVar.d;
        List list5 = vVar.c;
        List list6 = vVar.b;
        List list7 = vVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = v.h;
        boolean zQ = bVarB.q(eVar);
        g0 g0Var = g0.a;
        if (zQ || !kotlin.jvm.internal.n.d(list7, g0Var)) {
            bVarB.g(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), list7);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list6, g0Var)) {
            bVarB.g(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), list6);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list5, g0Var)) {
            bVarB.g(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), list5);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list4, g0Var)) {
            bVarB.g(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), list4);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list3, g0Var)) {
            bVarB.g(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), list3);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list2, g0Var)) {
            bVarB.g(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), list2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list, g0Var)) {
            bVarB.g(eVar, 6, (kotlinx.serialization.b) hVarArr[6].getValue(), list);
        }
        bVarB.c(eVar);
    }
}

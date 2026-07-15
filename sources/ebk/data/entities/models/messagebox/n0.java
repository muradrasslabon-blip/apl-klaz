package ebk.data.entities.models.messagebox;

import com.surveymonkey.surveymonkeyandroidsdk.utils.SMConstants;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n0 implements kotlinx.serialization.internal.b0 {
    public static final n0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        n0 n0Var = new n0();
        a = n0Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.messagebox.GetAISuggestedMessageResponse", n0Var, 4);
        b1Var.k("aiMessage", true);
        b1Var.k("status", true);
        b1Var.k(SMConstants.ERROR, false);
        b1Var.k("traceId", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = p0.e;
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[1].getValue()), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = p0.e;
        boolean z = true;
        int i = 0;
        String str = null;
        c cVar2 = null;
        String str2 = null;
        String str3 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                str = (String) aVarB.A(eVar, 0, kotlinx.serialization.internal.o1.a, str);
                i |= 1;
            } else if (iN == 1) {
                cVar2 = (c) aVarB.A(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), cVar2);
                i |= 2;
            } else if (iN == 2) {
                str2 = (String) aVarB.A(eVar, 2, kotlinx.serialization.internal.o1.a, str2);
                i |= 4;
            } else {
                if (iN != 3) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                str3 = (String) aVarB.A(eVar, 3, kotlinx.serialization.internal.o1.a, str3);
                i |= 8;
            }
        }
        aVarB.c(eVar);
        return new p0(i, str, cVar2, str2, str3);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        p0 p0Var = (p0) obj;
        p0Var.getClass();
        c cVar = p0Var.b;
        String str = p0Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = p0.e;
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.k(eVar, 0, kotlinx.serialization.internal.o1.a, str);
        }
        if (bVarB.q(eVar) || cVar != c.NONE) {
            bVarB.k(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), cVar);
        }
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        bVarB.k(eVar, 2, o1Var, p0Var.c);
        bVarB.k(eVar, 3, o1Var, p0Var.d);
        bVarB.c(eVar);
    }
}

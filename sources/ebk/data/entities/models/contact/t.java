package ebk.data.entities.models.contact;

import androidx.transition.l0;
import java.util.Map;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class t implements kotlinx.serialization.internal.b0 {
    public static final t a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        t tVar = new t();
        a = tVar;
        b1 b1Var = new b1("ebk.data.entities.models.contact.LegalDisclaimer", tVar, 3);
        b1Var.k("text", true);
        b1Var.k("extension", true);
        b1Var.k("links", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{o1.a, io.ktor.utils.io.charsets.b.d(w.a), LegalDisclaimer.d[2].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = LegalDisclaimer.d;
        boolean z = true;
        int i = 0;
        String strM = null;
        LegalDisclaimerExtension legalDisclaimerExtension = null;
        Map map = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                strM = aVarB.m(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                legalDisclaimerExtension = (LegalDisclaimerExtension) aVarB.A(eVar, 1, w.a, legalDisclaimerExtension);
                i |= 2;
            } else {
                if (iN != 2) {
                    l0.e(iN);
                    return null;
                }
                map = (Map) aVarB.D(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), map);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new LegalDisclaimer(i, strM, legalDisclaimerExtension, map);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        LegalDisclaimer legalDisclaimer = (LegalDisclaimer) obj;
        legalDisclaimer.getClass();
        Map map = legalDisclaimer.c;
        LegalDisclaimerExtension legalDisclaimerExtension = legalDisclaimer.b;
        String str = legalDisclaimer.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = LegalDisclaimer.d;
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 0, str);
        }
        if (bVarB.q(eVar) || legalDisclaimerExtension != null) {
            bVarB.k(eVar, 1, w.a, legalDisclaimerExtension);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(map, kotlin.collections.h0.a)) {
            bVarB.g(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), map);
        }
        bVarB.c(eVar);
    }
}

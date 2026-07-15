package ebk.data.entities.models.user_profile;

import kotlinx.serialization.internal.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements kotlinx.serialization.internal.b0 {
    public static final e a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        e eVar = new e();
        a = eVar;
        b1 b1Var = new b1("ebk.data.entities.models.user_profile.AccountTypeWithInvoice", eVar, 2);
        b1Var.k("accountType", false);
        b1Var.k("preferences", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{g.c[0].getValue(), io.ktor.utils.io.charsets.b.d(b.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = g.c;
        boolean z = true;
        int i = 0;
        a aVar = null;
        d dVar = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                aVar = (a) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), aVar);
                i |= 1;
            } else {
                if (iN != 1) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                dVar = (d) aVarB.A(eVar, 1, b.a, dVar);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new g(i, aVar, dVar);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        g gVar = (g) obj;
        gVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlinx.serialization.b bVar = (kotlinx.serialization.b) g.c[0].getValue();
        a aVar = gVar.a;
        d dVar2 = gVar.b;
        bVarB.g(eVar, 0, bVar, aVar);
        if (bVarB.q(eVar) || dVar2 != null) {
            bVarB.k(eVar, 1, b.a, dVar2);
        }
        bVarB.c(eVar);
    }
}

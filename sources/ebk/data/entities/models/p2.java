package ebk.data.entities.models;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class p2 implements kotlinx.serialization.internal.b0 {
    public static final p2 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        p2 p2Var = new p2();
        a = p2Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.SearchCategoryMetadataJson", p2Var, 7);
        b1Var.k("minPrice", true);
        b1Var.k("maxPrice", true);
        b1Var.k("attributes", true);
        b1Var.k("buyNowOnly", true);
        b1Var.k("shippable", true);
        b1Var.k("shippingCarrier", true);
        b1Var.k("dependent-attributes", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        q qVar = q.a;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(qVar), io.ktor.utils.io.charsets.b.d(qVar), io.ktor.utils.io.charsets.b.d(t.a), io.ktor.utils.io.charsets.b.d(qVar), io.ktor.utils.io.charsets.b.d(qVar), io.ktor.utils.io.charsets.b.d(qVar), io.ktor.utils.io.charsets.b.d(v0.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        s sVar = null;
        s sVar2 = null;
        v vVar = null;
        s sVar3 = null;
        s sVar4 = null;
        s sVar5 = null;
        x0 x0Var = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    break;
                case 0:
                    sVar = (s) aVarB.A(eVar, 0, q.a, sVar);
                    i |= 1;
                    break;
                case 1:
                    sVar2 = (s) aVarB.A(eVar, 1, q.a, sVar2);
                    i |= 2;
                    break;
                case 2:
                    vVar = (v) aVarB.A(eVar, 2, t.a, vVar);
                    i |= 4;
                    break;
                case 3:
                    sVar3 = (s) aVarB.A(eVar, 3, q.a, sVar3);
                    i |= 8;
                    break;
                case 4:
                    sVar4 = (s) aVarB.A(eVar, 4, q.a, sVar4);
                    i |= 16;
                    break;
                case 5:
                    sVar5 = (s) aVarB.A(eVar, 5, q.a, sVar5);
                    i |= 32;
                    break;
                case 6:
                    x0Var = (x0) aVarB.A(eVar, 6, v0.a, x0Var);
                    i |= 64;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new r2(i, sVar, sVar2, vVar, sVar3, sVar4, sVar5, x0Var);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        r2 r2Var = (r2) obj;
        r2Var.getClass();
        x0 x0Var = r2Var.g;
        s sVar = r2Var.f;
        s sVar2 = r2Var.e;
        s sVar3 = r2Var.d;
        v vVar = r2Var.c;
        s sVar4 = r2Var.b;
        s sVar5 = r2Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || sVar5 != null) {
            bVarB.k(eVar, 0, q.a, sVar5);
        }
        if (bVarB.q(eVar) || sVar4 != null) {
            bVarB.k(eVar, 1, q.a, sVar4);
        }
        if (bVarB.q(eVar) || vVar != null) {
            bVarB.k(eVar, 2, t.a, vVar);
        }
        if (bVarB.q(eVar) || sVar3 != null) {
            bVarB.k(eVar, 3, q.a, sVar3);
        }
        if (bVarB.q(eVar) || sVar2 != null) {
            bVarB.k(eVar, 4, q.a, sVar2);
        }
        if (bVarB.q(eVar) || sVar != null) {
            bVarB.k(eVar, 5, q.a, sVar);
        }
        if (bVarB.q(eVar) || x0Var != null) {
            bVarB.k(eVar, 6, v0.a, x0Var);
        }
        bVarB.c(eVar);
    }
}

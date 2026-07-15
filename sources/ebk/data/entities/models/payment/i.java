package ebk.data.entities.models.payment;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i implements kotlinx.serialization.internal.b0 {
    public static final i a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        i iVar = new i();
        a = iVar;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.AdyenKycStatusResponse", iVar, 6);
        b1Var.k("basicKyc", true);
        b1Var.k("changeIban", true);
        b1Var.k("showOpp", true);
        b1Var.k("oppUrl", true);
        b1Var.k("initialOppKycDone", true);
        b1Var.k("advancedKyc", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.b bVarD = io.ktor.utils.io.charsets.b.d(f.a);
        kotlinx.serialization.internal.g gVar = kotlinx.serialization.internal.g.a;
        return new kotlinx.serialization.b[]{gVar, gVar, gVar, kotlinx.serialization.internal.o1.a, gVar, bVarD};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        boolean zX = false;
        boolean zX2 = false;
        boolean zX3 = false;
        boolean zX4 = false;
        String strM = null;
        h hVar = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    break;
                case 0:
                    zX = aVarB.x(eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    zX2 = aVarB.x(eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    zX3 = aVarB.x(eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    strM = aVarB.m(eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    zX4 = aVarB.x(eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    hVar = (h) aVarB.A(eVar, 5, f.a, hVar);
                    i |= 32;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new k(i, zX, zX2, zX3, strM, zX4, hVar);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        k kVar = (k) obj;
        kVar.getClass();
        h hVar = kVar.f;
        boolean z = kVar.e;
        String str = kVar.d;
        boolean z2 = kVar.c;
        boolean z3 = kVar.b;
        boolean z4 = kVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || z4) {
            bVarB.z(eVar, 0, z4);
        }
        if (bVarB.q(eVar) || z3) {
            bVarB.z(eVar, 1, z3);
        }
        if (bVarB.q(eVar) || z2) {
            bVarB.z(eVar, 2, z2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 3, str);
        }
        if (bVarB.q(eVar) || z) {
            bVarB.z(eVar, 4, z);
        }
        if (bVarB.q(eVar) || hVar != null) {
            bVarB.k(eVar, 5, f.a, hVar);
        }
        bVarB.c(eVar);
    }
}

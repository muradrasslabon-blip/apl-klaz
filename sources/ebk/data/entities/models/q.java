package ebk.data.entities.models;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class q implements kotlinx.serialization.internal.b0 {
    public static final q a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        q qVar = new q();
        a = qVar;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.AttributeMetadataJsonSimple", qVar, 3);
        b1Var.k("type", true);
        b1Var.k("search-param", true);
        b1Var.k("localized-label", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        String str = null;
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
                str2 = (String) aVarB.A(eVar, 1, kotlinx.serialization.internal.o1.a, str2);
                i |= 2;
            } else {
                if (iN != 2) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                str3 = (String) aVarB.A(eVar, 2, kotlinx.serialization.internal.o1.a, str3);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new s(i, str, str2, str3);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        s sVar = (s) obj;
        sVar.getClass();
        String str = sVar.c;
        String str2 = sVar.b;
        String str3 = sVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || str3 != null) {
            bVarB.k(eVar, 0, kotlinx.serialization.internal.o1.a, str3);
        }
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 1, kotlinx.serialization.internal.o1.a, str2);
        }
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 2, kotlinx.serialization.internal.o1.a, str);
        }
        bVarB.c(eVar);
    }
}

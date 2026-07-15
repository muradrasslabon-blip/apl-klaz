package ebk.data.entities.models;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class r0 implements kotlinx.serialization.internal.b0 {
    public static final r0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        r0 r0Var = new r0();
        a = r0Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.Dac7ErrorMessage", r0Var, 7);
        b1Var.k("title", true);
        b1Var.k("subTitle", true);
        b1Var.k("body", true);
        b1Var.k("dataFormLink", true);
        b1Var.k("dataFormLinkTitle", true);
        b1Var.k("moreInfoLinkTitle", true);
        b1Var.k("moreInfoLink", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var)};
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
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str = (String) aVarB.A(eVar, 0, kotlinx.serialization.internal.o1.a, str);
                    i |= 1;
                    break;
                case 1:
                    str2 = (String) aVarB.A(eVar, 1, kotlinx.serialization.internal.o1.a, str2);
                    i |= 2;
                    break;
                case 2:
                    str3 = (String) aVarB.A(eVar, 2, kotlinx.serialization.internal.o1.a, str3);
                    i |= 4;
                    break;
                case 3:
                    str4 = (String) aVarB.A(eVar, 3, kotlinx.serialization.internal.o1.a, str4);
                    i |= 8;
                    break;
                case 4:
                    str5 = (String) aVarB.A(eVar, 4, kotlinx.serialization.internal.o1.a, str5);
                    i |= 16;
                    break;
                case 5:
                    str6 = (String) aVarB.A(eVar, 5, kotlinx.serialization.internal.o1.a, str6);
                    i |= 32;
                    break;
                case 6:
                    str7 = (String) aVarB.A(eVar, 6, kotlinx.serialization.internal.o1.a, str7);
                    i |= 64;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new Dac7ErrorMessage(i, str, str2, str3, str4, str5, str6, str7);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        Dac7ErrorMessage dac7ErrorMessage = (Dac7ErrorMessage) obj;
        dac7ErrorMessage.getClass();
        String str = dac7ErrorMessage.g;
        String str2 = dac7ErrorMessage.f;
        String str3 = dac7ErrorMessage.e;
        String str4 = dac7ErrorMessage.d;
        String str5 = dac7ErrorMessage.c;
        String str6 = dac7ErrorMessage.b;
        String str7 = dac7ErrorMessage.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str7, "")) {
            bVarB.k(eVar, 0, kotlinx.serialization.internal.o1.a, str7);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str6, "")) {
            bVarB.k(eVar, 1, kotlinx.serialization.internal.o1.a, str6);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str5, "")) {
            bVarB.k(eVar, 2, kotlinx.serialization.internal.o1.a, str5);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str4, "")) {
            bVarB.k(eVar, 3, kotlinx.serialization.internal.o1.a, str4);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str3, "")) {
            bVarB.k(eVar, 4, kotlinx.serialization.internal.o1.a, str3);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.k(eVar, 5, kotlinx.serialization.internal.o1.a, str2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.k(eVar, 6, kotlinx.serialization.internal.o1.a, str);
        }
        bVarB.c(eVar);
    }
}

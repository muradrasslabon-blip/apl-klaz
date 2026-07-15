package ebk.util.payment.google_pay.entity;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class h implements kotlinx.serialization.internal.b0 {
    public static final h a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        h hVar = new h();
        a = hVar;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.util.payment.google_pay.entity.BillingAddressParameters", hVar, 2);
        b1Var.k("format", false);
        b1Var.k("phoneNumberRequired", false);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{BillingAddressParameters.d[0].getValue(), kotlinx.serialization.internal.g.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = BillingAddressParameters.d;
        boolean z = true;
        int i = 0;
        boolean zX = false;
        g gVar = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                gVar = (g) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), gVar);
                i |= 1;
            } else {
                if (iN != 1) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                zX = aVarB.x(eVar, 1);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new BillingAddressParameters(i, gVar, zX);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        BillingAddressParameters billingAddressParameters = (BillingAddressParameters) obj;
        billingAddressParameters.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        bVarB.g(eVar, 0, (kotlinx.serialization.b) BillingAddressParameters.d[0].getValue(), billingAddressParameters.a);
        bVarB.z(eVar, 1, billingAddressParameters.b);
        bVarB.c(eVar);
    }
}

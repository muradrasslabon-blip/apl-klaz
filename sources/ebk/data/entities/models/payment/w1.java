package ebk.data.entities.models.payment;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class w1 implements kotlinx.serialization.internal.b0 {
    public static final w1 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        w1 w1Var = new w1();
        a = w1Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.PaymentGenerateShippingQrCodeRequestBody", w1Var, 3);
        b1Var.k("sendingAddressId", false);
        b1Var.k("hermesTermsAndConditionsAccepted", false);
        b1Var.k("hermesWeightCategory", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{kotlinx.serialization.internal.o1.a, kotlinx.serialization.internal.g.a, io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) y1.d[2].getValue())};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = y1.d;
        boolean z = true;
        int i = 0;
        boolean zX = false;
        String strM = null;
        ebk.ui.payment.shipping_label.seller_address.b bVar = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                strM = aVarB.m(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                zX = aVarB.x(eVar, 1);
                i |= 2;
            } else {
                if (iN != 2) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                bVar = (ebk.ui.payment.shipping_label.seller_address.b) aVarB.A(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), bVar);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new y1(i, strM, zX, bVar);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        y1 y1Var = (y1) obj;
        y1Var.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = y1.d;
        bVarB.B(eVar, 0, y1Var.a);
        bVarB.z(eVar, 1, y1Var.b);
        bVarB.k(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), y1Var.c);
        bVarB.c(eVar);
    }
}

package ebk.util.payment.google_pay.entity;

import com.adjust.sdk.plugin.AdjustSociomantic;
import ebk.util.payment.google_pay.entity.PaymentDataResponse;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c0 implements kotlinx.serialization.internal.b0 {
    public static final c0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        c0 c0Var = new c0();
        a = c0Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.util.payment.google_pay.entity.PaymentDataResponse.PaymentMethodData", c0Var, 4);
        b1Var.k(AdjustSociomantic.SCMDescription, true);
        b1Var.k("info", true);
        b1Var.k("tokenizationData", true);
        b1Var.k("type", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, i0.a, l0.a, o1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        String strM = null;
        PaymentDataResponse.PaymentMethodData.Info info = null;
        PaymentDataResponse.PaymentMethodData.TokenizationData tokenizationData = null;
        String strM2 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                strM = aVarB.m(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                info = (PaymentDataResponse.PaymentMethodData.Info) aVarB.D(eVar, 1, i0.a, info);
                i |= 2;
            } else if (iN == 2) {
                tokenizationData = (PaymentDataResponse.PaymentMethodData.TokenizationData) aVarB.D(eVar, 2, l0.a, tokenizationData);
                i |= 4;
            } else {
                if (iN != 3) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                strM2 = aVarB.m(eVar, 3);
                i |= 8;
            }
        }
        aVarB.c(eVar);
        return new PaymentDataResponse.PaymentMethodData(i, strM, info, tokenizationData, strM2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        PaymentDataResponse.PaymentMethodData paymentMethodData = (PaymentDataResponse.PaymentMethodData) obj;
        paymentMethodData.getClass();
        String str = paymentMethodData.d;
        PaymentDataResponse.PaymentMethodData.TokenizationData tokenizationData = paymentMethodData.c;
        PaymentDataResponse.PaymentMethodData.Info info = paymentMethodData.b;
        String str2 = paymentMethodData.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 0, str2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(info, new PaymentDataResponse.PaymentMethodData.Info())) {
            bVarB.g(eVar, 1, i0.a, info);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(tokenizationData, new PaymentDataResponse.PaymentMethodData.TokenizationData())) {
            bVarB.g(eVar, 2, l0.a, tokenizationData);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 3, str);
        }
        bVarB.c(eVar);
    }
}

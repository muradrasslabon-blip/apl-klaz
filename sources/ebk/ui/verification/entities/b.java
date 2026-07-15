package ebk.ui.verification.entities;

import androidx.transition.l0;
import com.surveymonkey.surveymonkeyandroidsdk.utils.SMConstants;
import kotlin.h;
import kotlin.jvm.internal.n;
import kotlinx.serialization.descriptors.e;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements b0 {
    public static final b a;
    private static final e descriptor;

    static {
        b bVar = new b();
        a = bVar;
        b1 b1Var = new b1("ebk.ui.verification.entities.SmsVerificationTrackingDataObject", bVar, 2);
        b1Var.k("origin", true);
        b1Var.k(SMConstants.ERROR, true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{SmsVerificationTrackingDataObject.c[0].getValue(), o1.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        h[] hVarArr = SmsVerificationTrackingDataObject.c;
        boolean z = true;
        int i = 0;
        d dVar = null;
        String strM = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                dVar = (d) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), dVar);
                i |= 1;
            } else {
                if (iN != 1) {
                    l0.e(iN);
                    return null;
                }
                strM = aVarB.m(eVar, 1);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new SmsVerificationTrackingDataObject(i, dVar, strM);
    }

    @Override // kotlinx.serialization.b
    public final e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        SmsVerificationTrackingDataObject smsVerificationTrackingDataObject = (SmsVerificationTrackingDataObject) obj;
        smsVerificationTrackingDataObject.getClass();
        String str = smsVerificationTrackingDataObject.b;
        d dVar2 = smsVerificationTrackingDataObject.a;
        e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        h[] hVarArr = SmsVerificationTrackingDataObject.c;
        if (bVarB.q(eVar) || dVar2 != d.UNKNOWN) {
            bVarB.g(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), dVar2);
        }
        if (bVarB.q(eVar) || !n.d(str, "")) {
            bVarB.B(eVar, 1, str);
        }
        bVarB.c(eVar);
    }
}

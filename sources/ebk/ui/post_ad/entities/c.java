package ebk.ui.post_ad.entities;

import androidx.transition.l0;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.surveymonkey.surveymonkeyandroidsdk.utils.SMConstants;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;
import kotlinx.serialization.internal.p0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements kotlinx.serialization.internal.b0 {
    public static final c a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        c cVar = new c();
        a = cVar;
        b1 b1Var = new b1("ebk.ui.post_ad.entities.PostAdAttachment", cVar, 8);
        b1Var.k("id", false);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.NAME, false);
        b1Var.k("type", false);
        b1Var.k("status", false);
        b1Var.k("progress", true);
        b1Var.k(SMConstants.ERROR, true);
        b1Var.k("remoteUrl", true);
        b1Var.k("size", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = e.i;
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, hVarArr[2].getValue(), hVarArr[3].getValue(), kotlinx.serialization.internal.a0.a, o1Var, o1Var, p0.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = e.i;
        int i = 0;
        String strM = null;
        String strM2 = null;
        g gVar = null;
        f fVar = null;
        String strM3 = null;
        String strM4 = null;
        float fR = 0.0f;
        long jG = 0;
        boolean z = true;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strM = aVarB.m(eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    strM2 = aVarB.m(eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    gVar = (g) aVarB.D(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), gVar);
                    i |= 4;
                    break;
                case 3:
                    fVar = (f) aVarB.D(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), fVar);
                    i |= 8;
                    break;
                case 4:
                    fR = aVarB.r(eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    strM3 = aVarB.m(eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    strM4 = aVarB.m(eVar, 6);
                    i |= 64;
                    break;
                case 7:
                    jG = aVarB.g(eVar, 7);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new e(i, strM, strM2, gVar, fVar, fR, strM3, strM4, jG);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        e eVar = (e) obj;
        eVar.getClass();
        kotlinx.serialization.descriptors.e eVar2 = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar2);
        kotlin.h[] hVarArr = e.i;
        String str = eVar.a;
        long j = eVar.h;
        String str2 = eVar.g;
        String str3 = eVar.f;
        float f = eVar.e;
        bVarB.B(eVar2, 0, str);
        bVarB.B(eVar2, 1, eVar.b);
        bVarB.g(eVar2, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), eVar.c);
        bVarB.g(eVar2, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), eVar.d);
        if (bVarB.q(eVar2) || Float.compare(f, BitmapDescriptorFactory.HUE_RED) != 0) {
            bVarB.v(eVar2, 4, f);
        }
        if (bVarB.q(eVar2) || !kotlin.jvm.internal.n.d(str3, "")) {
            bVarB.B(eVar2, 5, str3);
        }
        if (bVarB.q(eVar2) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar2, 6, str2);
        }
        if (bVarB.q(eVar2) || j != 0) {
            bVarB.E(eVar2, 7, j);
        }
        bVarB.c(eVar2);
    }
}

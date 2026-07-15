package io.ktor.util.date;

import androidx.transition.l0;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.internal.p0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements b0 {
    public static final b a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        b bVar = new b();
        a = bVar;
        b1 b1Var = new b1("io.ktor.util.date.GMTDate", bVar, 9);
        b1Var.k("seconds", false);
        b1Var.k("minutes", false);
        b1Var.k("hours", false);
        b1Var.k("dayOfWeek", false);
        b1Var.k("dayOfMonth", false);
        b1Var.k("dayOfYear", false);
        b1Var.k("month", false);
        b1Var.k("year", false);
        b1Var.k("timestamp", false);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = d.j;
        j0 j0Var = j0.a;
        return new kotlinx.serialization.b[]{j0Var, j0Var, j0Var, hVarArr[3].getValue(), j0Var, j0Var, hVarArr[6].getValue(), j0Var, p0.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = d.j;
        Object obj = null;
        int i = 0;
        int iK = 0;
        int iK2 = 0;
        int iK3 = 0;
        int iK4 = 0;
        int iK5 = 0;
        int iK6 = 0;
        h hVar = null;
        long jG = 0;
        boolean z = true;
        f fVar = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    iK = aVarB.k(eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    iK2 = aVarB.k(eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    iK3 = aVarB.k(eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    hVar = (h) aVarB.D(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), hVar);
                    i |= 8;
                    break;
                case 4:
                    iK4 = aVarB.k(eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    iK5 = aVarB.k(eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    fVar = (f) aVarB.D(eVar, 6, (kotlinx.serialization.b) hVarArr[6].getValue(), fVar);
                    i |= 64;
                    break;
                case 7:
                    iK6 = aVarB.k(eVar, 7);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    continue;
                case 8:
                    jG = aVarB.g(eVar, 8);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    continue;
                default:
                    l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new d(i, iK, iK2, iK3, hVar, iK4, iK5, fVar, iK6, jG);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        d dVar2 = (d) obj;
        dVar2.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = d.j;
        bVarB.w(0, dVar2.a, eVar);
        bVarB.w(1, dVar2.b, eVar);
        bVarB.w(2, dVar2.c, eVar);
        bVarB.g(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), dVar2.d);
        bVarB.w(4, dVar2.e, eVar);
        bVarB.w(5, dVar2.f, eVar);
        bVarB.g(eVar, 6, (kotlinx.serialization.b) hVarArr[6].getValue(), dVar2.g);
        bVarB.w(7, dVar2.h, eVar);
        bVarB.E(eVar, 8, dVar2.i);
        bVarB.c(eVar);
    }
}

package ebk.data.entities.models.transaction_rating;

import androidx.transition.l0;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.List;
import kotlin.h;
import kotlinx.serialization.descriptors.e;
import kotlinx.serialization.encoding.d;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;
import kotlinx.serialization.internal.u;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements b0 {
    public static final a a;
    private static final e descriptor;

    static {
        a aVar = new a();
        a = aVar;
        b1 b1Var = new b1("ebk.data.entities.models.transaction_rating.UserTransactionBody", aVar, 9);
        b1Var.k("adId", false);
        b1Var.k("transactionRatingReasons", false);
        b1Var.k("fromUserId", false);
        b1Var.k("review", false);
        b1Var.k("rating", false);
        b1Var.k("interactionRatingReasons", false);
        b1Var.k("id", false);
        b1Var.k("toUserId", false);
        b1Var.k("transactionId", false);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        h[] hVarArr = c.j;
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, hVarArr[1].getValue(), o1Var, io.ktor.utils.io.charsets.b.d(o1Var), u.a, hVarArr[5].getValue(), o1Var, o1Var, o1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        h[] hVarArr = c.j;
        Object obj = null;
        int i = 0;
        String strM = null;
        List list = null;
        String strM2 = null;
        String str = null;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        double dC = 0.0d;
        boolean z = true;
        List list2 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    strM = aVarB.m(eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    list = (List) aVarB.D(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), list);
                    i |= 2;
                    break;
                case 2:
                    strM2 = aVarB.m(eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    str = (String) aVarB.A(eVar, 3, o1.a, str);
                    i |= 8;
                    break;
                case 4:
                    dC = aVarB.C(eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    list2 = (List) aVarB.D(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), list2);
                    i |= 32;
                    break;
                case 6:
                    strM3 = aVarB.m(eVar, 6);
                    i |= 64;
                    continue;
                case 7:
                    strM4 = aVarB.m(eVar, 7);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    continue;
                case 8:
                    strM5 = aVarB.m(eVar, 8);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    continue;
                default:
                    l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new c(i, strM, list, strM2, str, dC, list2, strM3, strM4, strM5);
    }

    @Override // kotlinx.serialization.b
    public final e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(d dVar, Object obj) {
        c cVar = (c) obj;
        cVar.getClass();
        e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        h[] hVarArr = c.j;
        bVarB.B(eVar, 0, cVar.a);
        bVarB.g(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), cVar.b);
        bVarB.B(eVar, 2, cVar.c);
        bVarB.k(eVar, 3, o1.a, cVar.d);
        bVarB.D(eVar, 4, cVar.e);
        bVarB.g(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), cVar.f);
        bVarB.B(eVar, 6, cVar.g);
        bVarB.B(eVar, 7, cVar.h);
        bVarB.B(eVar, 8, cVar.i);
        bVarB.c(eVar);
    }
}

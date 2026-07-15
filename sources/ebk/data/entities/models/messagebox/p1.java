package ebk.data.entities.models.messagebox;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class p1 implements kotlinx.serialization.internal.b0 {
    public static final p1 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        p1 p1Var = new p1();
        a = p1Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.messagebox.UserInteractionRequest", p1Var, 11);
        b1Var.k("adId", false);
        b1Var.k("adUserId", false);
        b1Var.k("adCategoryId", false);
        b1Var.k("adTitle", false);
        b1Var.k("sourceUserId", false);
        b1Var.k("targetUserId", false);
        b1Var.k("rating", false);
        b1Var.k("reasons", false);
        b1Var.k("conversationPreviewId", false);
        b1Var.k("conversationSourceUserNickname", false);
        b1Var.k("conversationTargetUserNickname", false);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = r1.l;
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, kotlinx.serialization.internal.j0.a, hVarArr[7].getValue(), o1Var, o1Var, o1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = r1.l;
        Object obj = null;
        boolean z = true;
        List list = null;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        String strM6 = null;
        String strM7 = null;
        String strM8 = null;
        String strM9 = null;
        int i = 0;
        int iK = 0;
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
                    strM2 = aVarB.m(eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    strM3 = aVarB.m(eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    strM4 = aVarB.m(eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    strM5 = aVarB.m(eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    strM6 = aVarB.m(eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    iK = aVarB.k(eVar, 6);
                    i |= 64;
                    break;
                case 7:
                    list = (List) aVarB.D(eVar, 7, (kotlinx.serialization.b) hVarArr[7].getValue(), list);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    break;
                case 8:
                    strM7 = aVarB.m(eVar, 8);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    break;
                case 9:
                    strM8 = aVarB.m(eVar, 9);
                    i |= 512;
                    break;
                case 10:
                    strM9 = aVarB.m(eVar, 10);
                    i |= UserVerificationMethods.USER_VERIFY_ALL;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new r1(i, strM, strM2, strM3, strM4, strM5, strM6, iK, list, strM7, strM8, strM9);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        r1 r1Var = (r1) obj;
        r1Var.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = r1.l;
        bVarB.B(eVar, 0, r1Var.a);
        bVarB.B(eVar, 1, r1Var.b);
        bVarB.B(eVar, 2, r1Var.c);
        bVarB.B(eVar, 3, r1Var.d);
        bVarB.B(eVar, 4, r1Var.e);
        bVarB.B(eVar, 5, r1Var.f);
        bVarB.w(6, r1Var.g, eVar);
        bVarB.g(eVar, 7, (kotlinx.serialization.b) hVarArr[7].getValue(), r1Var.h);
        bVarB.B(eVar, 8, r1Var.i);
        bVarB.B(eVar, 9, r1Var.j);
        bVarB.B(eVar, 10, r1Var.k);
        bVarB.c(eVar);
    }
}

package ebk.data.entities.models.auth;

import com.google.android.gms.common.Scopes;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b0 implements kotlinx.serialization.internal.b0 {
    public static final b0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        b0 b0Var = new b0();
        a = b0Var;
        b1 b1Var = new b1("ebk.data.entities.models.auth.RegisterUser", b0Var, 6);
        b1Var.k(Scopes.EMAIL, false);
        b1Var.k("password", false);
        b1Var.k("contactName", false);
        b1Var.k("passwordConfirmation", false);
        b1Var.k("marketingOptIn", false);
        b1Var.k("accountType", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, o1Var, kotlinx.serialization.internal.g.a, io.ktor.utils.io.charsets.b.d(o1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        boolean zX = false;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String str = null;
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
                    strM3 = aVarB.m(eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    strM4 = aVarB.m(eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    zX = aVarB.x(eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    str = (String) aVarB.A(eVar, 5, o1.a, str);
                    i |= 32;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new d0(strM, strM2, i, zX, strM3, strM4, str);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        d0 d0Var = (d0) obj;
        d0Var.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        bVarB.B(eVar, 0, d0Var.a);
        bVarB.B(eVar, 1, d0Var.b);
        bVarB.B(eVar, 2, d0Var.c);
        bVarB.B(eVar, 3, d0Var.d);
        bVarB.z(eVar, 4, d0Var.e);
        bVarB.k(eVar, 5, o1.a, d0Var.f);
        bVarB.c(eVar);
    }
}

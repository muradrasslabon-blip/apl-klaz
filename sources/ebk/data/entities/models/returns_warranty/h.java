package ebk.data.entities.models.returns_warranty;

import androidx.transition.l0;
import java.util.Date;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h implements b0 {
    public static final h a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        h hVar = new h();
        a = hVar;
        b1 b1Var = new b1("ebk.data.entities.models.returns_warranty.ReturnsRevocationDocument", hVar, 6);
        b1Var.k("id", true);
        b1Var.k("type", true);
        b1Var.k("fileName", true);
        b1Var.k("fileSize", true);
        b1Var.k("url", true);
        b1Var.k("uploadDate", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = j.g;
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[1].getValue()), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(j0.a), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(ebk.data.entities.serializers.d.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = j.g;
        boolean z = true;
        int i = 0;
        String str = null;
        a aVar = null;
        String str2 = null;
        Integer num = null;
        String str3 = null;
        Date date = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str = (String) aVarB.A(eVar, 0, o1.a, str);
                    i |= 1;
                    break;
                case 1:
                    aVar = (a) aVarB.A(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), aVar);
                    i |= 2;
                    break;
                case 2:
                    str2 = (String) aVarB.A(eVar, 2, o1.a, str2);
                    i |= 4;
                    break;
                case 3:
                    num = (Integer) aVarB.A(eVar, 3, j0.a, num);
                    i |= 8;
                    break;
                case 4:
                    str3 = (String) aVarB.A(eVar, 4, o1.a, str3);
                    i |= 16;
                    break;
                case 5:
                    date = (Date) aVarB.A(eVar, 5, ebk.data.entities.serializers.d.a, date);
                    i |= 32;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new j(i, str, aVar, str2, num, str3, date);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        j jVar = (j) obj;
        jVar.getClass();
        Date date = jVar.f;
        String str = jVar.e;
        Integer num = jVar.d;
        String str2 = jVar.c;
        a aVar = jVar.b;
        String str3 = jVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = j.g;
        if (bVarB.q(eVar) || str3 != null) {
            bVarB.k(eVar, 0, o1.a, str3);
        }
        if (bVarB.q(eVar) || aVar != null) {
            bVarB.k(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), aVar);
        }
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 2, o1.a, str2);
        }
        if (bVarB.q(eVar) || num != null) {
            bVarB.k(eVar, 3, j0.a, num);
        }
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 4, o1.a, str);
        }
        if (bVarB.q(eVar) || date != null) {
            bVarB.k(eVar, 5, ebk.data.entities.serializers.d.a, date);
        }
        bVarB.c(eVar);
    }
}

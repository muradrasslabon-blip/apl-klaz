package ebk.data.entities.models;

import com.adjust.sdk.plugin.AdjustSociomantic;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.math.BigDecimal;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j implements kotlinx.serialization.internal.b0 {
    public static final j a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        j jVar = new j();
        a = jVar;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.Article", jVar, 10);
        b1Var.k("id", true);
        b1Var.k("title", true);
        b1Var.k(AdjustSociomantic.SCMDescription, true);
        b1Var.k("grossPriceAmount", true);
        b1Var.k("netPriceAmount", true);
        b1Var.k("featureType", true);
        b1Var.k("featureRuntime", true);
        b1Var.k("bookable", true);
        b1Var.k("sku", true);
        b1Var.k("includedInFeaturePackage", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = Article.n;
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[3].getValue()), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[4].getValue()), o1Var, io.ktor.utils.io.charsets.b.d(o1Var), kotlinx.serialization.internal.g.a, o1Var, kotlinx.serialization.internal.j0.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = Article.n;
        Object obj = null;
        boolean z = true;
        int i = 0;
        boolean zX = false;
        int iK = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        BigDecimal bigDecimal = null;
        BigDecimal bigDecimal2 = null;
        String strM4 = null;
        String str = null;
        String strM5 = null;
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
                    bigDecimal = (BigDecimal) aVarB.A(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), bigDecimal);
                    i |= 8;
                    break;
                case 4:
                    bigDecimal2 = (BigDecimal) aVarB.A(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), bigDecimal2);
                    i |= 16;
                    break;
                case 5:
                    strM4 = aVarB.m(eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    str = (String) aVarB.A(eVar, 6, kotlinx.serialization.internal.o1.a, str);
                    i |= 64;
                    break;
                case 7:
                    zX = aVarB.x(eVar, 7);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    continue;
                case 8:
                    strM5 = aVarB.m(eVar, 8);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    continue;
                case 9:
                    iK = aVarB.k(eVar, 9);
                    i |= 512;
                    continue;
                default:
                    androidx.transition.l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new Article(i, strM, strM2, strM3, bigDecimal, bigDecimal2, strM4, str, zX, strM5, iK);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        Article article = (Article) obj;
        article.getClass();
        int i = article.k;
        String str = article.j;
        boolean z = article.h;
        String str2 = article.g;
        String str3 = article.f;
        BigDecimal bigDecimal = article.e;
        BigDecimal bigDecimal2 = article.d;
        String str4 = article.c;
        String str5 = article.b;
        String str6 = article.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = Article.n;
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str6, "")) {
            bVarB.B(eVar, 0, str6);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str5, "")) {
            bVarB.B(eVar, 1, str5);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str4, "")) {
            bVarB.B(eVar, 2, str4);
        }
        if (bVarB.q(eVar) || bigDecimal2 != null) {
            bVarB.k(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), bigDecimal2);
        }
        if (bVarB.q(eVar) || bigDecimal != null) {
            bVarB.k(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), bigDecimal);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str3, "")) {
            bVarB.B(eVar, 5, str3);
        }
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 6, kotlinx.serialization.internal.o1.a, str2);
        }
        if (bVarB.q(eVar) || z) {
            bVarB.z(eVar, 7, z);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 8, str);
        }
        if (bVarB.q(eVar) || i != 0) {
            bVarB.w(9, i, eVar);
        }
        bVarB.c(eVar);
    }
}

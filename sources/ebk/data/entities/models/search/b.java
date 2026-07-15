package ebk.data.entities.models.search;

import androidx.transition.l0;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.List;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.internal.j1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements b0 {
    public static final b a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        b bVar = new b();
        a = bVar;
        b1 b1Var = new b1("ebk.data.entities.models.search.SavedSearch", bVar, 9);
        b1Var.k("id", true);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.NAME, true);
        b1Var.k("tags", true);
        b1Var.k("numFound", true);
        b1Var.k("pushTarget", true);
        b1Var.k("visited", true);
        b1Var.k("lastVisitDate", true);
        b1Var.k("imageUrl", true);
        b1Var.k("searchModel", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = SavedSearch.$childSerializers;
        j0 j0Var = j0.a;
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{j0Var, o1Var, hVarArr[2].getValue(), j0Var, o1Var, kotlinx.serialization.internal.g.a, o1Var, o1Var, io.ktor.utils.io.charsets.b.d(k.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = SavedSearch.$childSerializers;
        Object obj = null;
        boolean z = true;
        SearchModel searchModel = null;
        String strM = null;
        List list = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        int i = 0;
        int iK = 0;
        int iK2 = 0;
        boolean zX = false;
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
                    strM = aVarB.m(eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    list = (List) aVarB.D(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), list);
                    i |= 4;
                    break;
                case 3:
                    iK2 = aVarB.k(eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    strM2 = aVarB.m(eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    zX = aVarB.x(eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    strM3 = aVarB.m(eVar, 6);
                    i |= 64;
                    break;
                case 7:
                    strM4 = aVarB.m(eVar, 7);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    break;
                case 8:
                    searchModel = (SearchModel) aVarB.A(eVar, 8, k.a, searchModel);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    break;
                default:
                    l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new SavedSearch(i, iK, strM, list, iK2, strM2, zX, strM3, strM4, searchModel, (j1) null);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        SavedSearch savedSearch = (SavedSearch) obj;
        savedSearch.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        SavedSearch.write$Self$data(savedSearch, bVarB, eVar);
        bVarB.c(eVar);
    }
}

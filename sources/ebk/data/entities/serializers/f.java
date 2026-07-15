package ebk.data.entities.serializers;

import com.adjust.sdk.Constants;
import ebk.data.entities.models.d1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.g0;
import kotlin.collections.x;
import kotlinx.serialization.internal.f1;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.json.a0;
import kotlinx.serialization.json.l;
import kotlinx.serialization.json.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements kotlinx.serialization.b {
    public static final f a = new f();
    public static final f1 b = io.ktor.utils.io.core.b.a("FeedSerializer");

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        ArrayList arrayList;
        kotlinx.serialization.json.f fVar;
        Object objS = null;
        l lVar = cVar instanceof l ? (l) cVar : null;
        n nVarI = lVar != null ? lVar.i() : null;
        a0 a0Var = nVarI instanceof a0 ? (a0) nVarI : null;
        g0 g0Var = g0.a;
        if (a0Var == null) {
            return new d1(g0Var, 0, "", "", 0, "", "", g0Var, g0Var, null, g0Var);
        }
        Object obj = a0Var.get("data");
        a0 a0Var2 = obj instanceof a0 ? (a0) obj : null;
        Object obj2 = a0Var.get(Constants.REFERRER_API_META);
        a0 a0Var3 = obj2 instanceof a0 ? (a0) obj2 : null;
        List listV = coil3.network.g.v(a0Var2, "items", e.a);
        int iU = coil3.network.g.u(a0Var2, "itemsPerPage");
        String strZ = coil3.network.g.z(a0Var2, "nextLink");
        String strZ2 = coil3.network.g.z(a0Var2, "selfLink");
        int iU2 = coil3.network.g.u(a0Var2, "pageIndex");
        String strZ3 = coil3.network.g.z(a0Var3, "topCategory", "levelOneCategory");
        String strZ4 = coil3.network.g.z(a0Var3, "topCategory", "levelTwoCategory");
        List listX = coil3.network.g.x(a0Var3, "recentKeywords");
        try {
            n nVarG = coil3.network.g.G(a0Var3, (String[]) Arrays.copyOf(new String[]{"recentCategories"}, 1));
            fVar = nVarG instanceof kotlinx.serialization.json.f ? (kotlinx.serialization.json.f) nVarG : null;
        } catch (Exception unused) {
        }
        if (fVar != null) {
            arrayList = new ArrayList(x.o(fVar, 10));
            Iterator it = fVar.a.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((Number) coil3.network.g.s(j0.a, (n) it.next())).intValue()));
            }
        } else {
            arrayList = null;
        }
        List list = arrayList == null ? g0Var : arrayList;
        kotlinx.serialization.b bVarSerializer = ebk.data.entities.models.feed.c.Companion.serializer();
        bVarSerializer.getClass();
        a0 a0Var4 = a0Var2 != null ? a0Var2 : null;
        if (a0Var4 != null) {
            try {
                n nVar = (n) a0Var4.get("promotedSeller");
                if (nVar != null) {
                    objS = coil3.network.g.s(bVarSerializer, nVar);
                }
            } catch (Exception unused2) {
            }
        }
        return new d1(listV, iU, strZ, strZ2, iU2, strZ3, strZ4, listX, list, (ebk.data.entities.models.feed.c) objS, coil3.network.g.v(a0Var2, "lastViewedItems", e.a));
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        ((d1) obj).getClass();
    }
}

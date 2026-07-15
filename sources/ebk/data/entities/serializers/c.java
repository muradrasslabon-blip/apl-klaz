package ebk.data.entities.serializers;

import com.adjust.sdk.plugin.AdjustSociomantic;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import ebk.data.entities.models.Category;
import ebk.data.entities.models.user_targeting.m;
import kotlin.collections.e0;
import kotlin.r;
import kotlinx.serialization.internal.f1;
import kotlinx.serialization.json.a0;
import kotlinx.serialization.json.l;
import kotlinx.serialization.json.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements kotlinx.serialization.b {
    public static final c a = new c();
    public static final r b = new r(new m(18));
    public static final f1 c = io.ktor.utils.io.core.b.a("CategorySerializer");

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        n nVar;
        String str = null;
        l lVar = cVar instanceof l ? (l) cVar : null;
        n nVarI = lVar != null ? lVar.i() : null;
        a0 a0Var = nVarI instanceof a0 ? (a0) nVarI : null;
        int i = 63;
        if (a0Var == null) {
            return new Category(i, str, str, str);
        }
        if (a0Var.containsKey("{http://www.ebayclassifiedsgroup.com/schema/category/v1}categories")) {
            n nVarG = coil3.network.g.G(a0Var, "{http://www.ebayclassifiedsgroup.com/schema/category/v1}categories", AppMeasurementSdk.ConditionalUserProperty.VALUE, AdjustSociomantic.SCMCategory);
            kotlinx.serialization.json.f fVar = nVarG instanceof kotlinx.serialization.json.f ? (kotlinx.serialization.json.f) nVarG : null;
            if (fVar == null || (nVar = (n) e0.K(fVar)) == null) {
                return new Category(i, str, str, str);
            }
        } else {
            nVar = a0Var;
        }
        String strZ = coil3.network.g.z(nVar, "id");
        String strZ2 = coil3.network.g.z(nVar, "localized-name", AppMeasurementSdk.ConditionalUserProperty.VALUE);
        String strZ3 = coil3.network.g.z(nVar, "id-name", AppMeasurementSdk.ConditionalUserProperty.VALUE);
        return (strZ3.length() == 0 || strZ2.length() == 0) ? (Category) ((l) cVar).d().a((kotlinx.serialization.b) b.getValue(), a0Var) : new Category(strZ, strZ2, strZ3, coil3.network.g.z(nVar, "parent-id", AppMeasurementSdk.ConditionalUserProperty.VALUE), coil3.network.g.v(nVar, AdjustSociomantic.SCMCategory, Category.Companion.serializer()), Boolean.parseBoolean(coil3.network.g.z(nVar, "has-fake-sub-category", AppMeasurementSdk.ConditionalUserProperty.VALUE)));
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return c;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        Category category = (Category) obj;
        category.getClass();
        ((kotlinx.serialization.b) b.getValue()).serialize(dVar, category);
    }
}

package kotlinx.collections.immutable.implementations.immutableMap;

import androidx.collection.x;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.n;
import java.util.Map;
import retrofit2.q0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends x implements kotlin.jvm.internal.markers.d {
    public final /* synthetic */ int d = 0;
    public final Object e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Map map, Object obj, kotlinx.collections.immutable.implementations.persistentOrderedMap.a aVar) {
        super(2, obj, aVar.a);
        map.getClass();
        this.e = map;
        this.f = aVar;
    }

    @Override // androidx.collection.x, java.util.Map.Entry
    public final Object getValue() {
        switch (this.d) {
            case 0:
                return this.f;
            default:
                return ((kotlinx.collections.immutable.implementations.persistentOrderedMap.a) this.f).a;
        }
    }

    @Override // androidx.collection.x, java.util.Map.Entry
    public final Object setValue(Object obj) {
        int i = this.d;
        Object obj2 = this.b;
        Object obj3 = this.e;
        switch (i) {
            case 0:
                Object obj4 = this.f;
                this.f = obj;
                e eVar = (e) ((androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.g) obj3).b;
                d dVar = eVar.e;
                if (!dVar.containsKey(obj2)) {
                    return obj4;
                }
                boolean z = eVar.c;
                if (!z) {
                    dVar.put(obj2, obj);
                } else {
                    if (!z) {
                        q0.a();
                        return null;
                    }
                    n nVar = ((n[]) eVar.d)[eVar.b];
                    Object obj5 = nVar.b[nVar.d];
                    dVar.put(obj2, obj);
                    eVar.e(obj5 != null ? obj5.hashCode() : 0, dVar.c, obj5, 0, 0, false);
                }
                eVar.h = dVar.e;
                return obj4;
            default:
                kotlinx.collections.immutable.implementations.persistentOrderedMap.a aVar = (kotlinx.collections.immutable.implementations.persistentOrderedMap.a) this.f;
                Object obj6 = aVar.a;
                kotlinx.collections.immutable.implementations.persistentOrderedMap.a aVar2 = new kotlinx.collections.immutable.implementations.persistentOrderedMap.a(obj, aVar.b, aVar.c);
                this.f = aVar2;
                ((Map) obj3).put(obj2, aVar2);
                return obj6;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.g gVar, Object obj, Object obj2) {
        super(2, obj, obj2);
        gVar.getClass();
        this.e = gVar;
        this.f = obj2;
    }
}

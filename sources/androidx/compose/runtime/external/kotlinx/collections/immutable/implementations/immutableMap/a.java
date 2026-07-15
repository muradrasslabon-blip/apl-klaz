package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

import androidx.collection.x;
import retrofit2.q0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends x implements kotlin.jvm.internal.markers.d {
    public final g d;
    public Object e;

    public a(g gVar, Object obj, Object obj2) {
        super(1, obj, obj2);
        this.d = gVar;
        this.e = obj2;
    }

    @Override // androidx.collection.x, java.util.Map.Entry
    public final Object getValue() {
        return this.e;
    }

    @Override // androidx.collection.x, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.e;
        this.e = obj;
        e eVar = (e) this.d.b;
        d dVar = eVar.e;
        Object obj3 = this.b;
        if (!dVar.containsKey(obj3)) {
            return obj2;
        }
        boolean z = eVar.c;
        if (!z) {
            dVar.put(obj3, obj);
        } else {
            if (!z) {
                q0.a();
                return null;
            }
            n nVar = ((n[]) eVar.d)[eVar.b];
            Object obj4 = nVar.b[nVar.d];
            dVar.put(obj3, obj);
            eVar.e(obj4 != null ? obj4.hashCode() : 0, dVar.c, obj4, 0);
        }
        eVar.h = dVar.e;
        return obj2;
    }
}

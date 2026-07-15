package kotlinx.collections.immutable.implementations.immutableMap;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends kotlin.collections.j {
    public final /* synthetic */ int a;
    public final kotlin.collections.i b;

    public /* synthetic */ f(kotlin.collections.i iVar, int i) {
        this.a = i;
        this.b = iVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.a) {
            case 0:
                ((Map.Entry) obj).getClass();
                throw new UnsupportedOperationException();
            default:
                ((Map.Entry) obj).getClass();
                throw new UnsupportedOperationException();
        }
    }

    @Override // kotlin.collections.j
    public final int b() {
        switch (this.a) {
            case 0:
                return ((d) this.b).c();
            default:
                return ((kotlinx.collections.immutable.implementations.persistentOrderedMap.d) this.b).c();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.a) {
            case 0:
                ((d) this.b).clear();
                break;
            default:
                ((kotlinx.collections.immutable.implementations.persistentOrderedMap.d) this.b).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        int i = this.a;
        kotlin.collections.i iVar = this.b;
        entry.getClass();
        switch (i) {
            case 0:
                d dVar = (d) iVar;
                dVar.getClass();
                V v = dVar.get(entry.getKey());
                if (v != 0) {
                    return v.equals(entry.getValue());
                }
                if (entry.getValue() != null || !dVar.containsKey(entry.getKey())) {
                    return false;
                }
                break;
            default:
                kotlinx.collections.immutable.implementations.persistentOrderedMap.d dVar2 = (kotlinx.collections.immutable.implementations.persistentOrderedMap.d) iVar;
                dVar2.getClass();
                V v2 = dVar2.get(entry.getKey());
                if (v2 != 0) {
                    return v2.equals(entry.getValue());
                }
                if (entry.getValue() != null || !dVar2.containsKey(entry.getKey())) {
                    return false;
                }
                break;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.g((d) this.b);
            default:
                return new kotlinx.collections.immutable.implementations.persistentOrderedMap.e((kotlinx.collections.immutable.implementations.persistentOrderedMap.d) this.b, 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        int i = this.a;
        kotlin.collections.i iVar = this.b;
        entry.getClass();
        switch (i) {
            case 0:
                return ((d) iVar).remove(entry.getKey(), entry.getValue());
            default:
                return ((kotlinx.collections.immutable.implementations.persistentOrderedMap.d) iVar).remove(entry.getKey(), entry.getValue());
        }
    }
}

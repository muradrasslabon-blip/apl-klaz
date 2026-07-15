package kotlinx.collections.immutable.implementations.immutableList;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.collections.t;
import kotlin.e0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends a {
    public static final g b = new g(new Object[0]);
    public final Object[] a;

    public g(Object[] objArr) {
        this.a = objArr;
    }

    @Override // kotlin.collections.a
    public final int b() {
        return this.a.length;
    }

    public final a c(Collection collection) {
        collection.getClass();
        if (collection.isEmpty()) {
            return this;
        }
        Object[] objArr = this.a;
        if (collection.size() + objArr.length > 32) {
            d dVarD = d();
            dVarD.addAll(collection);
            return dVarD.d();
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, collection.size() + objArr.length);
        int length = objArr.length;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArrCopyOf[length] = it.next();
            length++;
        }
        return new g(objArrCopyOf);
    }

    public final d d() {
        return new d(this, null, this.a, 0);
    }

    @Override // java.util.List
    public final Object get(int i) {
        Object[] objArr = this.a;
        e0.a(i, objArr.length);
        return objArr[i];
    }

    @Override // kotlin.collections.f, java.util.List
    public final int indexOf(Object obj) {
        return t.C(obj, this.a);
    }

    @Override // kotlin.collections.f, java.util.List
    public final int lastIndexOf(Object obj) {
        return t.G(obj, this.a);
    }

    @Override // kotlin.collections.f, java.util.List
    public final ListIterator listIterator(int i) {
        Object[] objArr = this.a;
        e0.b(i, objArr.length);
        return new b(objArr, i, objArr.length);
    }
}

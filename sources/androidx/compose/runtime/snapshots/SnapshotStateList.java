package androidx.compose.runtime.snapshots;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.m1;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class SnapshotStateList<T> implements Parcelable, a0, List<T>, RandomAccess, kotlin.jvm.internal.markers.c {
    public static final Parcelable.Creator<SnapshotStateList<Object>> CREATOR = new p(0);
    public w a;

    public SnapshotStateList(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVar) {
        f fVarJ = m.j();
        w wVar = new w(fVarJ.g(), cVar);
        if (!(fVarJ instanceof a)) {
            wVar.b = new w(1L, cVar);
        }
        this.a = wVar;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVar;
        f fVarJ;
        boolean zB;
        do {
            synchronized (q.a) {
                w wVar = this.a;
                wVar.getClass();
                w wVar2 = (w) m.h(wVar);
                i = wVar2.d;
                cVar = wVar2.c;
            }
            cVar.getClass();
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVarD = cVar.d(obj);
            if (cVarD.equals(cVar)) {
                return false;
            }
            w wVar3 = this.a;
            wVar3.getClass();
            synchronized (m.c) {
                fVarJ = m.j();
                zB = q.b((w) m.w(wVar3, this, fVarJ), i, cVarD, true);
            }
            m.n(fVarJ, this);
        } while (!zB);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        int i;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVar;
        f fVarJ;
        boolean zB;
        do {
            synchronized (q.a) {
                w wVar = this.a;
                wVar.getClass();
                w wVar2 = (w) m.h(wVar);
                i = wVar2.d;
                cVar = wVar2.c;
            }
            cVar.getClass();
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVarG = cVar.g(collection);
            if (kotlin.jvm.internal.n.d(cVarG, cVar)) {
                return false;
            }
            w wVar3 = this.a;
            wVar3.getClass();
            synchronized (m.c) {
                fVarJ = m.j();
                zB = q.b((w) m.w(wVar3, this, fVarJ), i, cVarG, true);
            }
            m.n(fVarJ, this);
        } while (!zB);
        return true;
    }

    @Override // androidx.compose.runtime.snapshots.a0
    public final void b(c0 c0Var) {
        c0Var.b = this.a;
        this.a = (w) c0Var;
    }

    @Override // androidx.compose.runtime.snapshots.a0
    public final c0 c() {
        return this.a;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        f fVarJ;
        w wVar = this.a;
        wVar.getClass();
        synchronized (m.c) {
            fVarJ = m.j();
            w wVar2 = (w) m.w(wVar, this, fVarJ);
            synchronized (q.a) {
                wVar2.c = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.i.b;
                wVar2.d++;
                wVar2.e++;
            }
        }
        m.n(fVarJ, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return q.g(this).c.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return q.g(this).c.containsAll(collection);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return q.g(this).c.get(i);
    }

    public final void i(int i, int i2) {
        int i3;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVar;
        f fVarJ;
        boolean zB;
        do {
            synchronized (q.a) {
                w wVar = this.a;
                wVar.getClass();
                w wVar2 = (w) m.h(wVar);
                i3 = wVar2.d;
                cVar = wVar2.c;
            }
            cVar.getClass();
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.f fVarH = cVar.h();
            fVarH.subList(i, i2).clear();
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVarD = fVarH.d();
            if (kotlin.jvm.internal.n.d(cVarD, cVar)) {
                return;
            }
            w wVar3 = this.a;
            wVar3.getClass();
            synchronized (m.c) {
                fVarJ = m.j();
                zB = q.b((w) m.w(wVar3, this, fVarJ), i3, cVarD, true);
            }
            m.n(fVarJ, this);
        } while (!zB);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return q.g(this).c.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return q.g(this).c.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return q.g(this).c.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new v(this, 0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVar;
        f fVarJ;
        boolean zB;
        do {
            synchronized (q.a) {
                w wVar = this.a;
                wVar.getClass();
                w wVar2 = (w) m.h(wVar);
                i = wVar2.d;
                cVar = wVar2.c;
            }
            cVar.getClass();
            int iIndexOf = cVar.indexOf(obj);
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVarJ = iIndexOf != -1 ? cVar.j(iIndexOf) : cVar;
            if (cVarJ.equals(cVar)) {
                return false;
            }
            w wVar3 = this.a;
            wVar3.getClass();
            synchronized (m.c) {
                fVarJ = m.j();
                zB = q.b((w) m.w(wVar3, this, fVarJ), i, cVarJ, true);
            }
            m.n(fVarJ, this);
        } while (!zB);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVar;
        f fVarJ;
        boolean zB;
        do {
            synchronized (q.a) {
                w wVar = this.a;
                wVar.getClass();
                w wVar2 = (w) m.h(wVar);
                i = wVar2.d;
                cVar = wVar2.c;
            }
            cVar.getClass();
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVarI = cVar.i(new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b(0, collection));
            if (kotlin.jvm.internal.n.d(cVarI, cVar)) {
                return false;
            }
            w wVar3 = this.a;
            wVar3.getClass();
            synchronized (m.c) {
                fVarJ = m.j();
                zB = q.b((w) m.w(wVar3, this, fVarJ), i, cVarI, true);
            }
            m.n(fVarJ, this);
        } while (!zB);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return q.k(this, new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b(2, collection));
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        int i2;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVar;
        f fVarJ;
        boolean zB;
        Object obj2 = get(i);
        do {
            synchronized (q.a) {
                w wVar = this.a;
                wVar.getClass();
                w wVar2 = (w) m.h(wVar);
                i2 = wVar2.d;
                cVar = wVar2.c;
            }
            cVar.getClass();
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVarK = cVar.k(i, obj);
            if (cVarK.equals(cVar)) {
                break;
            }
            w wVar3 = this.a;
            wVar3.getClass();
            synchronized (m.c) {
                fVarJ = m.j();
                zB = q.b((w) m.w(wVar3, this, fVarJ), i2, cVarK, false);
            }
            m.n(fVarJ, this);
        } while (!zB);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return q.g(this).c.b();
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        if (!(i >= 0 && i <= i2 && i2 <= size())) {
            m1.a("fromIndex or toIndex are out of bounds");
        }
        return new g0(this, i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return kotlin.jvm.internal.b.a(this);
    }

    public final String toString() {
        w wVar = this.a;
        wVar.getClass();
        return "SnapshotStateList(value=" + ((w) m.h(wVar)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVar = q.g(this).c;
        int iB = cVar.b();
        parcel.writeInt(iB);
        for (int i2 = 0; i2 < iB; i2++) {
            parcel.writeValue(cVar.get(i2));
        }
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return kotlin.jvm.internal.b.b(this, objArr);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new v(this, i);
    }

    public SnapshotStateList() {
        this(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.i.b);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        int i2;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVar;
        f fVarJ;
        boolean zB;
        do {
            synchronized (q.a) {
                w wVar = this.a;
                wVar.getClass();
                w wVar2 = (w) m.h(wVar);
                i2 = wVar2.d;
                cVar = wVar2.c;
            }
            cVar.getClass();
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVarC = cVar.c(i, obj);
            if (cVarC.equals(cVar)) {
                return;
            }
            w wVar3 = this.a;
            wVar3.getClass();
            synchronized (m.c) {
                fVarJ = m.j();
                zB = q.b((w) m.w(wVar3, this, fVarJ), i2, cVarC, true);
            }
            m.n(fVarJ, this);
        } while (!zB);
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        return q.k(this, new androidx.compose.foundation.lazy.grid.a0(i, collection, 1));
    }

    @Override // java.util.List
    public final Object remove(int i) {
        int i2;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVar;
        f fVarJ;
        boolean zB;
        Object obj = get(i);
        do {
            synchronized (q.a) {
                w wVar = this.a;
                wVar.getClass();
                w wVar2 = (w) m.h(wVar);
                i2 = wVar2.d;
                cVar = wVar2.c;
            }
            cVar.getClass();
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVarJ = cVar.j(i);
            if (cVarJ.equals(cVar)) {
                break;
            }
            w wVar3 = this.a;
            wVar3.getClass();
            synchronized (m.c) {
                fVarJ = m.j();
                zB = q.b((w) m.w(wVar3, this, fVarJ), i2, cVarJ, true);
            }
            m.n(fVarJ, this);
        } while (!zB);
        return obj;
    }
}

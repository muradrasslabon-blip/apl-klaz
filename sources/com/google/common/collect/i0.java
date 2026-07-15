package com.google.common.collect;

import com.google.firebase.crashlytics.internal.model.t1;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class i0 extends c0 implements List, RandomAccess {
    public static final f0 b = new f0(b1.e, 0);

    public static b1 j(int i, Object[] objArr) {
        return i == 0 ? b1.e : new b1(objArr, i);
    }

    public static e0 k() {
        return new e0(4);
    }

    public static i0 l(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            return m((Collection) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return b1.e;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return p(next);
        }
        e0 e0Var = new e0(4);
        e0Var.a(next);
        while (it.hasNext()) {
            e0Var.a(it.next());
        }
        return e0Var.d();
    }

    public static i0 m(Collection collection) {
        if (!(collection instanceof c0)) {
            Object[] array = collection.toArray();
            r.a(array.length, array);
            return j(array.length, array);
        }
        i0 i0VarB = ((c0) collection).b();
        if (!i0VarB.h()) {
            return i0VarB;
        }
        Object[] array2 = i0VarB.toArray(c0.a);
        return j(array2.length, array2);
    }

    public static b1 o(Long l, Long l2, Long l3, Long l4, Long l5) {
        Object[] objArr = {l, l2, l3, l4, l5};
        r.a(5, objArr);
        return j(5, objArr);
    }

    public static b1 p(Object obj) {
        Object[] objArr = {obj};
        r.a(1, objArr);
        return j(1, objArr);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.c0
    public int c(int i, Object[] objArr) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }

    @Override // com.google.common.collect.c0, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof List) {
                List list = (List) obj;
                int size = size();
                if (size == list.size()) {
                    if (!(list instanceof RandomAccess)) {
                        Iterator it = iterator();
                        Iterator it2 = list.iterator();
                        while (it.hasNext()) {
                            if (it2.hasNext() && t1.x(it.next(), it2.next())) {
                            }
                        }
                        return !it2.hasNext();
                    }
                    for (int i = 0; i < size; i++) {
                        if (t1.x(get(i), list.get(i))) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i = 1;
        for (int i2 = 0; i2 < size; i2++) {
            i = ~(~(get(i2).hashCode() + (i * 31)));
        }
        return i;
    }

    @Override // com.google.common.collect.c0
    /* JADX INFO: renamed from: i */
    public final o1 iterator() {
        return listIterator(0);
    }

    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (obj.equals(get(i))) {
                return i;
            }
        }
        return -1;
    }

    @Override // com.google.common.collect.c0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return listIterator(0);
    }

    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final f0 listIterator(int i) {
        ebk.data.repository.messagebox.j.P(i, size());
        return isEmpty() ? b : new f0(this, i);
    }

    public i0 q() {
        return size() <= 1 ? this : new g0(this);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public i0 subList(int i, int i2) {
        ebk.data.repository.messagebox.j.Q(i, i2, size());
        int i3 = i2 - i;
        return i3 == size() ? this : i3 == 0 ? b1.e : new h0(this, i, i3);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.c0
    public final i0 b() {
        return this;
    }
}

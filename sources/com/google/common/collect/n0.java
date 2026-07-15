package com.google.common.collect;

import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class n0 extends c0 implements Set {
    public static final /* synthetic */ int c = 0;
    public transient i0 b;

    public static int j(int i) {
        int iMax = Math.max(i, 2);
        if (iMax < 751619276) {
            int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
            while (((double) iHighestOneBit) * 0.7d < iMax) {
                iHighestOneBit <<= 1;
            }
            return iHighestOneBit;
        }
        if (iMax < 1073741824) {
            return 1073741824;
        }
        com.google.gson.internal.b.n("collection too large");
        return 0;
    }

    public static n0 k(int i, Object... objArr) {
        if (i == 0) {
            return h1.j;
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new n1(obj);
        }
        int iJ = j(i);
        Object[] objArr2 = new Object[iJ];
        int i2 = iJ - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object obj2 = objArr[i5];
            if (obj2 == null) {
                com.braze.models.r.c(androidx.appcompat.app.s.l(i5, "at index "));
                return null;
            }
            int iHashCode = obj2.hashCode();
            int iM = r.m(iHashCode);
            while (true) {
                int i6 = iM & i2;
                Object obj3 = objArr2[i6];
                if (obj3 == null) {
                    objArr[i4] = obj2;
                    objArr2[i6] = obj2;
                    i3 += iHashCode;
                    i4++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iM++;
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new n1(obj4);
        }
        if (j(i4) < iJ / 2) {
            return k(i4, objArr);
        }
        int length = objArr.length;
        if (i4 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new h1(objArr, i3, objArr2, i2, i4);
    }

    public static n0 l(Collection collection) {
        if ((collection instanceof n0) && !(collection instanceof SortedSet)) {
            n0 n0Var = (n0) collection;
            if (!n0Var.h()) {
                return n0Var;
            }
        }
        Object[] array = collection.toArray();
        return k(array.length, array);
    }

    @Override // com.google.common.collect.c0
    public i0 b() {
        i0 i0Var = this.b;
        if (i0Var != null) {
            return i0Var;
        }
        i0 i0VarM = m();
        this.b = i0VarM;
        return i0VarM;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof n0) && (this instanceof h1) && (((n0) obj) instanceof h1) && hashCode() != obj.hashCode()) {
            return false;
        }
        if (this != obj) {
            if (obj instanceof Set) {
                Set set = (Set) obj;
                try {
                    if (size() == set.size()) {
                        if (containsAll(set)) {
                        }
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return r.g(this);
    }

    public i0 m() {
        Object[] array = toArray(c0.a);
        f0 f0Var = i0.b;
        return i0.j(array.length, array);
    }
}

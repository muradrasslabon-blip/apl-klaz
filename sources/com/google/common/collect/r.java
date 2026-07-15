package com.google.common.collect;

import com.google.android.gms.common.api.Api;
import com.google.firebase.crashlytics.internal.model.t1;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class r {
    public final /* synthetic */ int a = 2;

    public static void a(int i, Object[] objArr) {
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == null) {
                com.braze.models.r.c(androidx.appcompat.app.s.l(i2, "at index "));
                return;
            }
        }
    }

    public static void b(Object obj, Object obj2) {
        if (obj == null) {
            com.braze.models.r.c(androidx.camera.camera2.pipe.g1.n(obj2, "null key in entry: null="));
        } else {
            if (obj2 != null) {
                return;
            }
            com.braze.models.r.c(androidx.camera.camera2.pipe.g1.o(obj, "null value in entry: ", "=null"));
        }
    }

    public static void c(int i, String str) {
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i);
    }

    public static Object d(int i) {
        if (i >= 2 && i <= 1073741824 && Integer.highestOneBit(i) == i) {
            return i <= 256 ? new byte[i] : i <= 65536 ? new short[i] : new int[i];
        }
        com.google.gson.internal.b.n(androidx.appcompat.app.s.l(i, "must be power of 2 between 2^1 and 2^30: "));
        return null;
    }

    public static Object e(Iterable iterable) {
        Object next;
        if (!(iterable instanceof List)) {
            Iterator it = iterable.iterator();
            do {
                next = it.next();
            } while (it.hasNext());
            return next;
        }
        List list = (List) iterable;
        if (!list.isEmpty()) {
            return list.get(list.size() - 1);
        }
        retrofit2.q0.a();
        return null;
    }

    public static boolean f(Comparator comparator, Collection collection) {
        Object objComparator;
        comparator.getClass();
        collection.getClass();
        if (collection instanceof SortedSet) {
            objComparator = ((SortedSet) collection).comparator();
            if (objComparator == null) {
                objComparator = z0.b;
            }
        } else {
            if (!(collection instanceof p0)) {
                return false;
            }
            objComparator = ((p0) collection).d;
        }
        return comparator.equals(objComparator);
    }

    public static int g(Set set) {
        Iterator it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i = ~(~(i + (next != null ? next.hashCode() : 0)));
        }
        return i;
    }

    public static l1 h(Set set, n0 n0Var) {
        ebk.data.repository.messagebox.j.N(set, "set1");
        ebk.data.repository.messagebox.j.N(n0Var, "set2");
        return new l1(set, n0Var);
    }

    public static int i(int i, int i2, int i3) {
        return (i & (~i3)) | (i2 & i3);
    }

    public static HashSet j(int i) {
        int iCeil;
        if (i < 3) {
            c(i, "expectedSize");
            iCeil = i + 1;
        } else {
            iCeil = i < 1073741824 ? (int) Math.ceil(((double) i) / 0.75d) : Api.BaseClientBuilder.API_PRIORITY_OTHER;
        }
        return new HashSet(iCeil);
    }

    public static int k(Object obj, Object obj2, int i, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int i2;
        int i3;
        int iN = n(obj);
        int i4 = iN & i;
        int iO = o(i4, obj3);
        if (iO != 0) {
            int i5 = ~i;
            int i6 = iN & i5;
            int i7 = -1;
            while (true) {
                i2 = iO - 1;
                i3 = iArr[i2];
                if ((i3 & i5) == i6 && t1.x(obj, objArr[i2]) && (objArr2 == null || t1.x(obj2, objArr2[i2]))) {
                    break;
                }
                int i8 = i3 & i;
                if (i8 == 0) {
                    break;
                }
                i7 = i2;
                iO = i8;
            }
            int i9 = i3 & i;
            if (i7 == -1) {
                p(i4, i9, obj3);
                return i2;
            }
            iArr[i7] = i(iArr[i7], i9, i);
            return i2;
        }
        return -1;
    }

    public static List l(List list) {
        return list instanceof i0 ? ((i0) list).q() : list instanceof u0 ? ((u0) list).a : list instanceof RandomAccess ? new s0(list) : new u0(list);
    }

    public static int m(int i) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i) * (-862048943)), 15)) * 461845907);
    }

    public static int n(Object obj) {
        return m(obj == null ? 0 : obj.hashCode());
    }

    public static int o(int i, Object obj) {
        return obj instanceof byte[] ? ((byte[]) obj)[i] & 255 : obj instanceof short[] ? ((short[]) obj)[i] & 65535 : ((int[]) obj)[i];
    }

    public static void p(int i, int i2, Object obj) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i] = (byte) i2;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i] = (short) i2;
        } else {
            ((int[]) obj)[i] = i2;
        }
    }

    public String toString() {
        switch (this.a) {
            case 2:
                return ((com.google.common.util.concurrent.a1) this).b.toString();
            default:
                return super.toString();
        }
    }
}

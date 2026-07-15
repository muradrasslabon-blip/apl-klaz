package kotlin.collections;

import androidx.camera.camera2.pipe.g1;
import com.braze.l1;
import com.google.android.gms.common.api.Api;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class m extends h {
    public static final Object[] d = new Object[0];
    public int a;
    public Object[] b;
    public int c;

    public m(int i) {
        Object[] objArr;
        if (i == 0) {
            objArr = d;
        } else {
            if (i <= 0) {
                com.google.gson.internal.b.n(androidx.appcompat.app.s.l(i, "Illegal Capacity: "));
                throw null;
            }
            objArr = new Object[i];
        }
        this.b = objArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int length;
        int i2 = this.c;
        if (i < 0 || i > i2) {
            com.google.gson.internal.b.v(g1.m(i, i2, "index: ", ", size: "));
            return;
        }
        if (i == i2) {
            addLast(obj);
            return;
        }
        if (i == 0) {
            addFirst(obj);
            return;
        }
        n();
        g(this.c + 1);
        int iM = m(this.a + i);
        int i3 = this.c;
        if (i < ((i3 + 1) >> 1)) {
            if (iM == 0) {
                Object[] objArr = this.b;
                objArr.getClass();
                length = objArr.length - 1;
            } else {
                length = iM - 1;
            }
            int length2 = this.a;
            if (length2 == 0) {
                Object[] objArr2 = this.b;
                objArr2.getClass();
                length2 = objArr2.length;
            }
            int i4 = length2 - 1;
            int i5 = this.a;
            Object[] objArr3 = this.b;
            if (length >= i5) {
                objArr3[i4] = objArr3[i5];
                q.i(objArr3, i5, objArr3, i5 + 1, length + 1);
            } else {
                q.i(objArr3, i5 - 1, objArr3, i5, objArr3.length);
                Object[] objArr4 = this.b;
                objArr4[objArr4.length - 1] = objArr4[0];
                q.i(objArr4, 0, objArr4, 1, length + 1);
            }
            this.b[length] = obj;
            this.a = i4;
        } else {
            int iM2 = m(i3 + this.a);
            Object[] objArr5 = this.b;
            if (iM < iM2) {
                q.i(objArr5, iM + 1, objArr5, iM, iM2);
            } else {
                q.i(objArr5, 1, objArr5, 0, iM2);
                Object[] objArr6 = this.b;
                objArr6[0] = objArr6[objArr6.length - 1];
                q.i(objArr6, iM + 1, objArr6, iM, objArr6.length - 1);
            }
            this.b[iM] = obj;
        }
        this.c++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        int i2 = this.c;
        if (i < 0 || i > i2) {
            com.google.gson.internal.b.v(g1.m(i, i2, "index: ", ", size: "));
            return false;
        }
        if (collection.isEmpty()) {
            return false;
        }
        if (i == this.c) {
            return addAll(collection);
        }
        n();
        g(collection.size() + this.c);
        int iM = m(this.c + this.a);
        int iM2 = m(this.a + i);
        int size = collection.size();
        if (i >= ((this.c + 1) >> 1)) {
            int i3 = iM2 + size;
            Object[] objArr = this.b;
            if (iM2 < iM) {
                int i4 = size + iM;
                if (i4 <= objArr.length) {
                    q.i(objArr, i3, objArr, iM2, iM);
                } else if (i3 >= objArr.length) {
                    q.i(objArr, i3 - objArr.length, objArr, iM2, iM);
                } else {
                    int length = iM - (i4 - objArr.length);
                    q.i(objArr, 0, objArr, length, iM);
                    Object[] objArr2 = this.b;
                    q.i(objArr2, i3, objArr2, iM2, length);
                }
            } else {
                q.i(objArr, size, objArr, 0, iM);
                Object[] objArr3 = this.b;
                if (i3 >= objArr3.length) {
                    q.i(objArr3, i3 - objArr3.length, objArr3, iM2, objArr3.length);
                } else {
                    q.i(objArr3, 0, objArr3, objArr3.length - size, objArr3.length);
                    Object[] objArr4 = this.b;
                    q.i(objArr4, i3, objArr4, iM2, objArr4.length - size);
                }
            }
            d(iM2, collection);
            return true;
        }
        int i5 = this.a;
        int length2 = i5 - size;
        Object[] objArr5 = this.b;
        if (iM2 < i5) {
            q.i(objArr5, length2, objArr5, i5, objArr5.length);
            Object[] objArr6 = this.b;
            if (size >= iM2) {
                q.i(objArr6, objArr6.length - size, objArr6, 0, iM2);
            } else {
                q.i(objArr6, objArr6.length - size, objArr6, 0, size);
                Object[] objArr7 = this.b;
                q.i(objArr7, 0, objArr7, size, iM2);
            }
        } else if (length2 >= 0) {
            q.i(objArr5, length2, objArr5, i5, iM2);
        } else {
            length2 += objArr5.length;
            int i6 = iM2 - i5;
            int length3 = objArr5.length - length2;
            if (length3 >= i6) {
                q.i(objArr5, length2, objArr5, i5, iM2);
            } else {
                q.i(objArr5, length2, objArr5, i5, i5 + length3);
                Object[] objArr8 = this.b;
                q.i(objArr8, 0, objArr8, this.a + length3, iM2);
            }
        }
        this.a = length2;
        d(k(iM2 - size), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        n();
        g(this.c + 1);
        int length = this.a;
        if (length == 0) {
            Object[] objArr = this.b;
            objArr.getClass();
            length = objArr.length;
        }
        int i = length - 1;
        this.a = i;
        this.b[i] = obj;
        this.c++;
    }

    public final void addLast(Object obj) {
        n();
        g(b() + 1);
        this.b[m(b() + this.a)] = obj;
        this.c = b() + 1;
    }

    @Override // kotlin.collections.h
    public final int b() {
        return this.c;
    }

    @Override // kotlin.collections.h
    public final Object c(int i) {
        int i2 = this.c;
        if (i < 0 || i >= i2) {
            com.google.gson.internal.b.v(g1.m(i, i2, "index: ", ", size: "));
            return null;
        }
        if (i == b() - 1) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        n();
        int iM = m(this.a + i);
        Object[] objArr = this.b;
        Object obj = objArr[iM];
        int i3 = this.c >> 1;
        int i4 = this.a;
        if (i < i3) {
            if (iM >= i4) {
                q.i(objArr, i4 + 1, objArr, i4, iM);
            } else {
                q.i(objArr, 1, objArr, 0, iM);
                Object[] objArr2 = this.b;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i5 = this.a;
                q.i(objArr2, i5 + 1, objArr2, i5, objArr2.length - 1);
            }
            Object[] objArr3 = this.b;
            int i6 = this.a;
            objArr3[i6] = null;
            this.a = i(i6);
        } else {
            int iM2 = m((b() - 1) + i4);
            Object[] objArr4 = this.b;
            if (iM <= iM2) {
                q.i(objArr4, iM, objArr4, iM + 1, iM2 + 1);
            } else {
                q.i(objArr4, iM, objArr4, iM + 1, objArr4.length);
                Object[] objArr5 = this.b;
                objArr5[objArr5.length - 1] = objArr5[0];
                q.i(objArr5, 0, objArr5, 1, iM2 + 1);
            }
            this.b[iM2] = null;
        }
        this.c--;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            n();
            l(this.a, m(b() + this.a));
        }
        this.a = 0;
        this.c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(int i, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.b.length;
        while (i < length && it.hasNext()) {
            this.b[i] = it.next();
            i++;
        }
        int i2 = this.a;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.b[i3] = it.next();
        }
        this.c = collection.size() + this.c;
    }

    public final Object first() {
        if (!isEmpty()) {
            return this.b[this.a];
        }
        com.google.gson.internal.b.t("ArrayDeque is empty.");
        return null;
    }

    public final void g(int i) {
        if (i < 0) {
            l1.a("Deque is too big.");
            return;
        }
        Object[] objArr = this.b;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == d) {
            if (i < 10) {
                i = 10;
            }
            this.b = new Object[i];
            return;
        }
        int length = objArr.length;
        int i2 = length + (length >> 1);
        if (i2 - i < 0) {
            i2 = i;
        }
        if (i2 - 2147483639 > 0) {
            i2 = i > 2147483639 ? Api.BaseClientBuilder.API_PRIORITY_OTHER : 2147483639;
        }
        Object[] objArr2 = new Object[i2];
        q.i(objArr, 0, objArr2, this.a, objArr.length);
        Object[] objArr3 = this.b;
        int length2 = objArr3.length;
        int i3 = this.a;
        q.i(objArr3, length2 - i3, objArr2, 0, i3);
        this.a = 0;
        this.b = objArr2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        int iB = b();
        if (i >= 0 && i < iB) {
            return this.b[m(this.a + i)];
        }
        com.google.gson.internal.b.v(g1.m(i, iB, "index: ", ", size: "));
        return null;
    }

    public final Object h() {
        if (isEmpty()) {
            return null;
        }
        return this.b[this.a];
    }

    public final int i(int i) {
        this.b.getClass();
        if (i == r0.length - 1) {
            return 0;
        }
        return i + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i;
        int iM = m(b() + this.a);
        int length = this.a;
        if (length < iM) {
            while (length < iM) {
                if (kotlin.jvm.internal.n.d(obj, this.b[length])) {
                    i = this.a;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (isEmpty() || (length = this.a) < iM) {
            return -1;
        }
        int length2 = this.b.length;
        while (true) {
            if (length >= length2) {
                for (int i2 = 0; i2 < iM; i2++) {
                    if (kotlin.jvm.internal.n.d(obj, this.b[i2])) {
                        length = i2 + this.b.length;
                        i = this.a;
                    }
                }
                return -1;
            }
            if (kotlin.jvm.internal.n.d(obj, this.b[length])) {
                i = this.a;
                break;
            }
            length++;
        }
        return length - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return b() == 0;
    }

    public final Object j() {
        if (isEmpty()) {
            return null;
        }
        return this.b[m((size() - 1) + this.a)];
    }

    public final int k(int i) {
        return i < 0 ? i + this.b.length : i;
    }

    public final void l(int i, int i2) {
        Object[] objArr = this.b;
        if (i < i2) {
            q.n(i, i2, null, objArr);
        } else {
            q.n(i, objArr.length, null, objArr);
            q.n(0, i2, null, this.b);
        }
    }

    public final Object last() {
        if (isEmpty()) {
            com.google.gson.internal.b.t("ArrayDeque is empty.");
            return null;
        }
        return this.b[m((size() - 1) + this.a)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i;
        int iM = m(this.c + this.a);
        int i2 = this.a;
        if (i2 < iM) {
            length = iM - 1;
            if (i2 <= length) {
                while (!kotlin.jvm.internal.n.d(obj, this.b[length])) {
                    if (length != i2) {
                        length--;
                    }
                }
                i = this.a;
                return length - i;
            }
            return -1;
        }
        if (!isEmpty() && this.a >= iM) {
            while (true) {
                iM--;
                Object[] objArr = this.b;
                if (-1 >= iM) {
                    objArr.getClass();
                    length = objArr.length - 1;
                    int i3 = this.a;
                    if (i3 <= length) {
                        while (!kotlin.jvm.internal.n.d(obj, this.b[length])) {
                            if (length != i3) {
                                length--;
                            }
                        }
                        i = this.a;
                    }
                } else if (kotlin.jvm.internal.n.d(obj, objArr[iM])) {
                    length = iM + this.b.length;
                    i = this.a;
                    break;
                }
            }
            return length - i;
        }
        return -1;
    }

    public final int m(int i) {
        Object[] objArr = this.b;
        return i >= objArr.length ? i - objArr.length : i;
    }

    public final void n() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        c(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int iM;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.b.length != 0) {
            int iM2 = m(b() + this.a);
            int i = this.a;
            if (i < iM2) {
                iM = i;
                while (true) {
                    objArr = this.b;
                    if (i >= iM2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        z = true;
                    } else {
                        this.b[iM] = obj;
                        iM++;
                    }
                    i++;
                }
                q.n(iM, iM2, null, objArr);
            } else {
                int length = this.b.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.b;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        z2 = true;
                    } else {
                        this.b[i2] = obj2;
                        i2++;
                    }
                    i++;
                }
                iM = m(i2);
                for (int i3 = 0; i3 < iM2; i3++) {
                    Object[] objArr3 = this.b;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        z2 = true;
                    } else {
                        this.b[iM] = obj3;
                        iM = i(iM);
                    }
                }
                z = z2;
            }
            if (z) {
                n();
                this.c = k(iM - this.a);
            }
        }
        return z;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            com.google.gson.internal.b.t("ArrayDeque is empty.");
            return null;
        }
        n();
        Object[] objArr = this.b;
        int i = this.a;
        Object obj = objArr[i];
        objArr[i] = null;
        this.a = i(i);
        this.c = b() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            com.google.gson.internal.b.t("ArrayDeque is empty.");
            return null;
        }
        n();
        int iM = m((size() - 1) + this.a);
        Object[] objArr = this.b;
        Object obj = objArr[iM];
        objArr[iM] = null;
        this.c = b() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        c.b(i, i2, this.c);
        int i3 = i2 - i;
        if (i3 == 0) {
            return;
        }
        if (i3 == this.c) {
            clear();
            return;
        }
        if (i3 == 1) {
            c(i);
            return;
        }
        n();
        int i4 = this.c - i2;
        int i5 = this.a;
        if (i < i4) {
            int iM = m((i - 1) + i5);
            int iM2 = m(this.a + (i2 - 1));
            while (i > 0) {
                int i6 = iM + 1;
                int iMin = Math.min(i, Math.min(i6, iM2 + 1));
                Object[] objArr = this.b;
                int i7 = iM2 - iMin;
                int i8 = iM - iMin;
                q.i(objArr, i7 + 1, objArr, i8 + 1, i6);
                iM = k(i8);
                iM2 = k(i7);
                i -= iMin;
            }
            int iM3 = m(this.a + i3);
            l(this.a, iM3);
            this.a = iM3;
        } else {
            int iM4 = m(i5 + i2);
            int iM5 = m(this.a + i);
            int i9 = this.c;
            while (true) {
                i9 -= i2;
                if (i9 <= 0) {
                    break;
                }
                Object[] objArr2 = this.b;
                i2 = Math.min(i9, Math.min(objArr2.length - iM4, objArr2.length - iM5));
                Object[] objArr3 = this.b;
                int i10 = iM4 + i2;
                q.i(objArr3, iM5, objArr3, iM4, i10);
                iM4 = m(i10);
                iM5 = m(iM5 + i2);
            }
            int iM6 = m(this.c + this.a);
            l(k(iM6 - i3), iM6);
        }
        this.c -= i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int iM;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.b.length != 0) {
            int iM2 = m(b() + this.a);
            int i = this.a;
            if (i < iM2) {
                iM = i;
                while (true) {
                    objArr = this.b;
                    if (i >= iM2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        this.b[iM] = obj;
                        iM++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                q.n(iM, iM2, null, objArr);
            } else {
                int length = this.b.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.b;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        this.b[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                iM = m(i2);
                for (int i3 = 0; i3 < iM2; i3++) {
                    Object[] objArr3 = this.b;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        this.b[iM] = obj3;
                        iM = i(iM);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                n();
                this.c = k(iM - this.a);
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        int iB = b();
        if (i < 0 || i >= iB) {
            com.google.gson.internal.b.v(g1.m(i, iB, "index: ", ", size: "));
            return null;
        }
        int iM = m(this.a + i);
        Object[] objArr = this.b;
        Object obj2 = objArr[iM];
        objArr[iM] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        int i = this.c;
        if (length < i) {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), i);
            objNewInstance.getClass();
            objArr = (Object[]) objNewInstance;
        }
        int iM = m(this.c + this.a);
        int i2 = this.a;
        if (i2 < iM) {
            q.k(this.b, i2, objArr, iM, 2);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.b;
            q.i(objArr2, 0, objArr, this.a, objArr2.length);
            Object[] objArr3 = this.b;
            q.i(objArr3, objArr3.length - this.a, objArr, 0, iM);
        }
        int i3 = this.c;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    public m() {
        this.b = d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[b()]);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        n();
        g(collection.size() + b());
        d(m(b() + this.a), collection);
        return true;
    }
}

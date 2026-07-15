package androidx.collection;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v {
    public static final Object a = new Object();
    public static final long[] b = new long[0];
    public static final Object c = new Object();

    public static final void a(b1 b1Var) {
        int i = b1Var.d;
        int[] iArr = b1Var.b;
        Object[] objArr = b1Var.c;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != c) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        b1Var.a = false;
        b1Var.d = i2;
    }

    public static final int b(g gVar, Object obj, int i) {
        int i2 = gVar.c;
        if (i2 == 0) {
            return -1;
        }
        try {
            int iA = androidx.collection.internal.a.a(gVar.a, i2, i);
            if (iA < 0 || kotlin.jvm.internal.n.d(obj, gVar.b[iA])) {
                return iA;
            }
            int i3 = iA + 1;
            while (i3 < i2 && gVar.a[i3] == i) {
                if (kotlin.jvm.internal.n.d(obj, gVar.b[i3])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = iA - 1; i4 >= 0 && gVar.a[i4] == i; i4--) {
                if (kotlin.jvm.internal.n.d(obj, gVar.b[i4])) {
                    return i4;
                }
            }
            return ~i3;
        } catch (IndexOutOfBoundsException unused) {
            androidx.camera.core.internal.c.g();
            return 0;
        }
    }
}

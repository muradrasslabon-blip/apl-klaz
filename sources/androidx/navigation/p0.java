package androidx.navigation;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p0 {
    public static final e b;
    public static final e c;
    public static final d d;
    public static final d e;
    public static final e f;
    public static final d g;
    public static final d h;
    public static final e i;
    public static final d j;
    public static final d k;
    public static final e l;
    public static final d m;
    public static final d n;
    public static final e o;
    public static final d p;
    public static final d q;
    public final boolean a;

    static {
        boolean z = false;
        b = new e(z, 2);
        int i2 = 4;
        c = new e(z, i2);
        boolean z2 = true;
        d = new d(z2, i2);
        e = new d(z2, 5);
        f = new e(z, 3);
        g = new d(z2, 6);
        h = new d(z2, 7);
        i = new e(z, 1);
        j = new d(z2, 2);
        k = new d(z2, 3);
        int i3 = 0;
        l = new e(z, i3);
        m = new d(z2, i3);
        n = new d(z2, 1);
        o = new e(z2, 5);
        p = new d(z2, 8);
        q = new d(z2, 9);
    }

    public p0(boolean z) {
        this.a = z;
    }

    public abstract Object a(Bundle bundle, String str);

    public abstract String b();

    public Object c(Object obj, String str) {
        return d(str);
    }

    public abstract Object d(String str);

    public abstract void e(Bundle bundle, String str, Object obj);

    public String f(Object obj) {
        return String.valueOf(obj);
    }

    public final String toString() {
        return b();
    }
}

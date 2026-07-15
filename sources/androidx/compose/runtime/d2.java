package androidx.compose.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d2 implements androidx.compose.runtime.tooling.f, Iterable, kotlin.jvm.internal.markers.a {
    public final c2 a;
    public final int b;
    public final int c;

    public d2(c2 c2Var, int i, int i2) {
        this.a = c2Var;
        this.b = i;
        this.c = i2;
    }

    @Override // androidx.compose.runtime.tooling.f
    public final String b() {
        this.a.n(this.b);
        return null;
    }

    @Override // androidx.compose.runtime.tooling.f
    public final Object c() {
        c2 c2Var = this.a;
        int[] iArr = c2Var.a;
        int i = this.b * 5;
        if ((iArr[i + 1] & 1073741824) != 0) {
            return c2Var.c[iArr[i + 4]];
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d2)) {
            return false;
        }
        d2 d2Var = (d2) obj;
        return d2Var.b == this.b && d2Var.c == this.c && d2Var.a == this.a;
    }

    @Override // androidx.compose.runtime.tooling.f
    public final Object g() {
        c2 c2Var = this.a;
        if (c2Var.h != this.c) {
            e2.f();
        }
        b2 b2VarK = c2Var.k();
        try {
            return b2VarK.a(this.b);
        } finally {
            b2VarK.c();
        }
    }

    @Override // androidx.compose.runtime.tooling.f
    public final Iterable getData() {
        c2 c2Var = this.a;
        int i = this.b;
        c2Var.n(i);
        return new f0(c2Var, i);
    }

    @Override // androidx.compose.runtime.tooling.f
    public final Object getKey() {
        c2 c2Var = this.a;
        int[] iArr = c2Var.a;
        int i = this.b;
        int i2 = i * 5;
        if ((iArr[i2 + 1] & 536870912) == 0) {
            return Integer.valueOf(iArr[i2]);
        }
        Object obj = c2Var.c[e2.b(i, iArr)];
        obj.getClass();
        return obj;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        c2 c2Var = this.a;
        if (c2Var.h != this.c) {
            e2.f();
        }
        int i = this.b;
        c2Var.n(i);
        return new o0(c2Var, i + 1, c2Var.a[(i * 5) + 3] + i);
    }

    @Override // androidx.compose.runtime.tooling.c
    public final Iterable d() {
        return this;
    }
}

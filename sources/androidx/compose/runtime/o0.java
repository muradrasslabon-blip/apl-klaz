package androidx.compose.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class o0 implements Iterator, kotlin.jvm.internal.markers.a {
    public final c2 a;
    public final int b;
    public int c;
    public final int d;

    public o0(c2 c2Var, int i, int i2) {
        this.a = c2Var;
        this.b = i2;
        this.c = i;
        this.d = c2Var.h;
        if (c2Var.g) {
            e2.f();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c < this.b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        c2 c2Var = this.a;
        int i = c2Var.h;
        int i2 = this.d;
        if (i != i2) {
            e2.f();
        }
        int i3 = this.c;
        this.c = c2Var.a[(i3 * 5) + 3] + i3;
        return new d2(c2Var, i3, i2);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

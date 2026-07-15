package androidx.compose.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class f0 implements Iterable, Iterator, kotlin.jvm.internal.markers.a {
    public final c2 a;
    public final int b;
    public int c;

    public f0(c2 c2Var, int i) {
        this.a = c2Var;
        int[] iArr = c2Var.a;
        int i2 = iArr[(i * 5) + 4];
        int i3 = i + 1;
        this.b = i3 < c2Var.b ? iArr[(i3 * 5) + 4] : c2Var.d;
        this.c = i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c < this.b;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000e  */
    @Override // java.util.Iterator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object next() {
        /*
            r3 = this;
            int r0 = r3.c
            if (r0 < 0) goto Le
            androidx.compose.runtime.c2 r1 = r3.a
            java.lang.Object[] r1 = r1.c
            int r2 = r1.length
            if (r0 >= r2) goto Le
            r1 = r1[r0]
            goto Lf
        Le:
            r1 = 0
        Lf:
            int r0 = r0 + 1
            r3.c = r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.f0.next():java.lang.Object");
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this;
    }
}

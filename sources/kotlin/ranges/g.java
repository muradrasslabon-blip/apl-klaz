package kotlin.ranges;

import java.util.Iterator;
import kotlin.v;
import retrofit2.q0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g implements Iterator, kotlin.jvm.internal.markers.a {
    public final int a;
    public boolean b;
    public final int c;
    public int d;

    public g(int i, int i2, int i3) {
        this.a = i2;
        boolean z = false;
        if (i3 <= 0 ? Integer.compare(i ^ Integer.MIN_VALUE, Integer.MIN_VALUE ^ i2) >= 0 : Integer.compare(i ^ Integer.MIN_VALUE, Integer.MIN_VALUE ^ i2) <= 0) {
            z = true;
        }
        this.b = z;
        this.c = i3;
        this.d = z ? i : i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.d;
        if (i != this.a) {
            this.d = this.c + i;
        } else {
            if (!this.b) {
                q0.a();
                return null;
            }
            this.b = false;
        }
        return new v(i);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

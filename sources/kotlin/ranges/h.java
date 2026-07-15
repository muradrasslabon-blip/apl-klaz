package kotlin.ranges;

import java.util.Iterator;
import kotlin.v;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h implements Iterable, kotlin.jvm.internal.markers.a {
    public static final h d = new h(-1, 0);
    public final int a;
    public final int b;
    public final int c;

    public h(int i, int i2) {
        this.a = i;
        if (Integer.compare(i ^ Integer.MIN_VALUE, Integer.MIN_VALUE ^ i2) < 0) {
            long j = ((long) 1) & 4294967295L;
            int i3 = (int) ((((long) i2) & 4294967295L) % j);
            int i4 = (int) ((((long) i) & 4294967295L) % j);
            int iCompare = Integer.compare(i3 ^ Integer.MIN_VALUE, Integer.MIN_VALUE ^ i4);
            int i5 = i3 - i4;
            i2 -= iCompare < 0 ? i5 + 1 : i5;
        }
        this.b = i2;
        this.c = 1;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        if (isEmpty() && ((h) obj).isEmpty()) {
            return true;
        }
        h hVar = (h) obj;
        return this.a == hVar.a && this.b == hVar.b;
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.a * 31) + this.b;
    }

    public final boolean isEmpty() {
        return Integer.compare(this.a ^ Integer.MIN_VALUE, this.b ^ Integer.MIN_VALUE) > 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new g(this.a, this.b, this.c);
    }

    public final String toString() {
        return ((Object) v.a(this.a)) + ".." + ((Object) v.a(this.b));
    }
}

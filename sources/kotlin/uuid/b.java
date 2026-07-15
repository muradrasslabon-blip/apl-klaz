package kotlin.uuid;

import java.io.Serializable;
import kotlin.text.w;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements Comparable, Serializable {
    public static final b c = new b(0, 0);
    public final long a;
    public final long b;

    public b(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        b bVar = (b) obj;
        bVar.getClass();
        long j = bVar.a;
        long j2 = this.a;
        if (j2 != j) {
            return Long.compare(j2 ^ Long.MIN_VALUE, j ^ Long.MIN_VALUE);
        }
        return Long.compare(this.b ^ Long.MIN_VALUE, bVar.b ^ Long.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a == bVar.a && this.b == bVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.a ^ this.b);
    }

    public final String toString() {
        byte[] bArr = new byte[36];
        io.reactivex.rxjava3.internal.util.b.d(this.a, bArr, 0, 0, 4);
        bArr[8] = 45;
        io.reactivex.rxjava3.internal.util.b.d(this.a, bArr, 9, 4, 6);
        bArr[13] = 45;
        io.reactivex.rxjava3.internal.util.b.d(this.a, bArr, 14, 6, 8);
        bArr[18] = 45;
        io.reactivex.rxjava3.internal.util.b.d(this.b, bArr, 19, 0, 2);
        bArr[23] = 45;
        io.reactivex.rxjava3.internal.util.b.d(this.b, bArr, 24, 2, 8);
        return w.p(bArr);
    }
}

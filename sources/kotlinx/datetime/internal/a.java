package kotlinx.datetime.internal;

import androidx.appcompat.app.s;
import kotlin.jvm.internal.n;
import kotlin.text.x;
import okhttp3.internal.f;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements Comparable {
    public final int a;
    public final int b;

    public a(int i, int i2) {
        this.a = i;
        this.b = i2;
        if (i2 >= 0) {
            return;
        }
        f.o(s.l(i2, "Digits must be non-negative, but was "));
        throw null;
    }

    public final int a(int i) {
        int i2 = this.a;
        int i3 = this.b;
        if (i == i3) {
            return i2;
        }
        int[] iArr = b.a;
        return i > i3 ? i2 * iArr[i - i3] : i2 / iArr[i3 - i];
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        a aVar = (a) obj;
        aVar.getClass();
        int iMax = Math.max(this.b, aVar.b);
        return n.e(a(iMax), aVar.a(iMax));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        int iMax = Math.max(this.b, aVar.b);
        return n.e(a(iMax), aVar.a(iMax)) == 0;
    }

    public final int hashCode() {
        throw new UnsupportedOperationException("DecimalFraction is not supposed to be used as a hash key");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int i = b.a[this.b];
        int i2 = this.a;
        sb.append(i2 / i);
        sb.append('.');
        sb.append(x.S(String.valueOf((i2 % i) + i), "1"));
        return sb.toString();
    }
}

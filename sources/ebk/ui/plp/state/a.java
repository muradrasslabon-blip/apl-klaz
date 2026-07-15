package ebk.ui.plp.state;

import androidx.camera.camera2.pipe.g1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    public final int a;
    public final int b;
    public final boolean c;
    public final boolean d;

    public /* synthetic */ a(int i, int i2, int i3) {
        this(i, i2, (i3 & 4) == 0, false);
    }

    public static a a(a aVar, boolean z, int i) {
        int i2 = aVar.a;
        int i3 = aVar.b;
        if ((i & 4) != 0) {
            z = aVar.c;
        }
        return new a(i2, i3, z, (i & 8) != 0 ? aVar.d : true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + androidx.appcompat.app.s.e(androidx.appcompat.app.s.c(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c);
    }

    public final String toString() {
        return com.google.android.exoplayer2.metadata.icy.b.p(g1.u("BookingStepIndicator(indicator=", this.a, ", label=", this.b, ", isActivated="), this.c, ", isCompleted=", this.d, ")");
    }

    public a(int i, int i2, boolean z, boolean z2) {
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = z2;
    }
}

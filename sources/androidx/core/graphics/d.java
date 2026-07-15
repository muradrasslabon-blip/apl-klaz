package androidx.core.graphics;

import android.graphics.Insets;
import androidx.appcompat.app.s;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static final d e = new d(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public d(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static d a(d dVar, d dVar2) {
        return c(Math.max(dVar.a, dVar2.a), Math.max(dVar.b, dVar2.b), Math.max(dVar.c, dVar2.c), Math.max(dVar.d, dVar2.d));
    }

    public static d b(d dVar, d dVar2) {
        return c(Math.min(dVar.a, dVar2.a), Math.min(dVar.b, dVar2.b), Math.min(dVar.c, dVar2.c), Math.min(dVar.d, dVar2.d));
    }

    public static d c(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? e : new d(i, i2, i3, i4);
    }

    public static d d(Insets insets) {
        return c(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets e() {
        return androidx.compose.ui.platform.coreshims.b.A(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return this.d == dVar.d && this.a == dVar.a && this.c == dVar.c && this.b == dVar.b;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Insets{left=");
        sb.append(this.a);
        sb.append(", top=");
        sb.append(this.b);
        sb.append(", right=");
        sb.append(this.c);
        sb.append(", bottom=");
        return s.u(sb, this.d, '}');
    }
}

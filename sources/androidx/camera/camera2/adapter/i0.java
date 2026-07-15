package androidx.camera.camera2.adapter;

import android.util.Range;
import android.util.Rational;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class i0 {
    public final boolean a;
    public final int b;
    public final Range c;
    public final Rational d;

    public i0(boolean z, int i, Range range, Rational rational) {
        range.getClass();
        rational.getClass();
        this.a = z;
        this.b = i;
        this.c = range;
        this.d = rational;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return this.a == i0Var.a && this.b == i0Var.b && kotlin.jvm.internal.n.d(this.c, i0Var.c) && kotlin.jvm.internal.n.d(this.d, i0Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + androidx.appcompat.app.s.c(this.b, Boolean.hashCode(this.a) * 31, 31)) * 31);
    }

    public final String toString() {
        return "EvCompValue(supported=" + this.a + ", index=" + this.b + ", range=" + this.c + ", step=" + this.d + ')';
    }
}

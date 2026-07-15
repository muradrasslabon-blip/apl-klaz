package androidx.compose.foundation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class y {
    public final float a;
    public final androidx.compose.ui.graphics.v0 b;

    public y(float f, androidx.compose.ui.graphics.v0 v0Var) {
        this.a = f;
        this.b = v0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return androidx.compose.ui.unit.f.b(this.a, yVar.a) && this.b.equals(yVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "BorderStroke(width=" + ((Object) androidx.compose.ui.unit.f.c(this.a)) + ", brush=" + this.b + ')';
    }
}

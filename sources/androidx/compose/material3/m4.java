package androidx.compose.material3;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class m4 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public m4(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof m4)) {
            return false;
        }
        m4 m4Var = (m4) obj;
        if (androidx.compose.ui.unit.f.b(this.a, m4Var.a) && androidx.compose.ui.unit.f.b(this.b, m4Var.b) && androidx.compose.ui.unit.f.b(this.c, m4Var.c)) {
            return androidx.compose.ui.unit.f.b(this.d, m4Var.d);
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + androidx.appcompat.app.s.b(this.c, androidx.appcompat.app.s.b(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }
}

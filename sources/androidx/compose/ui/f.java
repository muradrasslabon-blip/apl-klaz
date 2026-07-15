package androidx.compose.ui;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements d {
    public final float a;

    public f(float f) {
        this.a = f;
    }

    @Override // androidx.compose.ui.d
    public final int a(int i, int i2, androidx.compose.ui.unit.m mVar) {
        return Math.round((1.0f + this.a) * ((i2 - i) / 2.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && Float.compare(this.a, ((f) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return androidx.appcompat.app.s.t(new StringBuilder("Horizontal(bias="), this.a, ')');
    }
}

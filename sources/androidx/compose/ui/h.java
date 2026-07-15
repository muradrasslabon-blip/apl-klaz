package androidx.compose.ui;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements d {
    public final float a;

    public h(float f) {
        this.a = f;
    }

    @Override // androidx.compose.ui.d
    public final int a(int i, int i2, androidx.compose.ui.unit.m mVar) {
        float f = (i2 - i) / 2.0f;
        androidx.compose.ui.unit.m mVar2 = androidx.compose.ui.unit.m.Ltr;
        float f2 = this.a;
        if (mVar != mVar2) {
            f2 *= -1.0f;
        }
        return Math.round((1.0f + f2) * f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && Float.compare(this.a, ((h) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return androidx.appcompat.app.s.t(new StringBuilder("Horizontal(bias="), this.a, ')');
    }
}

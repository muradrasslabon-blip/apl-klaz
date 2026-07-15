package androidx.camera.camera2.adapter;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d1 {
    public final float a;
    public final float b;
    public final float c;

    public d1(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final float a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d1)) {
            return false;
        }
        d1 d1Var = (d1) obj;
        return Float.compare(this.a, d1Var.a) == 0 && Float.compare(this.b, d1Var.b) == 0 && Float.compare(this.c, d1Var.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + androidx.appcompat.app.s.b(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ZoomValue(zoomRatio=");
        sb.append(this.a);
        sb.append(", minZoomRatio=");
        sb.append(this.b);
        sb.append(", maxZoomRatio=");
        return androidx.appcompat.app.s.t(sb, this.c, ')');
    }
}

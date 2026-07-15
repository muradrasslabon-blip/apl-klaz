package androidx.compose.ui.graphics.vector;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class i extends b0 {
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final boolean g;
    public final float h;
    public final float i;

    public i(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
        super(3);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = z;
        this.g = z2;
        this.h = f4;
        this.i = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Float.compare(this.c, iVar.c) == 0 && Float.compare(this.d, iVar.d) == 0 && Float.compare(this.e, iVar.e) == 0 && this.f == iVar.f && this.g == iVar.g && Float.compare(this.h, iVar.h) == 0 && Float.compare(this.i, iVar.i) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.i) + androidx.appcompat.app.s.b(this.h, androidx.appcompat.app.s.e(androidx.appcompat.app.s.e(androidx.appcompat.app.s.b(this.e, androidx.appcompat.app.s.b(this.d, Float.hashCode(this.c) * 31, 31), 31), 31, this.f), 31, this.g), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ArcTo(horizontalEllipseRadius=");
        sb.append(this.c);
        sb.append(", verticalEllipseRadius=");
        sb.append(this.d);
        sb.append(", theta=");
        sb.append(this.e);
        sb.append(", isMoreThanHalf=");
        sb.append(this.f);
        sb.append(", isPositiveArc=");
        sb.append(this.g);
        sb.append(", arcStartX=");
        sb.append(this.h);
        sb.append(", arcStartY=");
        return androidx.appcompat.app.s.t(sb, this.i, ')');
    }
}

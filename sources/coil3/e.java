package coil3;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements k {
    public final Drawable a;

    public e(Drawable drawable) {
        this.a = drawable;
    }

    @Override // coil3.k
    public final long a() {
        Drawable drawable = this.a;
        long jB = ((long) coil3.util.n.b(drawable)) * 4 * ((long) coil3.util.n.a(drawable));
        if (jB < 0) {
            return 0L;
        }
        return jB;
    }

    @Override // coil3.k
    public final boolean b() {
        return false;
    }

    @Override // coil3.k
    public final void c(Canvas canvas) {
        this.a.draw(canvas);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && kotlin.jvm.internal.n.d(this.a, ((e) obj).a);
    }

    @Override // coil3.k
    public final int getHeight() {
        return coil3.util.n.a(this.a);
    }

    @Override // coil3.k
    public final int getWidth() {
        return coil3.util.n.b(this.a);
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "DrawableImage(drawable=" + this.a + ", shareable=false)";
    }
}

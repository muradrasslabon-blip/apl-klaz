package coil3;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.appcompat.app.c0;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements k {
    public final Bitmap a;

    public a(Bitmap bitmap) {
        this.a = bitmap;
    }

    @Override // coil3.k
    public final long a() {
        return c0.m(this.a);
    }

    @Override // coil3.k
    public final boolean b() {
        return true;
    }

    @Override // coil3.k
    public final void c(Canvas canvas) {
        canvas.drawBitmap(this.a, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, (Paint) null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && kotlin.jvm.internal.n.d(this.a, ((a) obj).a);
    }

    @Override // coil3.k
    public final int getHeight() {
        return this.a.getHeight();
    }

    @Override // coil3.k
    public final int getWidth() {
        return this.a.getWidth();
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "BitmapImage(bitmap=" + this.a + ", shareable=true)";
    }
}

package androidx.camera.camera2.pipe.media;

import android.media.Image;
import android.os.Build;
import androidx.camera.camera2.pipe.compat.x;
import androidx.camera.camera2.pipe.o1;
import kotlin.jvm.internal.k0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements f {
    public final Image a;
    public final int b;
    public final int c;
    public final int d;
    public final long e;

    public a(Image image) {
        this.a = image;
        this.b = image.getFormat();
        this.c = image.getWidth();
        this.d = image.getHeight();
        this.e = image.getTimestamp();
    }

    @Override // androidx.camera.camera2.pipe.r1
    public final Object H(kotlin.jvm.internal.f fVar) {
        boolean zEquals = fVar.equals(k0.a(Image.class));
        Image image = this.a;
        if (zEquals) {
            return image;
        }
        if (Build.VERSION.SDK_INT > 27) {
            return x.l(image, fVar);
        }
        return null;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    public final String toString() {
        return "Image-" + o1.a(this.b) + "-w" + this.c + 'h' + this.d + "-t" + this.e;
    }
}

package androidx.camera.camera2.pipe.compat;

import android.media.ImageWriter;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class y {
    public static final ImageWriter a(int i, Surface surface) {
        ImageWriter imageWriterNewInstance = ImageWriter.newInstance(surface, 1, i);
        imageWriterNewInstance.getClass();
        return imageWriterNewInstance;
    }
}

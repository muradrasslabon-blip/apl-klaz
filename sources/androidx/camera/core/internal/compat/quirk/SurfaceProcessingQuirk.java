package androidx.camera.core.internal.compat.quirk;

import androidx.camera.core.impl.b2;
import androidx.camera.core.impl.y1;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public interface SurfaceProcessingQuirk extends y1 {
    static boolean c(b2 b2Var) {
        Iterator it = b2Var.c(SurfaceProcessingQuirk.class).iterator();
        while (it.hasNext()) {
            if (((SurfaceProcessingQuirk) it.next()).b()) {
                return true;
            }
        }
        return false;
    }

    default boolean b() {
        return true;
    }
}

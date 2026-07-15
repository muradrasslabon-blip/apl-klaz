package androidx.camera.video.internal.workaround;

import androidx.camera.core.impl.b2;
import androidx.camera.core.impl.d1;
import androidx.camera.core.impl.e1;
import androidx.camera.core.impl.g0;
import androidx.camera.core.internal.compat.quirk.SurfaceProcessingQuirk;
import androidx.camera.video.internal.compat.quirk.VideoQualityQuirk;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements d1 {
    public static final HashMap f;
    public final d1 c;
    public final g0 d;
    public final b2 e;

    static {
        HashMap map = new HashMap();
        f = map;
        map.put(1, androidx.camera.video.d.j);
        map.put(8, androidx.camera.video.d.h);
        map.put(6, androidx.camera.video.d.g);
        map.put(5, androidx.camera.video.d.f);
        map.put(4, androidx.camera.video.d.e);
        map.put(0, androidx.camera.video.d.i);
    }

    public c(d1 d1Var, g0 g0Var, b2 b2Var) {
        this.c = d1Var;
        this.d = g0Var;
        this.e = b2Var;
    }

    @Override // androidx.camera.core.impl.d1
    public final boolean a(int i) {
        if (!this.c.a(i)) {
            return false;
        }
        androidx.camera.video.d dVar = (androidx.camera.video.d) f.get(Integer.valueOf(i));
        if (dVar == null) {
            return true;
        }
        for (VideoQualityQuirk videoQualityQuirk : this.e.c(VideoQualityQuirk.class)) {
            if (videoQualityQuirk != null && videoQualityQuirk.d(this.d, dVar) && (!(videoQualityQuirk instanceof SurfaceProcessingQuirk) || !((SurfaceProcessingQuirk) videoQualityQuirk).b())) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.camera.core.impl.d1
    public final e1 b(int i) {
        if (a(i)) {
            return this.c.b(i);
        }
        return null;
    }
}

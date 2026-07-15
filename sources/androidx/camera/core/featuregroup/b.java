package androidx.camera.core.featuregroup;

import androidx.camera.camera2.adapter.l0;
import androidx.camera.core.featuregroup.impl.feature.c;
import androidx.camera.core.featuregroup.impl.feature.d;
import androidx.camera.core.featuregroup.impl.feature.f;
import androidx.camera.core.impl.g0;
import kotlin.r;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    static {
        new androidx.camera.core.featuregroup.impl.feature.a();
        new c();
        new f(androidx.camera.core.impl.stabilization.b.PREVIEW);
        new d();
    }

    public b() {
        new r(new l0(this, 10));
    }

    public abstract androidx.camera.core.featuregroup.impl.feature.b a();

    public boolean b(g0 g0Var, com.iab.omid.library.amazon.walking.c cVar) {
        return true;
    }
}

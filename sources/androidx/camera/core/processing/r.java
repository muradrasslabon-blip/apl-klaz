package androidx.camera.core.processing;

import androidx.camera.core.impl.utils.t;
import androidx.camera.video.f0;
import androidx.core.util.Consumer;
import java.util.Map;
import java.util.Objects;
import kotlinx.coroutines.channels.u;
import kotlinx.coroutines.channels.v;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements Consumer {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // androidx.core.util.Consumer
    public final void accept(Object obj) {
        int i = this.a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                androidx.camera.core.j jVar = (androidx.camera.core.j) obj;
                for (Map.Entry entry : ((Map) obj2).entrySet()) {
                    int i2 = jVar.b - ((androidx.camera.core.processing.util.c) entry.getKey()).f;
                    if (((androidx.camera.core.processing.util.c) entry.getKey()).g) {
                        i2 = -i2;
                    }
                    int iK = t.k(i2);
                    o oVar = (o) entry.getValue();
                    oVar.getClass();
                    com.adyen.checkout.components.core.internal.util.a.X(new m(iK, -1, 0, oVar));
                }
                break;
            case 1:
                androidx.camera.camera2.pipe.config.c cVar = (androidx.camera.camera2.pipe.config.c) obj2;
                Objects.toString(((androidx.camera.core.i) obj).b);
                androidx.camera.core.c.t("VideoEncoderSession");
                cVar.f = null;
                ((androidx.concurrent.futures.i) cVar.l).b((androidx.camera.video.internal.encoder.r) cVar.e);
                cVar.d();
                break;
            case 2:
                f0 f0Var = (f0) obj2;
                androidx.camera.core.c.t("SurfaceViewImpl");
                if (f0Var != null) {
                    f0Var.c();
                }
                break;
            case 3:
                ((androidx.concurrent.futures.i) obj2).b((androidx.camera.core.i) obj);
                break;
            default:
                ((u) ((v) obj2)).c((androidx.window.layout.h) obj);
                break;
        }
    }
}

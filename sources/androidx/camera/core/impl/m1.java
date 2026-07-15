package androidx.camera.core.impl;

import android.view.Surface;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public interface m1 {
    androidx.camera.core.w0 a();

    int b();

    void close();

    void d();

    int g();

    int getHeight();

    Surface getSurface();

    int getWidth();

    void h(l1 l1Var, Executor executor);

    androidx.camera.core.w0 k();
}

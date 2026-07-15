package androidx.camera.view;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.util.Size;
import android.view.Display;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.camera.core.t1;
import androidx.camera.video.f0;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p {
    public Size a;
    public final FrameLayout b;
    public final j c;
    public boolean d = false;

    public p(FrameLayout frameLayout, j jVar) {
        this.b = frameLayout;
        this.c = jVar;
    }

    public abstract View a();

    public abstract Bitmap b();

    public abstract void c();

    public abstract void d();

    public abstract void e(t1 t1Var, f0 f0Var);

    public final void f() {
        View viewA = a();
        if (viewA == null || !this.d) {
            return;
        }
        FrameLayout frameLayout = this.b;
        Size size = new Size(frameLayout.getWidth(), frameLayout.getHeight());
        int layoutDirection = frameLayout.getLayoutDirection();
        j jVar = this.c;
        jVar.getClass();
        if (size.getHeight() == 0 || size.getWidth() == 0) {
            androidx.camera.core.c.W("PreviewTransform", "Transform not applied due to PreviewView size: " + size);
            return;
        }
        if (jVar.f()) {
            if (viewA instanceof TextureView) {
                ((TextureView) viewA).setTransform(jVar.d());
            } else {
                Display display = viewA.getDisplay();
                boolean z = false;
                boolean z2 = (!jVar.g || display == null || display.getRotation() == jVar.e) ? false : true;
                boolean z3 = jVar.g;
                if (!z3) {
                    if ((!z3 ? jVar.c : -coil3.network.g.Y(jVar.e)) != 0) {
                        z = true;
                    }
                }
                if (z2 || z) {
                    androidx.camera.core.c.u("PreviewTransform", "Custom rotation not supported with SurfaceView/PERFORMANCE mode.");
                }
            }
            RectF rectFE = jVar.e(layoutDirection, size);
            viewA.setPivotX(BitmapDescriptorFactory.HUE_RED);
            viewA.setPivotY(BitmapDescriptorFactory.HUE_RED);
            viewA.setScaleX(rectFE.width() / jVar.a.getWidth());
            viewA.setScaleY(rectFE.height() / jVar.a.getHeight());
            viewA.setTranslationX(rectFE.left - viewA.getLeft());
            viewA.setTranslationY(rectFE.top - viewA.getTop());
        }
    }

    public abstract void g(Executor executor);

    public abstract ListenableFuture h();
}

package androidx.compose.ui.graphics;

import android.graphics.PathMeasure;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class l {
    public final PathMeasure a;

    public l(PathMeasure pathMeasure) {
        this.a = pathMeasure;
    }

    public final void a(float f, float f2, j jVar) {
        if (!(jVar instanceof j)) {
            UjDApXYJO.a.i("Unable to obtain android.graphics.Path");
        } else {
            this.a.getSegment(f, f2, jVar.a, true);
        }
    }
}

package androidx.compose.ui.draganddrop;

import android.graphics.Canvas;
import android.graphics.Point;
import android.view.View;
import androidx.compose.ui.graphics.u;
import androidx.compose.ui.unit.m;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c extends View.DragShadowBuilder {
    public final androidx.compose.ui.unit.d a;
    public final long b;
    public final Function1 c;

    public c(androidx.compose.ui.unit.d dVar, long j, Function1 function1) {
        this.a = dVar;
        this.b = j;
        this.c = function1;
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onDrawShadow(Canvas canvas) {
        androidx.compose.ui.graphics.drawscope.b bVar = new androidx.compose.ui.graphics.drawscope.b();
        m mVar = m.Ltr;
        Canvas canvas2 = androidx.compose.ui.graphics.d.a;
        androidx.compose.ui.graphics.c cVar = new androidx.compose.ui.graphics.c();
        cVar.a = canvas;
        androidx.compose.ui.graphics.drawscope.a aVar = bVar.a;
        androidx.compose.ui.unit.c cVar2 = aVar.a;
        m mVar2 = aVar.b;
        u uVar = aVar.c;
        long j = aVar.d;
        aVar.a = this.a;
        aVar.b = mVar;
        aVar.c = cVar;
        aVar.d = this.b;
        cVar.n();
        this.c.invoke(bVar);
        cVar.g();
        aVar.a = cVar2;
        aVar.b = mVar2;
        aVar.c = uVar;
        aVar.d = j;
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onProvideShadowMetrics(Point point, Point point2) {
        long j = this.b;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        androidx.compose.ui.unit.d dVar = this.a;
        point.set(dVar.X(fIntBitsToFloat / dVar.c()), dVar.X(Float.intBitsToFloat((int) (j & 4294967295L)) / dVar.c()));
        point2.set(point.x / 2, point.y / 2);
    }
}

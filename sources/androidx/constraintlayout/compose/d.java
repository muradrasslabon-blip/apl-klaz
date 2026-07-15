package androidx.constraintlayout.compose;

import com.amazon.device.ads.DtbConstants;
import com.confiant.android.sdk.h5;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import kotlin.jvm.internal.k0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static final /* synthetic */ kotlin.reflect.i[] j;
    public final Object a;
    public final androidx.constraintlayout.core.parser.g b;
    public final ebk.ui.vip.usecases.j d;
    public final h5 e;
    public final ebk.ui.vip.usecases.j f;
    public final h5 g;
    public final e c = new e("parent");
    public final c h = new c(this, new n("wrap"));
    public final c i = new c(this, new n("wrap"));

    static {
        kotlin.jvm.internal.t tVar = new kotlin.jvm.internal.t(d.class, DtbConstants.AMZN_CREATIVE_WIDTH_KEY, "getWidth()Landroidx/constraintlayout/compose/Dimension;", 0);
        k0.a.getClass();
        j = new kotlin.reflect.i[]{tVar, new kotlin.jvm.internal.t(d.class, DtbConstants.AMZN_CREATIVE_HEIGHT_KEY, "getHeight()Landroidx/constraintlayout/compose/Dimension;", 0), new kotlin.jvm.internal.t(d.class, "visibility", "getVisibility()Landroidx/constraintlayout/compose/Visibility;", 0), new kotlin.jvm.internal.t(d.class, "scaleX", "getScaleX()F", 0), new kotlin.jvm.internal.t(d.class, "scaleY", "getScaleY()F", 0), new kotlin.jvm.internal.t(d.class, "rotationX", "getRotationX()F", 0), new kotlin.jvm.internal.t(d.class, "rotationY", "getRotationY()F", 0), new kotlin.jvm.internal.t(d.class, "rotationZ", "getRotationZ()F", 0), new kotlin.jvm.internal.t(d.class, "translationX", "getTranslationX-D9Ej5fM()F", 0), new kotlin.jvm.internal.t(d.class, "translationY", "getTranslationY-D9Ej5fM()F", 0), new kotlin.jvm.internal.t(d.class, "translationZ", "getTranslationZ-D9Ej5fM()F", 0), new kotlin.jvm.internal.t(d.class, "pivotX", "getPivotX()F", 0), new kotlin.jvm.internal.t(d.class, "pivotY", "getPivotY()F", 0), new kotlin.jvm.internal.t(d.class, "horizontalChainWeight", "getHorizontalChainWeight()F", 0), new kotlin.jvm.internal.t(d.class, "verticalChainWeight", "getVerticalChainWeight()F", 0)};
    }

    public d(Object obj, androidx.constraintlayout.core.parser.g gVar) {
        this.a = obj;
        this.b = gVar;
        this.d = new ebk.ui.vip.usecases.j(-2, gVar);
        this.e = new h5(0, gVar);
        this.f = new ebk.ui.vip.usecases.j(-1, gVar);
        this.g = new h5(1, gVar);
    }

    public static void a(d dVar, e eVar) {
        dVar.getClass();
        g gVar = eVar.d;
        g gVar2 = eVar.f;
        dVar.d.t(gVar, BitmapDescriptorFactory.HUE_RED);
        dVar.f.t(gVar2, BitmapDescriptorFactory.HUE_RED);
        dVar.b.x("hRtlBias", new androidx.constraintlayout.core.parser.e(0.5f));
    }

    public static void b(d dVar, e eVar) {
        dVar.getClass();
        f fVar = eVar.e;
        f fVar2 = eVar.g;
        dVar.e.x(fVar, BitmapDescriptorFactory.HUE_RED);
        dVar.g.x(fVar2, BitmapDescriptorFactory.HUE_RED);
        dVar.b.x("vBias", new androidx.constraintlayout.core.parser.e(0.5f));
    }

    public final void c(n nVar) {
        this.h.G0(this, j[0], nVar);
    }
}

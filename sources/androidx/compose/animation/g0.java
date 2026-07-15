package androidx.compose.animation;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class g0 extends kotlin.jvm.internal.p implements Function1 {
    public final /* synthetic */ int b;
    public final /* synthetic */ androidx.compose.ui.layout.s1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g0(androidx.compose.ui.layout.s1 s1Var, int i) {
        super(1);
        this.b = i;
        this.c = s1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.b;
        kotlin.c0 c0Var = kotlin.c0.a;
        androidx.compose.ui.layout.s1 s1Var = this.c;
        switch (i) {
            case 0:
                ((androidx.compose.ui.layout.r1) obj).g(s1Var, 0, 0, BitmapDescriptorFactory.HUE_RED);
                break;
            case 1:
                ((androidx.compose.ui.layout.r1) obj).g(s1Var, 0, 0, BitmapDescriptorFactory.HUE_RED);
                break;
            case 2:
                ((androidx.compose.ui.layout.r1) obj).g(s1Var, 0, 0, BitmapDescriptorFactory.HUE_RED);
                break;
            case 3:
                androidx.compose.ui.layout.r1.j((androidx.compose.ui.layout.r1) obj, s1Var, 0, 0);
                break;
            case 4:
                androidx.compose.ui.layout.r1.k((androidx.compose.ui.layout.r1) obj, s1Var, 0, 0);
                break;
            case 5:
                ((androidx.compose.ui.layout.r1) obj).g(s1Var, 0, 0, BitmapDescriptorFactory.HUE_RED);
                break;
            case 6:
                androidx.compose.ui.layout.r1.j((androidx.compose.ui.layout.r1) obj, s1Var, 0, 0);
                break;
            default:
                androidx.compose.ui.layout.r1 r1Var = (androidx.compose.ui.layout.r1) obj;
                r1Var.getClass();
                androidx.compose.ui.layout.r1.j(r1Var, s1Var, 0, 0);
                break;
        }
        return c0Var;
    }
}

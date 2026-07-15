package androidx.compose.foundation.layout;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ androidx.compose.ui.layout.s1 b;

    public /* synthetic */ m(androidx.compose.ui.layout.s1 s1Var, int i) {
        this.a = i;
        this.b = s1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        kotlin.c0 c0Var = kotlin.c0.a;
        androidx.compose.ui.layout.s1 s1Var = this.b;
        androidx.compose.ui.layout.r1 r1Var = (androidx.compose.ui.layout.r1) obj;
        switch (i) {
            case 0:
                androidx.compose.ui.layout.r1.j(r1Var, s1Var, 0, 0);
                break;
            case 1:
                androidx.compose.ui.layout.r1.j(r1Var, s1Var, 0, 0);
                break;
            case 2:
                androidx.compose.ui.layout.r1.j(r1Var, s1Var, 0, 0);
                break;
            case 3:
                if (r1Var.d() == androidx.compose.ui.unit.m.Ltr || r1Var.e() == 0) {
                    androidx.compose.ui.layout.r1.a(r1Var, s1Var);
                    s1Var.d0(androidx.compose.ui.unit.j.d(0L, s1Var.e), BitmapDescriptorFactory.HUE_RED, null);
                } else {
                    long jE = ((long) (r1Var.e() - s1Var.a)) << 32;
                    androidx.compose.ui.layout.r1.a(r1Var, s1Var);
                    s1Var.d0(androidx.compose.ui.unit.j.d(jE, s1Var.e), BitmapDescriptorFactory.HUE_RED, null);
                }
                break;
            case 4:
                androidx.compose.ui.layout.r1.j(r1Var, s1Var, 0, 0);
                break;
            case 5:
                androidx.compose.ui.layout.r1.j(r1Var, s1Var, 0, 0);
                break;
            case 6:
                r1Var.g(s1Var, 0, 0, BitmapDescriptorFactory.HUE_RED);
                break;
            case 7:
                r1Var.g(s1Var, 0, 0, BitmapDescriptorFactory.HUE_RED);
                break;
            case 8:
                androidx.compose.ui.layout.r1.j(r1Var, s1Var, 0, 0);
                break;
            case 9:
                r1Var.g(s1Var, 0, 0, BitmapDescriptorFactory.HUE_RED);
                break;
            case 10:
                r1Var.g(s1Var, 0, 0, BitmapDescriptorFactory.HUE_RED);
                break;
            case 11:
                r1Var.g(s1Var, 0, 0, BitmapDescriptorFactory.HUE_RED);
                break;
            case 12:
                r1Var.g(s1Var, 0, 0, BitmapDescriptorFactory.HUE_RED);
                break;
            case 13:
                r1Var.g(s1Var, 0, 0, BitmapDescriptorFactory.HUE_RED);
                break;
            case 14:
                r1Var.g(s1Var, 0, 0, BitmapDescriptorFactory.HUE_RED);
                break;
            case 15:
                r1Var.g(s1Var, 0, 0, BitmapDescriptorFactory.HUE_RED);
                break;
            case 16:
                r1Var.g(s1Var, 0, 0, BitmapDescriptorFactory.HUE_RED);
                break;
            case 17:
                androidx.compose.ui.layout.r1.j(r1Var, s1Var, 0, 0);
                break;
            case 18:
                r1Var.getClass();
                r1Var.g(s1Var, 0, 0, BitmapDescriptorFactory.HUE_RED);
                break;
            case 19:
                r1Var.getClass();
                r1Var.g(s1Var, 0, 0, BitmapDescriptorFactory.HUE_RED);
                break;
            case 20:
                r1Var.getClass();
                r1Var.g(s1Var, 0, 0, BitmapDescriptorFactory.HUE_RED);
                break;
            default:
                r1Var.getClass();
                r1Var.g(s1Var, 0, 0, BitmapDescriptorFactory.HUE_RED);
                break;
        }
        return c0Var;
    }
}

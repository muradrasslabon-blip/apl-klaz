package androidx.compose.material3.internal;

import androidx.compose.ui.layout.s1;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ s1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ c(s1 s1Var, int i, int i2) {
        this.a = i2;
        this.b = s1Var;
        this.c = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        kotlin.c0 c0Var = kotlin.c0.a;
        int i2 = this.c;
        s1 s1Var = this.b;
        androidx.compose.ui.layout.r1 r1Var = (androidx.compose.ui.layout.r1) obj;
        switch (i) {
            case 0:
                r1Var.g(s1Var, 0, -i2, BitmapDescriptorFactory.HUE_RED);
                break;
            case 1:
                r1Var.g(s1Var, -i2, 0, BitmapDescriptorFactory.HUE_RED);
                break;
            case 2:
                r1Var.getClass();
                androidx.compose.ui.layout.r1.j(r1Var, s1Var, 0, -i2);
                break;
            default:
                r1Var.getClass();
                r1Var.g(s1Var, 0, -i2, BitmapDescriptorFactory.HUE_RED);
                break;
        }
        return c0Var;
    }
}

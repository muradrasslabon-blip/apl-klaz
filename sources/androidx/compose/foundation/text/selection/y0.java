package androidx.compose.foundation.text.selection;

import androidx.compose.runtime.y2;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y0 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ y2 b;

    public /* synthetic */ y0(y2 y2Var, int i) {
        this.a = i;
        this.b = y2Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        y2 y2Var = this.b;
        switch (i) {
            case 0:
                return new androidx.compose.ui.geometry.b(((androidx.compose.ui.geometry.b) y2Var.getValue()).a);
            case 1:
                androidx.compose.animation.core.l lVar = z0.a;
                return new androidx.compose.ui.geometry.b(((androidx.compose.ui.geometry.b) y2Var.getValue()).a);
            case 2:
                return Float.valueOf(((Number) y2Var.getValue()).floatValue());
            case 3:
                return Float.valueOf(((Number) y2Var.getValue()).floatValue());
            case 4:
                return Boolean.valueOf(((Number) y2Var.getValue()).floatValue() > BitmapDescriptorFactory.HUE_RED);
            case 5:
                return Boolean.valueOf(((Number) y2Var.getValue()).floatValue() > BitmapDescriptorFactory.HUE_RED);
            case 6:
                return Float.valueOf(((Number) y2Var.getValue()).floatValue());
            case 7:
                return Float.valueOf(((Number) y2Var.getValue()).floatValue());
            case 8:
                Boolean bool = (Boolean) y2Var.getValue();
                bool.booleanValue();
                return bool;
            default:
                Boolean bool2 = (Boolean) y2Var.getValue();
                bool2.getClass();
                return bool2;
        }
    }
}

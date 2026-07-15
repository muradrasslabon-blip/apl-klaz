package ebk.design.compose.components.rating;

import android.view.KeyEvent;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements Function1 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Function1 c;

    public d(boolean z, float f, Function1 function1) {
        this.a = z;
        this.b = f;
        this.c = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Float fValueOf;
        KeyEvent keyEvent = ((androidx.compose.ui.input.key.b) obj).a;
        keyEvent.getClass();
        boolean z = false;
        if (androidx.compose.ui.input.key.c.c(keyEvent) == 2 && this.a) {
            long jA = androidx.compose.ui.input.key.c.a(keyEvent.getKeyCode());
            boolean zA = androidx.compose.ui.input.key.a.a(jA, androidx.compose.ui.input.key.a.f);
            float f = this.b;
            float f2 = BitmapDescriptorFactory.HUE_RED;
            if (zA || androidx.compose.ui.input.key.a.a(jA, androidx.compose.ui.input.key.a.e)) {
                float f3 = f - 1.0f;
                if (f3 >= BitmapDescriptorFactory.HUE_RED) {
                    f2 = f3;
                }
                fValueOf = Float.valueOf(f2);
            } else {
                if (androidx.compose.ui.input.key.a.a(jA, androidx.compose.ui.input.key.a.g) || androidx.compose.ui.input.key.a.a(jA, androidx.compose.ui.input.key.a.d)) {
                    float f4 = f + 1.0f;
                    fValueOf = Float.valueOf(f4 <= 5.0f ? f4 : 5.0f);
                } else {
                    fValueOf = androidx.compose.ui.input.key.a.a(jA, androidx.compose.ui.input.key.a.v) ? Float.valueOf(BitmapDescriptorFactory.HUE_RED) : androidx.compose.ui.input.key.a.a(jA, androidx.compose.ui.input.key.a.w) ? Float.valueOf(5.0f) : null;
                }
            }
            if (fValueOf != null) {
                Function1 function1 = this.c;
                if (function1 != null) {
                    function1.invoke(fValueOf);
                }
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }
}

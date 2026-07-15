package androidx.transition;

import android.animation.FloatEvaluator;
import android.animation.TypeEvaluator;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class p implements TypeEvaluator {
    public final /* synthetic */ int a;
    public Object b;

    public p(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = new FloatEvaluator();
                break;
        }
    }

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f, Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                float[] fArr = (float[]) obj;
                float[] fArr2 = (float[]) obj2;
                float[] fArr3 = (float[]) this.b;
                for (int i = 0; i < fArr3.length; i++) {
                    float f2 = fArr[i];
                    fArr3[i] = androidx.appcompat.app.s.a(fArr2[i], f2, f, f2);
                }
                return fArr3;
            default:
                float fFloatValue = ((FloatEvaluator) this.b).evaluate(f, (Number) obj, (Number) obj2).floatValue();
                if (fFloatValue < 0.1f) {
                    fFloatValue = BitmapDescriptorFactory.HUE_RED;
                }
                return Float.valueOf(fFloatValue);
        }
    }
}

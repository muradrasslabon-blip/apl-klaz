package androidx.camera.camera2.pipe;

import android.util.Size;
import com.adyen.checkout.components.core.Address;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a1 {
    public final Size a;
    public final int b;
    public final String c;
    public final c1 d;
    public final b1 e;
    public final e1 f;
    public final f1 g;
    public final List h;

    public a1(Size size, int i, String str, c1 c1Var, b1 b1Var, e1 e1Var, f1 f1Var, List list) {
        size.getClass();
        this.a = size;
        this.b = i;
        this.c = str;
        this.d = c1Var;
        this.e = b1Var;
        this.f = e1Var;
        this.g = f1Var;
        this.h = list;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Config(size=");
        sb.append(this.a);
        sb.append(", format=");
        sb.append((Object) o1.b(this.b));
        sb.append(", camera=");
        String str = this.c;
        sb.append((Object) (str == null ? Address.ADDRESS_NULL_PLACEHOLDER : r.b(str)));
        sb.append(", mirrorMode=");
        sb.append(this.d);
        sb.append(", timestampBase=null, dynamicRangeProfile=");
        sb.append(this.e);
        sb.append(", streamUseCase=");
        sb.append(this.f);
        sb.append(", streamUseHint=");
        sb.append(this.g);
        sb.append(", sensorPixelModes=");
        sb.append(this.h);
        sb.append(')');
        return sb.toString();
    }
}

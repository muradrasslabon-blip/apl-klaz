package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import androidx.appcompat.widget.u3;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class n {
    public static final Range h = new Range(0, 0);
    public final Size a;
    public final Size b;
    public final androidx.camera.core.a0 c;
    public final int d;
    public final Range e;
    public final x0 f;
    public final boolean g;

    public n(Size size, Size size2, androidx.camera.core.a0 a0Var, int i, Range range, x0 x0Var, boolean z) {
        this.a = size;
        this.b = size2;
        this.c = a0Var;
        this.d = i;
        this.e = range;
        this.f = x0Var;
        this.g = z;
    }

    public static u3 a(Size size) {
        u3 u3Var = new u3();
        if (size == null) {
            com.braze.models.r.c("Null resolution");
            return null;
        }
        u3Var.a = size;
        u3Var.b = size;
        u3Var.d = 0;
        Range range = h;
        if (range == null) {
            com.braze.models.r.c("Null expectedFrameRateRange");
            return null;
        }
        u3Var.e = range;
        u3Var.c = androidx.camera.core.a0.d;
        u3Var.g = Boolean.FALSE;
        return u3Var;
    }

    public final u3 b() {
        u3 u3Var = new u3();
        u3Var.a = this.a;
        u3Var.b = this.b;
        u3Var.c = this.c;
        u3Var.d = Integer.valueOf(this.d);
        u3Var.e = this.e;
        u3Var.f = this.f;
        u3Var.g = Boolean.valueOf(this.g);
        return u3Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (this.a.equals(nVar.a) && this.b.equals(nVar.b) && this.c.equals(nVar.c) && this.d == nVar.d && this.e.equals(nVar.e)) {
                x0 x0Var = nVar.f;
                x0 x0Var2 = this.f;
                if (x0Var2 != null ? x0Var2.equals(x0Var) : x0Var == null) {
                    if (this.g == nVar.g) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d) * 1000003) ^ this.e.hashCode()) * 1000003;
        x0 x0Var = this.f;
        return (this.g ? 1231 : 1237) ^ ((iHashCode ^ (x0Var == null ? 0 : x0Var.hashCode())) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StreamSpec{resolution=");
        sb.append(this.a);
        sb.append(", originalConfiguredResolution=");
        sb.append(this.b);
        sb.append(", dynamicRange=");
        sb.append(this.c);
        sb.append(", sessionType=");
        sb.append(this.d);
        sb.append(", expectedFrameRateRange=");
        sb.append(this.e);
        sb.append(", implementationOptions=");
        sb.append(this.f);
        sb.append(", zslDisabled=");
        return androidx.appcompat.app.s.y(sb, this.g, "}");
    }
}

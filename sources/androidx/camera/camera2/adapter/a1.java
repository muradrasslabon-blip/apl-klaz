package androidx.camera.camera2.adapter;

import android.util.Range;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a1 {
    public final int a;
    public final int b;
    public final boolean c;
    public final androidx.camera.core.impl.stabilization.b d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final Range i;
    public final boolean j;

    public a1(int i, int i2, boolean z, androidx.camera.core.impl.stabilization.b bVar, boolean z2, boolean z3, boolean z4, boolean z5, Range range, boolean z6) {
        bVar.getClass();
        range.getClass();
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = bVar;
        this.e = z2;
        this.f = z3;
        this.g = z4;
        this.h = z5;
        this.i = range;
        this.j = z6;
    }

    public static a1 a(a1 a1Var, boolean z, Range range, int i) {
        int i2 = a1Var.a;
        int i3 = a1Var.b;
        boolean z2 = a1Var.c;
        androidx.camera.core.impl.stabilization.b bVar = a1Var.d;
        boolean z3 = a1Var.e;
        boolean z4 = a1Var.f;
        boolean z5 = a1Var.g;
        if ((i & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0) {
            range = a1Var.i;
        }
        Range range2 = range;
        boolean z6 = a1Var.j;
        bVar.getClass();
        range2.getClass();
        return new a1(i2, i3, z2, bVar, z3, z4, z5, z, range2, z6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a1)) {
            return false;
        }
        a1 a1Var = (a1) obj;
        return this.a == a1Var.a && this.b == a1Var.b && this.c == a1Var.c && this.d == a1Var.d && this.e == a1Var.e && this.f == a1Var.f && this.g == a1Var.g && this.h == a1Var.h && kotlin.jvm.internal.n.d(this.i, a1Var.i) && this.j == a1Var.j;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.j) + ((this.i.hashCode() + androidx.appcompat.app.s.e(androidx.appcompat.app.s.e(androidx.appcompat.app.s.e(androidx.appcompat.app.s.e((this.d.hashCode() + androidx.appcompat.app.s.e(androidx.appcompat.app.s.c(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c)) * 31, 31, this.e), 31, this.f), 31, this.g), 31, this.h)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FeatureSettings(cameraMode=");
        sb.append(this.a);
        sb.append(", requiredMaxBitDepth=");
        sb.append(this.b);
        sb.append(", hasVideoCapture=");
        sb.append(this.c);
        sb.append(", videoStabilization=");
        sb.append(this.d);
        sb.append(", isUltraHdrOn=");
        sb.append(this.e);
        sb.append(", isHighSpeedOn=");
        sb.append(this.f);
        sb.append(", isFeatureComboInvocation=");
        sb.append(this.g);
        sb.append(", requiresFeatureComboQuery=");
        sb.append(this.h);
        sb.append(", targetFpsRange=");
        sb.append(this.i);
        sb.append(", isStrictFpsRequired=");
        return androidx.appcompat.app.s.x(sb, this.j, ')');
    }
}

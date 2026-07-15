package androidx.camera.camera2.pipe;

import android.os.Build;
import android.util.Size;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d1 {
    public static final d1 a = new d1();
    public static final d1 b = new d1();
    public static final d1 c = new d1();
    public static final d1 d = new d1();
    public static final d1 e = new d1();
    public static final d1 f = new d1();

    public static a1 a(int i, int i2, Size size, b1 b1Var, c1 c1Var, d1 d1Var, e1 e1Var, f1 f1Var, String str) {
        int i3 = i2 & 8;
        d1 d1Var2 = a;
        d1 d1Var3 = i3 != 0 ? d1Var2 : d1Var;
        b1 b1Var2 = (i2 & 64) != 0 ? null : b1Var;
        e1 e1Var2 = (i2 & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? null : e1Var;
        f1 f1Var2 = (i2 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? null : f1Var;
        size.getClass();
        d1 d1Var4 = c;
        kotlin.collections.g0 g0Var = kotlin.collections.g0.a;
        if (d1Var3 == d1Var4 || d1Var3 == b || ((d1Var3 == e || d1Var3 == f) && Build.VERSION.SDK_INT >= 35)) {
            return new y0(size, i, str, d1Var3, c1Var, b1Var2, e1Var2, f1Var2, g0Var);
        }
        if (d1Var3 == d1Var2) {
            return new z0(size, i, str, c1Var, b1Var2, e1Var2, f1Var2, g0Var);
        }
        com.braze.l1.a("Check failed.");
        return null;
    }
}

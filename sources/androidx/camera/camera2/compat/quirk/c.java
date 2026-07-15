package androidx.camera.camera2.compat.quirk;

import androidx.camera.core.impl.a2;
import androidx.camera.core.impl.b2;
import androidx.camera.core.impl.n0;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static volatile b2 a;

    static {
        a2 a2Var = a2.c;
        a2Var.a.b(com.akamai.botman.a.C(), new n0(new b(0), 1));
    }

    public static final b2 a() {
        b2 b2Var = a;
        if (b2Var != null) {
            return b2Var;
        }
        n.i("all");
        throw null;
    }
}

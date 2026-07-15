package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.n2;
import androidx.compose.runtime.o2;
import com.confiant.android.sdk.h5;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class h1 {
    public static final h5 l = new h5(14, new n2(12), new androidx.compose.foundation.text.c0(20));
    public boolean a;
    public final ArrayList b = new ArrayList();
    public final androidx.collection.g0 c;
    public final AtomicLong d;
    public k0 e;
    public androidx.compose.foundation.lazy.k f;
    public a1 g;
    public h0 h;
    public k0 i;
    public k0 j;
    public final androidx.compose.runtime.b1 k;

    public h1(long j) {
        androidx.collection.g0 g0Var = androidx.collection.s.a;
        this.c = new androidx.collection.g0();
        this.d = new AtomicLong(j);
        androidx.collection.g0 g0Var2 = androidx.collection.s.a;
        g0Var2.getClass();
        this.k = androidx.compose.runtime.s.I(g0Var2);
    }

    public final androidx.collection.g0 a() {
        return (androidx.collection.g0) ((o2) this.k).getValue();
    }

    public final boolean b(androidx.compose.ui.layout.b0 b0Var, long j, long j2, d0 d0Var, boolean z) {
        a1 a1Var = this.g;
        if (a1Var == null) {
            return true;
        }
        c1 c1Var = a1Var.a;
        long jA = c1Var.a(b0Var, j);
        long jA2 = c1Var.a(b0Var, j2);
        c1Var.n(z);
        return c1Var.q(jA, jA2, false, d0Var);
    }

    public final ArrayList c(androidx.compose.ui.layout.b0 b0Var) {
        boolean z = this.a;
        ArrayList arrayList = this.b;
        if (!z) {
            kotlin.collections.a0.r(arrayList, new androidx.camera.core.internal.compat.workaround.a(new androidx.compose.animation.core.e0(b0Var, 17), 2));
            this.a = true;
        }
        return arrayList;
    }

    public final void d(p pVar) {
        long j = pVar.a;
        androidx.collection.g0 g0Var = this.c;
        if (g0Var.b(j)) {
            this.b.remove(pVar);
            g0Var.g(j);
            k0 k0Var = this.j;
            if (k0Var != null) {
                k0Var.invoke(Long.valueOf(j));
            }
        }
    }
}

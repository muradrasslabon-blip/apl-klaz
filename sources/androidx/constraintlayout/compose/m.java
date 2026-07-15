package androidx.constraintlayout.compose;

import android.os.Handler;
import androidx.camera.camera2.adapter.a0;
import androidx.compose.runtime.w1;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class m implements w1 {
    public final k a;
    public Handler b;
    public final androidx.compose.runtime.snapshots.u c = new androidx.compose.runtime.snapshots.u(new l(this, 0));
    public boolean d = true;
    public final l e = new l(this, 1);
    public final ArrayList f = new ArrayList();

    public m(k kVar) {
        this.a = kVar;
    }

    @Override // androidx.compose.runtime.w1
    public final void a() {
        this.c.g();
    }

    @Override // androidx.compose.runtime.w1
    public final void c() {
        androidx.compose.runtime.snapshots.u uVar = this.c;
        a0 a0Var = (a0) uVar.i;
        if (a0Var != null) {
            a0Var.e();
        }
        uVar.a();
    }

    @Override // androidx.compose.runtime.w1
    public final void b() {
    }
}

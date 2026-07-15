package androidx.navigationevent;

import androidx.activity.OnBackPressedDispatcher;
import androidx.camera.camera2.adapter.a0;
import com.braze.l1;
import kotlinx.coroutines.flow.u1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    public c a;
    public boolean b;

    public final void a() {
        c cVar = this.a;
        if (cVar == null) {
            l1.a("This input is not added to any dispatcher.");
            return;
        }
        if (!this.b) {
            cVar.d(this, null);
        }
        i iVar = cVar.b;
        a0 a0Var = cVar.a;
        iVar.getClass();
        if (equals(iVar.h) && -1 == iVar.g) {
            e eVarC = iVar.f;
            if (eVarC == null) {
                eVarC = iVar.c(-1);
            }
            iVar.f = null;
            iVar.g = 0;
            iVar.h = null;
            if (eVarC == null) {
                Runnable runnable = ((OnBackPressedDispatcher) a0Var.b).a;
                if (runnable != null) {
                    runnable.run();
                }
            } else {
                eVarC.b();
            }
            u1 u1Var = iVar.a;
            u1Var.getClass();
            u1Var.k(null, j.b);
        }
        this.b = false;
    }

    public void b(boolean z) {
    }
}

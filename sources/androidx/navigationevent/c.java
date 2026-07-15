package androidx.navigationevent;

import androidx.appcompat.app.s;
import androidx.camera.camera2.adapter.a0;
import java.util.LinkedHashSet;
import kotlinx.coroutines.flow.u1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public final a0 a;
    public final i b = new i();
    public final LinkedHashSet c;
    public final LinkedHashSet d;

    public c(a0 a0Var) {
        this.a = a0Var;
        new LinkedHashSet();
        this.c = new LinkedHashSet();
        this.d = new LinkedHashSet();
    }

    public static void a(c cVar, e eVar) {
        cVar.getClass();
        eVar.getClass();
        if (cVar.c.add(eVar)) {
            i iVar = cVar.b;
            iVar.getClass();
            if (eVar.c != null) {
                androidx.core.view.accessibility.b.l(eVar, "Handler '", "' is already registered with a dispatcher");
                return;
            }
            iVar.e.addFirst(eVar);
            eVar.c = cVar;
            iVar.b();
        }
    }

    public final void b(h hVar) {
        if (this.d.add(hVar)) {
            this.b.a(this, hVar, -1);
        }
    }

    public final void c(n nVar, int i) {
        if (i != 1 && i != 0) {
            okhttp3.internal.f.o(s.l(i, "Unsupported priority value: "));
        } else if (this.d.add(nVar)) {
            this.b.a(this, nVar, i);
        }
    }

    public final void d(h hVar, b bVar) {
        i iVar = this.b;
        iVar.getClass();
        if (iVar.g != 0) {
            return;
        }
        e eVarC = iVar.c(-1);
        iVar.f = eVarC;
        iVar.g = -1;
        iVar.h = hVar;
        if (bVar != null) {
            if (eVarC != null) {
                eVarC.d(bVar);
            }
            u1 u1Var = iVar.a;
            k kVar = new k(bVar);
            u1Var.getClass();
            u1Var.k(null, kVar);
        }
    }
}

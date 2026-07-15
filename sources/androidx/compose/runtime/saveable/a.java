package androidx.compose.runtime.saveable;

import androidx.compose.foundation.text.input.internal.l0;
import androidx.compose.runtime.snapshots.o;
import androidx.compose.runtime.w1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements w1 {
    public i a;
    public e b;
    public String c;
    public Object d;
    public Object[] e;
    public d f;
    public final l0 g = new l0(this, 11);

    public a(i iVar, e eVar, String str, Object obj, Object[] objArr) {
        this.a = iVar;
        this.b = eVar;
        this.c = str;
        this.d = obj;
        this.e = objArr;
    }

    @Override // androidx.compose.runtime.w1
    public final void a() {
        d();
    }

    @Override // androidx.compose.runtime.w1
    public final void b() {
        d dVar = this.f;
        if (dVar != null) {
            ((io.ktor.client.plugins.api.c) dVar).P();
        }
    }

    @Override // androidx.compose.runtime.w1
    public final void c() {
        d dVar = this.f;
        if (dVar != null) {
            ((io.ktor.client.plugins.api.c) dVar).P();
        }
    }

    public final void d() {
        String strA;
        e eVar = this.b;
        if (this.f != null) {
            androidx.core.view.accessibility.b.l(this.f, "entry(", ") is not null");
            return;
        }
        if (eVar != null) {
            l0 l0Var = this.g;
            Object objInvoke = l0Var.invoke();
            if (objInvoke == null || eVar.b(objInvoke)) {
                this.f = eVar.a(this.c, l0Var);
                return;
            }
            if (objInvoke instanceof o) {
                o oVar = (o) objInvoke;
                if (oVar.e() == androidx.compose.runtime.g.d || oVar.e() == androidx.compose.runtime.g.g || oVar.e() == androidx.compose.runtime.g.e) {
                    strA = "MutableState containing " + oVar.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
                } else {
                    strA = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
                }
            } else {
                strA = j.a(objInvoke);
            }
            throw new IllegalArgumentException(strA);
        }
    }
}

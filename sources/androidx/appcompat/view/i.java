package androidx.appcompat.view;

import androidx.appcompat.widget.q3;
import androidx.core.view.g1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class i extends androidx.camera.core.c {
    public final /* synthetic */ int d;
    public boolean e;
    public int f;
    public final /* synthetic */ Object g;

    public i(q3 q3Var, int i) {
        this.d = 1;
        this.g = q3Var;
        this.f = i;
        this.e = false;
    }

    @Override // androidx.camera.core.c, androidx.core.view.g1
    public void a() {
        switch (this.d) {
            case 1:
                this.e = true;
                break;
        }
    }

    @Override // androidx.camera.core.c, androidx.core.view.g1
    public final void b() {
        int i = this.d;
        Object obj = this.g;
        switch (i) {
            case 0:
                if (!this.e) {
                    this.e = true;
                    g1 g1Var = ((j) obj).d;
                    if (g1Var != null) {
                        g1Var.b();
                    }
                    break;
                }
                break;
            default:
                ((q3) obj).a.setVisibility(0);
                break;
        }
    }

    @Override // androidx.core.view.g1
    public final void d() {
        int i = this.d;
        Object obj = this.g;
        switch (i) {
            case 0:
                int i2 = this.f + 1;
                this.f = i2;
                j jVar = (j) obj;
                if (i2 == jVar.a.size()) {
                    g1 g1Var = jVar.d;
                    if (g1Var != null) {
                        g1Var.d();
                    }
                    this.f = 0;
                    this.e = false;
                    jVar.e = false;
                }
                break;
            default:
                if (!this.e) {
                    ((q3) obj).a.setVisibility(this.f);
                }
                break;
        }
    }

    public i(j jVar) {
        this.d = 0;
        this.g = jVar;
        this.e = false;
        this.f = 0;
    }
}

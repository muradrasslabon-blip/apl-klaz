package androidx.viewpager2.adapter;

import androidx.recyclerview.widget.c1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends c1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // androidx.recyclerview.widget.c1
    public final void a() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((e) obj).b(true);
                break;
            default:
                ((androidx.compose.material.ripple.f) obj).h();
                break;
        }
    }

    @Override // androidx.recyclerview.widget.c1
    public final void b(int i, int i2, Object obj) {
        switch (this.a) {
            case 0:
                a();
                break;
            default:
                ((androidx.compose.material.ripple.f) this.b).h();
                break;
        }
    }

    @Override // androidx.recyclerview.widget.c1
    public final void c(int i, int i2) {
        switch (this.a) {
            case 0:
                a();
                break;
            default:
                ((androidx.compose.material.ripple.f) this.b).h();
                break;
        }
    }

    @Override // androidx.recyclerview.widget.c1
    public final void d(int i, int i2) {
        switch (this.a) {
            case 0:
                a();
                break;
            default:
                ((androidx.compose.material.ripple.f) this.b).h();
                break;
        }
    }

    @Override // androidx.recyclerview.widget.c1
    public final void e(int i, int i2) {
        switch (this.a) {
            case 0:
                a();
                break;
            default:
                ((androidx.compose.material.ripple.f) this.b).h();
                break;
        }
    }
}

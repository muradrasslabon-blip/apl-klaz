package androidx.activity.compose.internal;

import androidx.activity.compose.f;
import androidx.activity.compose.n;
import androidx.navigationevent.e;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends e {
    public final /* synthetic */ n d;

    public a(n nVar, f fVar) {
        this.d = nVar;
        this.a = fVar;
        this.b = false;
    }

    @Override // androidx.navigationevent.e
    public final void b() {
        this.d.c.invoke();
    }

    @Override // androidx.navigationevent.e
    public final void d(androidx.navigationevent.b bVar) {
        bVar.getClass();
    }

    @Override // androidx.navigationevent.e
    public final void a() {
    }

    @Override // androidx.navigationevent.e
    public final void c(androidx.navigationevent.b bVar) {
    }
}

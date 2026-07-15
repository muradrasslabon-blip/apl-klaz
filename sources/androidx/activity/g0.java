package androidx.activity;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class g0 extends androidx.navigationevent.h {
    public final androidx.navigationevent.c c;

    public g0(OnBackPressedDispatcher onBackPressedDispatcher) {
        androidx.navigationevent.c cVar = new androidx.navigationevent.c(new androidx.camera.camera2.adapter.a0(onBackPressedDispatcher, 1));
        cVar.b(this);
        this.c = cVar;
    }

    @Override // androidx.navigationevent.h
    public final void b(boolean z) {
    }
}

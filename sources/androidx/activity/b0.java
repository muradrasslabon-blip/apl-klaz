package androidx.activity;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b0 extends androidx.navigationevent.e {
    public final c0 d;
    public boolean e;

    public b0(c0 c0Var, androidx.navigationevent.g gVar) {
        boolean zIsEnabled = c0Var.isEnabled();
        this.a = gVar;
        this.b = zIsEnabled;
        this.d = c0Var;
        this.e = true;
    }

    @Override // androidx.navigationevent.e
    public final void a() {
        this.d.handleOnBackCancelled();
    }

    @Override // androidx.navigationevent.e
    public final void b() {
        this.d.handleOnBackPressed();
    }

    @Override // androidx.navigationevent.e
    public final void c(androidx.navigationevent.b bVar) {
        this.d.handleOnBackProgressed(new b(bVar));
    }

    @Override // androidx.navigationevent.e
    public final void d(androidx.navigationevent.b bVar) {
        bVar.getClass();
        this.d.handleOnBackStarted(new b(bVar));
    }

    public final void g(boolean z) {
        this.e = z;
        f(z && this.d.isEnabled());
    }
}

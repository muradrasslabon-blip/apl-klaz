package androidx.camera.core.imagecapture;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class n {
    public final f a;
    public final p b;
    public final androidx.concurrent.futures.l c;
    public final androidx.concurrent.futures.l d;
    public final androidx.concurrent.futures.i e;
    public final androidx.concurrent.futures.i f;
    public boolean g = false;
    public boolean h = false;
    public androidx.camera.core.impl.utils.futures.b i;

    public n(f fVar, p pVar) {
        this.a = fVar;
        this.b = pVar;
        androidx.concurrent.futures.i iVar = new androidx.concurrent.futures.i();
        iVar.c = new androidx.concurrent.futures.n();
        androidx.concurrent.futures.l lVar = new androidx.concurrent.futures.l(iVar);
        iVar.b = lVar;
        try {
            this.e = iVar;
            iVar.a = "CaptureCompleteFuture";
        } catch (Exception e) {
            lVar.a(e);
        }
        this.c = lVar;
        androidx.concurrent.futures.i iVar2 = new androidx.concurrent.futures.i();
        iVar2.c = new androidx.concurrent.futures.n();
        androidx.concurrent.futures.l lVar2 = new androidx.concurrent.futures.l(iVar2);
        iVar2.b = lVar2;
        try {
            this.f = iVar2;
            iVar2.a = "RequestCompleteFuture";
        } catch (Exception e2) {
            lVar2.a(e2);
        }
        this.d = lVar2;
    }

    public final void a() {
        f fVar = this.a;
        boolean z = fVar.k;
        if (!z || fVar.a()) {
            if (!z) {
                androidx.core.util.e.g("The callback can only complete once.", !this.d.b.isDone());
            }
            this.f.b(null);
        }
    }
}

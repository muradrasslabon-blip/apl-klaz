package androidx.camera.camera2.impl;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ androidx.camera.core.impl.p b;
    public final /* synthetic */ androidx.camera.camera2.pipe.k1 c;

    public /* synthetic */ e(androidx.camera.core.impl.p pVar, j jVar, androidx.camera.camera2.pipe.k1 k1Var, int i) {
        this.a = i;
        this.b = pVar;
        this.c = k1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.e(j.f(this.c));
                break;
            default:
                this.b.a(j.f(this.c));
                break;
        }
    }
}

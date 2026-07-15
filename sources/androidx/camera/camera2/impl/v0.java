package androidx.camera.camera2.impl;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ androidx.camera.camera2.pipe.h1 b;
    public final /* synthetic */ androidx.camera.camera2.pipe.k1 c;

    public /* synthetic */ v0(androidx.camera.camera2.pipe.h1 h1Var, androidx.camera.camera2.pipe.k1 k1Var, int i) {
        this.a = i;
        this.b = h1Var;
        this.c = k1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.r(this.c);
                break;
            case 1:
                this.b.D(this.c);
                break;
            default:
                this.b.g(this.c);
                break;
        }
    }
}

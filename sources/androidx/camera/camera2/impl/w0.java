package androidx.camera.camera2.impl;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ androidx.camera.camera2.pipe.h1 b;
    public final /* synthetic */ androidx.camera.camera2.pipe.k1 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ androidx.camera.camera2.pipe.r1 e;

    public /* synthetic */ w0(androidx.camera.camera2.pipe.h1 h1Var, androidx.camera.camera2.pipe.k1 k1Var, long j, androidx.camera.camera2.pipe.r1 r1Var, int i) {
        this.a = i;
        this.b = h1Var;
        this.c = k1Var;
        this.d = j;
        this.e = r1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        androidx.camera.camera2.pipe.r1 r1Var = this.e;
        long j = this.d;
        androidx.camera.camera2.pipe.k1 k1Var = this.c;
        androidx.camera.camera2.pipe.h1 h1Var = this.b;
        switch (i) {
            case 0:
                h1Var.w(k1Var, j, (androidx.camera.camera2.pipe.j1) r1Var);
                break;
            default:
                h1Var.G(k1Var, j, (androidx.camera.camera2.pipe.compat.p) r1Var);
                break;
        }
    }
}

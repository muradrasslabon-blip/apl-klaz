package androidx.camera.core;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ t1 b;

    public /* synthetic */ p1(t1 t1Var, int i) {
        this.a = i;
        this.b = t1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        t1 t1Var = this.b;
        switch (i) {
            case 0:
                t1Var.h.cancel(true);
                break;
            default:
                t1Var.c();
                break;
        }
    }
}

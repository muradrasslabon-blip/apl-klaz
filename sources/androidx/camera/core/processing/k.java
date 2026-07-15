package androidx.camera.core.processing;

import androidx.camera.core.impl.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ b1 b;

    public /* synthetic */ k(b1 b1Var, int i) {
        this.a = i;
        this.b = b1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        b1 b1Var = this.b;
        switch (i) {
            case 0:
                b1Var.a();
                break;
            default:
                b1Var.b();
                break;
        }
    }
}

package androidx.camera.core;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ s1 b;
    public final /* synthetic */ j c;

    public /* synthetic */ n1(s1 s1Var, j jVar, int i) {
        this.a = i;
        this.b = s1Var;
        this.c = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        j jVar = this.c;
        s1 s1Var = this.b;
        switch (i) {
            case 0:
                s1Var.e(jVar);
                break;
            default:
                s1Var.e(jVar);
                break;
        }
    }
}

package androidx.camera.core.impl.utils.executor;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements Runnable {
    public final /* synthetic */ int a;
    public final Runnable b;

    public /* synthetic */ h(Runnable runnable, int i) {
        this.a = i;
        this.b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        Runnable runnable = this.b;
        switch (i) {
            case 0:
                runnable.run();
                break;
            case 1:
                try {
                    runnable.run();
                } catch (Exception e) {
                    com.akamai.botman.a.D("Executor", "Background execution failure.", e);
                    return;
                }
                break;
            case 2:
                runnable.run();
                break;
            default:
                runnable.run();
                break;
        }
    }

    public String toString() {
        int i = this.a;
        Runnable runnable = this.b;
        switch (i) {
            case 2:
                return runnable.toString();
            case 3:
                return runnable.toString();
            default:
                return super.toString();
        }
    }
}

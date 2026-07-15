package tSRLqt;

import java.util.TimerTask;

/* JADX INFO: loaded from: classes4.dex */
public final class x0 extends TimerTask {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ y0 c;

    public /* synthetic */ x0(y0 y0Var, int i, int i2) {
        this.a = i2;
        this.c = y0Var;
        this.b = i;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                new Thread(new com.google.firebase.perf.metrics.c(this, 8)).start();
                break;
            default:
                new Thread(new com.google.firebase.perf.metrics.c(this, 9)).start();
                break;
        }
    }
}

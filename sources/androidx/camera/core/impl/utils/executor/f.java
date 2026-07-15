package androidx.camera.core.impl.utils.executor;

import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements Executor {
    public static volatile f c;
    public final /* synthetic */ int a;
    public final Object b;

    public f() {
        this.a = 0;
        this.b = Executors.newFixedThreadPool(2, new androidx.arch.core.executor.c(2));
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((ExecutorService) obj).execute(runnable);
                break;
            case 1:
                Handler handler = (Handler) obj;
                runnable.getClass();
                if (!handler.post(runnable)) {
                    androidx.compose.ui.graphics.colorspace.c.l(handler);
                    break;
                }
                break;
            case 2:
                ((androidx.work.impl.utils.taskexecutor.b) obj).c.post(runnable);
                break;
            default:
                ((Executor) obj).execute(new h(runnable, 1));
                break;
        }
    }

    public /* synthetic */ f(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }
}

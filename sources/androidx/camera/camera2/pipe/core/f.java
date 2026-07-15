package androidx.camera.camera2.pipe.core;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements Executor {
    public static volatile f c;
    public final /* synthetic */ int a;
    public final Object b;

    public f(int i) {
        this.a = i;
        switch (i) {
            case 4:
                this.b = Executors.newSingleThreadExecutor(new androidx.camera.core.impl.utils.executor.e(0));
                break;
            default:
                this.b = new Handler(Looper.getMainLooper());
                break;
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                runnable.getClass();
                Handler handler = (Handler) obj;
                if (!handler.post(runnable)) {
                    androidx.compose.ui.graphics.colorspace.c.l(handler);
                    break;
                }
                break;
            case 1:
                Handler handler2 = (Handler) obj;
                runnable.getClass();
                if (!handler2.post(runnable)) {
                    androidx.compose.ui.graphics.colorspace.c.l(handler2);
                    break;
                }
                break;
            case 2:
                ((Handler) obj).post(runnable);
                break;
            case 3:
                ((Handler) obj).post(runnable);
                break;
            default:
                ((ExecutorService) obj).execute(runnable);
                break;
        }
    }

    public /* synthetic */ f(Handler handler, int i) {
        this.a = i;
        this.b = handler;
    }

    public f(Handler handler) {
        this.a = 0;
        handler.getClass();
        this.b = handler;
    }
}

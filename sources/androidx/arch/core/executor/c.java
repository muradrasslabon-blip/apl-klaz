package androidx.arch.core.executor;

import androidx.activity.l;
import com.google.firebase.crashlytics.internal.common.u;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements ThreadFactory {
    public final /* synthetic */ int a;
    public final Number b;

    public c(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = new AtomicInteger(0);
                break;
            case 2:
                this.b = new AtomicInteger(0);
                break;
            case 3:
                this.b = new AtomicInteger(1);
                break;
            default:
                this.b = new AtomicInteger(0);
                break;
        }
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        int i = this.a;
        Number number = this.b;
        switch (i) {
            case 0:
                Thread thread = new Thread(runnable);
                thread.setName("arch_disk_io_" + ((AtomicInteger) number).getAndIncrement());
                return thread;
            case 1:
                Thread thread2 = new Thread(new l(runnable, 8));
                thread2.setPriority(7);
                Locale locale = Locale.US;
                thread2.setName("CameraX-core_camera_" + ((AtomicInteger) number).getAndIncrement());
                return thread2;
            case 2:
                Thread thread3 = new Thread(runnable);
                Locale locale2 = Locale.US;
                thread3.setName("CameraX-camerax_io_" + ((AtomicInteger) number).getAndIncrement());
                return thread3;
            case 3:
                return new Thread(runnable, "ModernAsyncTask #" + ((AtomicInteger) number).getAndIncrement());
            default:
                Thread threadNewThread = Executors.defaultThreadFactory().newThread(new u(runnable, 0));
                threadNewThread.setName("awaitEvenIfOnMainThread task continuation executor" + ((AtomicLong) number).getAndIncrement());
                return threadNewThread;
        }
    }

    public c(AtomicLong atomicLong) {
        this.a = 4;
        this.b = atomicLong;
    }
}

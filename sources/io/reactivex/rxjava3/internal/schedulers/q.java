package io.reactivex.rxjava3.internal.schedulers;

import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class q extends io.reactivex.rxjava3.core.j {
    public static final l b;
    public static final ScheduledExecutorService c;
    public final AtomicReference a;

    static {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(0);
        c = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.shutdown();
        b = new l("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx3.single-priority", 5).intValue())), true);
    }

    public q() {
        AtomicReference atomicReference = new AtomicReference();
        this.a = atomicReference;
        boolean z = o.a;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, b);
        scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(o.a);
        atomicReference.lazySet(scheduledThreadPoolExecutor);
    }

    @Override // io.reactivex.rxjava3.core.j
    public final io.reactivex.rxjava3.core.i a() {
        return new p((ScheduledExecutorService) this.a.get());
    }

    @Override // io.reactivex.rxjava3.core.j
    public final io.reactivex.rxjava3.disposables.b c(Runnable runnable, long j, TimeUnit timeUnit) {
        Future future;
        m mVar = new m(runnable);
        AtomicReference atomicReference = this.a;
        try {
            Future futureSubmit = j <= 0 ? ((ScheduledExecutorService) atomicReference.get()).submit(mVar) : ((ScheduledExecutorService) atomicReference.get()).schedule(mVar, j, timeUnit);
            do {
                future = (Future) mVar.get();
                if (future == m.d) {
                    break;
                }
                if (future == m.e) {
                    if (mVar.c == Thread.currentThread()) {
                        futureSubmit.cancel(false);
                        return mVar;
                    }
                    futureSubmit.cancel(mVar.b);
                    return mVar;
                }
            } while (!mVar.compareAndSet(future, futureSubmit));
            return mVar;
        } catch (RejectedExecutionException e) {
            io.reactivex.rxjava3.plugins.a.g(e);
            return io.reactivex.rxjava3.internal.disposables.c.INSTANCE;
        }
    }
}

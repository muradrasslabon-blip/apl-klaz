package io.reactivex.rxjava3.internal.schedulers;

import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends io.reactivex.rxjava3.core.j {
    public static final b b;
    public static final l c;
    public static final int d;
    public static final c e;
    public final AtomicReference a;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        int iIntValue = Integer.getInteger("rx3.computation-threads", 0).intValue();
        if (iIntValue > 0 && iIntValue <= iAvailableProcessors) {
            iAvailableProcessors = iIntValue;
        }
        d = iAvailableProcessors;
        c cVar = new c(new l("RxComputationShutdown"));
        e = cVar;
        cVar.b();
        l lVar = new l("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx3.computation-priority", 5).intValue())), true);
        c = lVar;
        b bVar = new b(0, lVar);
        b = bVar;
        for (c cVar2 : bVar.b) {
            cVar2.b();
        }
    }

    public d() {
        b bVar = b;
        AtomicReference atomicReference = new AtomicReference(bVar);
        this.a = atomicReference;
        b bVar2 = new b(d, c);
        while (!atomicReference.compareAndSet(bVar, bVar2)) {
            if (atomicReference.get() != bVar) {
                for (c cVar : bVar2.b) {
                    cVar.b();
                }
                return;
            }
        }
    }

    @Override // io.reactivex.rxjava3.core.j
    public final io.reactivex.rxjava3.core.i a() {
        c cVar;
        b bVar = (b) this.a.get();
        int i = bVar.a;
        if (i == 0) {
            cVar = e;
        } else {
            c[] cVarArr = bVar.b;
            long j = bVar.c;
            bVar.c = 1 + j;
            cVar = cVarArr[(int) (j % ((long) i))];
        }
        return new a(cVar);
    }

    @Override // io.reactivex.rxjava3.core.j
    public final io.reactivex.rxjava3.disposables.b c(Runnable runnable, long j, TimeUnit timeUnit) {
        c cVar;
        Future future;
        b bVar = (b) this.a.get();
        int i = bVar.a;
        if (i == 0) {
            cVar = e;
        } else {
            c[] cVarArr = bVar.b;
            long j2 = bVar.c;
            bVar.c = 1 + j2;
            cVar = cVarArr[(int) (j2 % ((long) i))];
        }
        cVar.getClass();
        m mVar = new m(runnable);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = cVar.a;
        try {
            Future futureSubmit = j <= 0 ? scheduledThreadPoolExecutor.submit(mVar) : scheduledThreadPoolExecutor.schedule(mVar, j, timeUnit);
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
        } catch (RejectedExecutionException e2) {
            io.reactivex.rxjava3.plugins.a.g(e2);
            return io.reactivex.rxjava3.internal.disposables.c.INSTANCE;
        }
    }
}

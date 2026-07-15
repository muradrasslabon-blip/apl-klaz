package io.reactivex.rxjava3.internal.schedulers;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends io.reactivex.rxjava3.core.j {
    public static final l b;
    public static final l c;
    public static final long d = Long.getLong("rx3.io-keep-alive-time", 60).longValue();
    public static final g e;
    public static final boolean f;
    public static final e g;
    public final AtomicReference a;

    static {
        g gVar = new g(new l("RxCachedThreadSchedulerShutdown"));
        e = gVar;
        gVar.b();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger("rx3.io-priority", 5).intValue()));
        l lVar = new l("RxCachedThreadScheduler", iMax, false);
        b = lVar;
        c = new l("RxCachedWorkerPoolEvictor", iMax, false);
        f = Boolean.getBoolean("rx3.io-scheduled-release");
        e eVar = new e(0L, null, lVar);
        g = eVar;
        eVar.c.b();
        ScheduledFuture scheduledFuture = eVar.e;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService = eVar.d;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
    }

    public h() {
        e eVar = g;
        AtomicReference atomicReference = new AtomicReference(eVar);
        this.a = atomicReference;
        e eVar2 = new e(d, TimeUnit.SECONDS, b);
        while (!atomicReference.compareAndSet(eVar, eVar2)) {
            if (atomicReference.get() != eVar) {
                eVar2.c.b();
                ScheduledFuture scheduledFuture = eVar2.e;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                }
                ScheduledExecutorService scheduledExecutorService = eVar2.d;
                if (scheduledExecutorService != null) {
                    scheduledExecutorService.shutdownNow();
                    return;
                }
                return;
            }
        }
    }

    @Override // io.reactivex.rxjava3.core.j
    public final io.reactivex.rxjava3.core.i a() {
        return new f((e) this.a.get());
    }
}

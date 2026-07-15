package com.google.common.util.concurrent;

import com.adyen.checkout.components.core.Address;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class s implements ListenableFuture {
    private static final d ATOMIC_HELPER;
    static final boolean GENERATE_CANCELLATION_CAUSES;
    private static final Object NULL;
    private static final long SPIN_THRESHOLD_NANOS = 1000;
    static final x0 log;
    private volatile g listeners;
    private volatile Object value;
    private volatile r waiters;

    static {
        boolean z;
        Throwable th;
        d jVar;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        GENERATE_CANCELLATION_CAUSES = z;
        log = new x0(s.class);
        Throwable th2 = null;
        try {
            jVar = new q();
            th = null;
        } catch (Error | Exception e) {
            th = e;
            try {
                jVar = new h(AtomicReferenceFieldUpdater.newUpdater(r.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(r.class, r.class, "b"), AtomicReferenceFieldUpdater.newUpdater(s.class, r.class, "waiters"), AtomicReferenceFieldUpdater.newUpdater(s.class, g.class, "listeners"), AtomicReferenceFieldUpdater.newUpdater(s.class, Object.class, AppMeasurementSdk.ConditionalUserProperty.VALUE));
            } catch (Error | Exception e2) {
                th2 = e2;
                jVar = new j();
            }
        }
        ATOMIC_HELPER = jVar;
        if (th2 != null) {
            x0 x0Var = log;
            Logger loggerA = x0Var.a();
            Level level = Level.SEVERE;
            loggerA.log(level, "UnsafeAtomicHelper is broken!", th);
            x0Var.a().log(level, "SafeAtomicHelper is broken!", th2);
        }
        NULL = new Object();
    }

    public static void c(s sVar, boolean z) {
        g gVar = null;
        while (true) {
            sVar.getClass();
            for (r rVarE = ATOMIC_HELPER.e(sVar); rVarE != null; rVarE = rVarE.b) {
                Thread thread = rVarE.a;
                if (thread != null) {
                    rVarE.a = null;
                    LockSupport.unpark(thread);
                }
            }
            if (z) {
                sVar.interruptTask();
                z = false;
            }
            sVar.afterDone();
            g gVar2 = gVar;
            g gVarD = ATOMIC_HELPER.d(sVar);
            g gVar3 = gVar2;
            while (gVarD != null) {
                g gVar4 = gVarD.c;
                gVarD.c = gVar3;
                gVar3 = gVarD;
                gVarD = gVar4;
            }
            while (gVar3 != null) {
                gVar = gVar3.c;
                Runnable runnable = gVar3.a;
                Objects.requireNonNull(runnable);
                if (runnable instanceof i) {
                    i iVar = (i) runnable;
                    sVar = iVar.a;
                    if (sVar.value == iVar) {
                        if (ATOMIC_HELPER.b(sVar, iVar, f(iVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = gVar3.b;
                    Objects.requireNonNull(executor);
                    d(runnable, executor);
                }
                gVar3 = gVar;
            }
            return;
        }
    }

    public static void d(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            log.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    public static Object e(Object obj) throws ExecutionException {
        if (obj instanceof e) {
            Throwable th = ((e) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof f) {
            throw new ExecutionException(((f) obj).a);
        }
        if (obj == NULL) {
            return null;
        }
        return obj;
    }

    public static Object f(ListenableFuture listenableFuture) {
        Object obj;
        Throwable thTryInternalFastPathGetFailure;
        if (listenableFuture instanceof k) {
            Object eVar = ((s) listenableFuture).value;
            if (eVar instanceof e) {
                e eVar2 = (e) eVar;
                if (eVar2.a) {
                    eVar = eVar2.b != null ? new e(false, eVar2.b) : e.d;
                }
            }
            Objects.requireNonNull(eVar);
            return eVar;
        }
        if ((listenableFuture instanceof s) && (thTryInternalFastPathGetFailure = ((s) listenableFuture).tryInternalFastPathGetFailure()) != null) {
            return new f(thTryInternalFastPathGetFailure);
        }
        boolean zIsCancelled = listenableFuture.isCancelled();
        boolean z = true;
        if ((!GENERATE_CANCELLATION_CAUSES) && zIsCancelled) {
            e eVar3 = e.d;
            Objects.requireNonNull(eVar3);
            return eVar3;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    try {
                        obj = listenableFuture.get();
                        break;
                    } catch (Error e) {
                        e = e;
                        return new f(e);
                    }
                } catch (InterruptedException unused) {
                    z2 = z;
                } catch (Throwable th) {
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (Error | Exception e2) {
                e = e2;
                return new f(e);
            } catch (CancellationException e3) {
                if (zIsCancelled) {
                    return new e(false, e3);
                }
                return new f(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + listenableFuture, e3));
            } catch (ExecutionException e4) {
                if (!zIsCancelled) {
                    return new f(e4.getCause());
                }
                return new e(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + listenableFuture, e4));
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        if (!zIsCancelled) {
            return obj == null ? NULL : obj;
        }
        return new e(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + listenableFuture));
    }

    public final void a(StringBuilder sb) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb.append("CANCELLED");
                return;
            } catch (ExecutionException e) {
                sb.append("FAILURE, cause=[");
                sb.append(e.getCause());
                sb.append("]");
                return;
            } catch (Exception e2) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e2.getClass());
                sb.append(" thrown from get()]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        b(obj, sb);
        sb.append("]");
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public void addListener(Runnable runnable, Executor executor) {
        g gVar;
        g gVar2 = g.d;
        ebk.data.repository.messagebox.j.N(runnable, "Runnable was null.");
        ebk.data.repository.messagebox.j.N(executor, "Executor was null.");
        if (!isDone() && (gVar = this.listeners) != gVar2) {
            g gVar3 = new g(runnable, executor);
            do {
                gVar3.c = gVar;
                if (ATOMIC_HELPER.a(this, gVar, gVar3)) {
                    return;
                } else {
                    gVar = this.listeners;
                }
            } while (gVar != gVar2);
        }
        d(runnable, executor);
    }

    public final void b(Object obj, StringBuilder sb) {
        if (obj == null) {
            sb.append(Address.ADDRESS_NULL_PLACEHOLDER);
        } else {
            if (obj == this) {
                sb.append("this future");
                return;
            }
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        e eVar;
        Object obj = this.value;
        if (!(obj == null) && !(obj instanceof i)) {
            return false;
        }
        if (GENERATE_CANCELLATION_CAUSES) {
            eVar = new e(z, new CancellationException("Future.cancel() was called."));
        } else {
            eVar = z ? e.c : e.d;
            Objects.requireNonNull(eVar);
        }
        boolean z2 = false;
        while (true) {
            if (ATOMIC_HELPER.b(this, obj, eVar)) {
                c(this, z);
                if (!(obj instanceof i)) {
                    break;
                }
                ListenableFuture listenableFuture = ((i) obj).b;
                if (!(listenableFuture instanceof k)) {
                    listenableFuture.cancel(z);
                    break;
                }
                this = (s) listenableFuture;
                obj = this.value;
                if (!(obj == null) && !(obj instanceof i)) {
                    break;
                }
                z2 = true;
            } else {
                obj = this.value;
                if (!(obj instanceof i)) {
                    return z2;
                }
            }
        }
        return true;
    }

    public final void g(r rVar) {
        rVar.a = null;
        while (true) {
            r rVar2 = this.waiters;
            if (rVar2 == r.c) {
                return;
            }
            r rVar3 = null;
            while (rVar2 != null) {
                r rVar4 = rVar2.b;
                if (rVar2.a != null) {
                    rVar3 = rVar2;
                } else if (rVar3 != null) {
                    rVar3.b = rVar4;
                    if (rVar3.a == null) {
                        break;
                    }
                } else if (!ATOMIC_HELPER.c(this, rVar2, rVar4)) {
                    break;
                }
                rVar2 = rVar4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        boolean z;
        long j2;
        r rVar = r.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.value;
        if ((obj != null) && (!(obj instanceof i))) {
            return e(obj);
        }
        long j3 = 0;
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= SPIN_THRESHOLD_NANOS) {
            r rVar2 = this.waiters;
            if (rVar2 != rVar) {
                r rVar3 = new r();
                z = true;
                while (true) {
                    ATOMIC_HELPER.f(rVar3, rVar2);
                    if (ATOMIC_HELPER.c(this, rVar2, rVar3)) {
                        j2 = j3;
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                g(rVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.value;
                            if ((obj2 != null) && (!(obj2 instanceof i))) {
                                return e(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= SPIN_THRESHOLD_NANOS);
                        g(rVar3);
                    } else {
                        long j4 = j3;
                        rVar2 = this.waiters;
                        if (rVar2 == rVar) {
                            break;
                        }
                        j3 = j4;
                    }
                }
            }
            Object obj3 = this.value;
            Objects.requireNonNull(obj3);
            return e(obj3);
        }
        z = true;
        j2 = 0;
        while (nanos > j2) {
            Object obj4 = this.value;
            if ((obj4 != null ? z : false) && (!(obj4 instanceof i))) {
                return e(obj4);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        StringBuilder sbM = androidx.compose.material.c.m("Waited ", " ", j);
        sbM.append(timeUnit.toString().toLowerCase(locale));
        String string3 = sbM.toString();
        if (nanos + SPIN_THRESHOLD_NANOS < j2) {
            String strConcat = string3.concat(" (plus ");
            long j5 = -nanos;
            long jConvert = timeUnit.convert(j5, TimeUnit.NANOSECONDS);
            long nanos2 = j5 - timeUnit.toNanos(jConvert);
            boolean z2 = (jConvert == j2 || nanos2 > SPIN_THRESHOLD_NANOS) ? z : false;
            if (jConvert > j2) {
                String strConcat2 = strConcat + jConvert + " " + lowerCase;
                if (z2) {
                    strConcat2 = strConcat2.concat(",");
                }
                strConcat = strConcat2.concat(" ");
            }
            if (z2) {
                strConcat = strConcat + nanos2 + " nanoseconds ";
            }
            string3 = strConcat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(string3.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(androidx.camera.camera2.pipe.g1.q(string3, " for ", string));
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.value instanceof e;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return (!(r2 instanceof i)) & (this.value != null);
    }

    public final void maybePropagateCancellationTo(Future<?> future) {
        if ((future != null) && isCancelled()) {
            future.cancel(wasInterrupted());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String pendingToString() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public boolean set(Object obj) {
        if (obj == null) {
            obj = NULL;
        }
        if (!ATOMIC_HELPER.b(this, null, obj)) {
            return false;
        }
        c(this, false);
        return true;
    }

    public boolean setException(Throwable th) {
        th.getClass();
        if (!ATOMIC_HELPER.b(this, null, new f(th))) {
            return false;
        }
        c(this, false);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean setFuture(com.google.common.util.concurrent.ListenableFuture r6) {
        /*
            r5 = this;
            r6.getClass()
            java.lang.Object r0 = r5.value
            r1 = 0
            if (r0 != 0) goto L44
            boolean r0 = r6.isDone()
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L20
            java.lang.Object r6 = f(r6)
            com.google.common.util.concurrent.d r0 = com.google.common.util.concurrent.s.ATOMIC_HELPER
            boolean r6 = r0.b(r5, r3, r6)
            if (r6 == 0) goto L4f
            c(r5, r1)
            return r2
        L20:
            com.google.common.util.concurrent.i r0 = new com.google.common.util.concurrent.i
            r0.<init>(r5, r6)
            com.google.common.util.concurrent.d r4 = com.google.common.util.concurrent.s.ATOMIC_HELPER
            boolean r3 = r4.b(r5, r3, r0)
            if (r3 == 0) goto L42
            com.google.common.util.concurrent.h0 r1 = com.google.common.util.concurrent.h0.INSTANCE     // Catch: java.lang.Throwable -> L33
            r6.addListener(r0, r1)     // Catch: java.lang.Throwable -> L33
            return r2
        L33:
            r6 = move-exception
            com.google.common.util.concurrent.f r1 = new com.google.common.util.concurrent.f     // Catch: java.lang.Throwable -> L3a
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L3a
            goto L3c
        L3a:
            com.google.common.util.concurrent.f r1 = com.google.common.util.concurrent.f.b
        L3c:
            com.google.common.util.concurrent.d r6 = com.google.common.util.concurrent.s.ATOMIC_HELPER
            r6.b(r5, r0, r1)
            return r2
        L42:
            java.lang.Object r0 = r5.value
        L44:
            boolean r5 = r0 instanceof com.google.common.util.concurrent.e
            if (r5 == 0) goto L4f
            com.google.common.util.concurrent.e r0 = (com.google.common.util.concurrent.e) r0
            boolean r5 = r0.a
            r6.cancel(r5)
        L4f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.util.concurrent.s.setFuture(com.google.common.util.concurrent.ListenableFuture):boolean");
    }

    public String toString() {
        String strPendingToString;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            a(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.value;
            if (obj instanceof i) {
                sb.append(", setFuture=[");
                ListenableFuture listenableFuture = ((i) obj).b;
                try {
                    if (listenableFuture == this) {
                        sb.append("this future");
                    } else {
                        sb.append(listenableFuture);
                    }
                } catch (Exception e) {
                    e = e;
                    sb.append("Exception thrown from implementation: ");
                    sb.append(e.getClass());
                } catch (StackOverflowError e2) {
                    e = e2;
                    sb.append("Exception thrown from implementation: ");
                    sb.append(e.getClass());
                }
                sb.append("]");
            } else {
                try {
                    strPendingToString = pendingToString();
                    if (com.microsoft.clarity.models.display.common.b.P(strPendingToString)) {
                        strPendingToString = null;
                    }
                } catch (Exception | StackOverflowError e3) {
                    strPendingToString = "Exception thrown from implementation: " + e3.getClass();
                }
                if (strPendingToString != null) {
                    androidx.compose.material.c.z(sb, ", info=[", strPendingToString, "]");
                }
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                a(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public final Throwable tryInternalFastPathGetFailure() {
        if (!(this instanceof k)) {
            return null;
        }
        Object obj = this.value;
        if (obj instanceof f) {
            return ((f) obj).a;
        }
        return null;
    }

    public final boolean wasInterrupted() {
        Object obj = this.value;
        return (obj instanceof e) && ((e) obj).a;
    }

    public void afterDone() {
    }

    public void interruptTask() {
    }

    @Override // java.util.concurrent.Future
    public Object get() throws InterruptedException {
        Object obj;
        r rVar = r.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.value;
            if ((obj2 != null) & (!(obj2 instanceof i))) {
                return e(obj2);
            }
            r rVar2 = this.waiters;
            if (rVar2 != rVar) {
                r rVar3 = new r();
                do {
                    ATOMIC_HELPER.f(rVar3, rVar2);
                    if (ATOMIC_HELPER.c(this, rVar2, rVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.value;
                            } else {
                                g(rVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof i))));
                        return e(obj);
                    }
                    rVar2 = this.waiters;
                } while (rVar2 != rVar);
            }
            Object obj3 = this.value;
            Objects.requireNonNull(obj3);
            return e(obj3);
        }
        throw new InterruptedException();
    }
}

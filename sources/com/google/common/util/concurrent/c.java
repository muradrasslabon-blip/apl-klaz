package com.google.common.util.concurrent;

import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c extends l0 implements Runnable {
    public static final /* synthetic */ int e = 0;
    public ListenableFuture b;
    public Class c;
    public Object d;

    public c(ListenableFuture listenableFuture, Class cls, Object obj) {
        listenableFuture.getClass();
        this.b = listenableFuture;
        this.c = cls;
        obj.getClass();
        this.d = obj;
    }

    @Override // com.google.common.util.concurrent.s
    public final void afterDone() {
        maybePropagateCancellationTo(this.b);
        this.b = null;
        this.c = null;
        this.d = null;
    }

    public abstract Object h(Object obj, Throwable th);

    public abstract void i(Object obj);

    @Override // com.google.common.util.concurrent.s
    public final String pendingToString() {
        String str;
        ListenableFuture listenableFuture = this.b;
        Class cls = this.c;
        Object obj = this.d;
        String strPendingToString = super.pendingToString();
        if (listenableFuture != null) {
            str = "inputFuture=[" + listenableFuture + "], ";
        } else {
            str = "";
        }
        if (cls == null || obj == null) {
            if (strPendingToString != null) {
                return str.concat(strPendingToString);
            }
            return null;
        }
        return str + "exceptionType=[" + cls + "], fallback=[" + obj + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        ListenableFuture listenableFuture = this.b;
        Class cls = this.c;
        Object obj = this.d;
        if (((obj == null) || ((listenableFuture == null) | (cls == null))) || isCancelled()) {
            return;
        }
        this.b = null;
        try {
            th = listenableFuture instanceof s ? ((s) listenableFuture).tryInternalFastPathGetFailure() : null;
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            if (cause == null) {
                cause = new NullPointerException("Future type " + listenableFuture.getClass() + " threw " + e2.getClass() + " without a cause");
            }
            th = cause;
        } catch (Throwable th) {
            th = th;
        }
        Object objB = th == null ? r0.b(listenableFuture) : null;
        if (th == null) {
            set(objB);
            return;
        }
        if (!cls.isInstance(th)) {
            setFuture(listenableFuture);
            return;
        }
        try {
            Object objH = h(obj, th);
            this.c = null;
            this.d = null;
            i(objH);
        } catch (Throwable th2) {
            try {
                if (th2 instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                setException(th2);
            } finally {
                this.c = null;
                this.d = null;
            }
        }
    }
}

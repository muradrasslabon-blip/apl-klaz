package com.google.common.util.concurrent;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h1 extends l0 implements RunnableFuture {
    public volatile w0 b;

    public h1(Callable callable) {
        this.b = new g1(this, callable);
    }

    @Override // com.google.common.util.concurrent.s
    public final void afterDone() {
        w0 w0Var;
        super.afterDone();
        if (wasInterrupted() && (w0Var = this.b) != null) {
            w0Var.c();
        }
        this.b = null;
    }

    @Override // com.google.common.util.concurrent.s
    public final String pendingToString() {
        w0 w0Var = this.b;
        if (w0Var == null) {
            return super.pendingToString();
        }
        return "task=[" + w0Var + "]";
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        w0 w0Var = this.b;
        if (w0Var != null) {
            w0Var.run();
        }
        this.b = null;
    }
}

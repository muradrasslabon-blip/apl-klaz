package com.google.common.util.concurrent;

import com.braze.l1;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class r0 {
    public static a a(ListenableFuture listenableFuture, Class cls, b0 b0Var, Executor executor) {
        int i = c.e;
        a aVar = new a(listenableFuture, cls, b0Var);
        listenableFuture.addListener(aVar, androidx.camera.camera2.impl.y.G(executor, aVar));
        return aVar;
    }

    public static Object b(Future future) {
        Object obj;
        if (!future.isDone()) {
            l1.a(ebk.ui.base.compose.e.D("Future was expected to be done: %s", future));
            return null;
        }
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static t0 c(Exception exc) {
        exc.getClass();
        t0 t0Var = new t0();
        t0Var.setException(exc);
        return t0Var;
    }

    public static u0 d(Object obj) {
        return obj == null ? u0.b : new u0(obj);
    }

    public static ListenableFuture e(ListenableFuture listenableFuture) {
        if (listenableFuture.isDone()) {
            return listenableFuture;
        }
        q0 q0Var = new q0();
        q0Var.a = listenableFuture;
        listenableFuture.addListener(q0Var, h0.INSTANCE);
        return q0Var;
    }

    public static u f(ListenableFuture listenableFuture, com.google.common.base.f fVar, Executor executor) {
        int i = v.d;
        fVar.getClass();
        u uVar = new u(listenableFuture, fVar);
        listenableFuture.addListener(uVar, androidx.camera.camera2.impl.y.G(executor, uVar));
        return uVar;
    }

    public static t g(ListenableFuture listenableFuture, b0 b0Var, Executor executor) {
        int i = v.d;
        executor.getClass();
        t tVar = new t(listenableFuture, b0Var);
        listenableFuture.addListener(tVar, androidx.camera.camera2.impl.y.G(executor, tVar));
        return tVar;
    }
}

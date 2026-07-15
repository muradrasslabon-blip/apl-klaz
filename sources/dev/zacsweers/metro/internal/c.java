package dev.zacsweers.metro.internal;

import androidx.camera.camera2.pipe.g1;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.h;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements dev.zacsweers.metro.b, h {
    public dev.zacsweers.metro.b a;
    public volatile Object b;
    public final ReentrantLock c;

    public c(dev.zacsweers.metro.b bVar) {
        bVar.getClass();
        this.a = bVar;
        this.b = a.a;
        this.c = new ReentrantLock();
    }

    @Override // kotlin.h
    public final Object getValue() {
        Object obj = this.b;
        Object obj2 = a.a;
        if (obj != obj2) {
            return obj;
        }
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            Object objInvoke = this.b;
            if (objInvoke == obj2) {
                dev.zacsweers.metro.b bVar = this.a;
                bVar.getClass();
                objInvoke = bVar.invoke();
                Object obj3 = this.b;
                if (obj3 != obj2 && !n.d(obj3, objInvoke)) {
                    throw new IllegalStateException(("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objInvoke + ". This is likely due to a circular dependency.").toString());
                }
                this.b = objInvoke;
                this.a = null;
            }
            return objInvoke;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return getValue();
    }

    @Override // kotlin.h
    public final boolean isInitialized() {
        return this.b != a.a;
    }

    public final String toString() {
        return isInitialized() ? g1.o(this.b, "DoubleCheck(value=", ")") : "DoubleCheck(value=<not initialized>)";
    }
}

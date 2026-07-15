package androidx.camera.camera2.pipe.core;

import androidx.camera.camera2.adapter.v0;
import androidx.camera.core.impl.l2;
import androidx.camera.core.impl.u1;
import androidx.camera.core.impl.v1;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.b0;
import kotlinx.coroutines.d2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class r implements v1 {
    public Object d;
    public Object a = new Object();
    public int b = 0;
    public boolean c = false;
    public Object e = new HashMap();
    public Object f = new CopyOnWriteArraySet();

    public r(Object obj) {
        this.d = new AtomicReference(obj);
    }

    @Override // androidx.camera.core.impl.v1
    public ListenableFuture a() {
        Object obj = ((AtomicReference) this.d).get();
        return obj instanceof androidx.camera.core.impl.m ? new androidx.camera.core.impl.utils.futures.i(null, 1) : androidx.camera.core.impl.utils.futures.g.c(obj);
    }

    @Override // androidx.camera.core.impl.v1
    public void b(Executor executor, u1 u1Var) {
        l2 l2Var;
        synchronized (this.a) {
            f(u1Var);
            l2Var = new l2((AtomicReference) this.d, executor, u1Var);
            ((HashMap) this.e).put(u1Var, l2Var);
            ((CopyOnWriteArraySet) this.f).add(l2Var);
        }
        l2Var.a(0);
    }

    @Override // androidx.camera.core.impl.v1
    public void c(u1 u1Var) {
        synchronized (this.a) {
            f(u1Var);
        }
    }

    public boolean d(int i, int i2) {
        androidx.compose.runtime.collection.b bVar = (androidx.compose.runtime.collection.b) this.e;
        int i3 = this.b;
        androidx.compose.ui.p pVar = (androidx.compose.ui.p) bVar.a[i + i3];
        androidx.compose.ui.p pVar2 = (androidx.compose.ui.p) ((androidx.compose.runtime.collection.b) this.a).a[i3 + i2];
        return kotlin.jvm.internal.n.d(pVar, pVar2) || pVar.getClass() == pVar2.getClass();
    }

    public void e() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    return;
                }
                this.c = true;
                d2 d2Var = (d2) this.f;
                Continuation continuation = null;
                if (d2Var != null) {
                    d2Var.g(null);
                }
                this.f = null;
                b0.w((a0) this.d, null, null, new v0(this, continuation, 6), 3);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void f(u1 u1Var) {
        l2 l2Var = (l2) ((HashMap) this.e).remove(u1Var);
        if (l2Var != null) {
            l2Var.c.set(false);
            ((CopyOnWriteArraySet) this.f).remove(l2Var);
        }
    }

    public void g(Object obj) {
        Iterator it;
        int i;
        synchronized (this.a) {
            try {
                if (Objects.equals(((AtomicReference) this.d).getAndSet(obj), obj)) {
                    return;
                }
                int i2 = this.b + 1;
                this.b = i2;
                if (this.c) {
                    return;
                }
                this.c = true;
                Iterator it2 = ((CopyOnWriteArraySet) this.f).iterator();
                while (true) {
                    if (it2.hasNext()) {
                        ((l2) it2.next()).a(i2);
                    } else {
                        synchronized (this.a) {
                            try {
                                if (this.b == i2) {
                                    this.c = false;
                                    return;
                                } else {
                                    it = ((CopyOnWriteArraySet) this.f).iterator();
                                    i = this.b;
                                }
                            } finally {
                            }
                        }
                        it2 = it;
                        i2 = i;
                    }
                }
            } finally {
            }
        }
    }
}

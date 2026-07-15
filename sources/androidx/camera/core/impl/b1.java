package androidx.camera.core.impl;

import android.util.Log;
import android.util.Size;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b1 {
    public static final boolean k;
    public static final AtomicInteger l;
    public static final AtomicInteger m;
    public final Object a = new Object();
    public int b = 0;
    public boolean c = false;
    public androidx.concurrent.futures.i d;
    public final androidx.concurrent.futures.l e;
    public androidx.concurrent.futures.i f;
    public final androidx.concurrent.futures.l g;
    public final Size h;
    public final int i;
    public Class j;

    static {
        new Size(0, 0);
        k = androidx.camera.core.c.G("DeferrableSurface");
        l = new AtomicInteger(0);
        m = new AtomicInteger(0);
    }

    public b1(int i, Size size) {
        final int i2 = 0;
        this.h = size;
        this.i = i;
        androidx.concurrent.futures.l lVarH = coil3.network.g.H(new androidx.concurrent.futures.j(this) { // from class: androidx.camera.core.impl.a1
            public final /* synthetic */ b1 b;

            {
                this.b = this;
            }

            @Override // androidx.concurrent.futures.j
            public final Object attachCompleter(androidx.concurrent.futures.i iVar) {
                int i3 = i2;
                b1 b1Var = this.b;
                switch (i3) {
                    case 0:
                        synchronized (b1Var.a) {
                            b1Var.d = iVar;
                            break;
                        }
                        return "DeferrableSurface-termination(" + b1Var + ")";
                    default:
                        synchronized (b1Var.a) {
                            b1Var.f = iVar;
                            break;
                        }
                        return "DeferrableSurface-close(" + b1Var + ")";
                }
            }
        });
        this.e = lVarH;
        final int i3 = 1;
        this.g = coil3.network.g.H(new androidx.concurrent.futures.j(this) { // from class: androidx.camera.core.impl.a1
            public final /* synthetic */ b1 b;

            {
                this.b = this;
            }

            @Override // androidx.concurrent.futures.j
            public final Object attachCompleter(androidx.concurrent.futures.i iVar) {
                int i32 = i3;
                b1 b1Var = this.b;
                switch (i32) {
                    case 0:
                        synchronized (b1Var.a) {
                            b1Var.d = iVar;
                            break;
                        }
                        return "DeferrableSurface-termination(" + b1Var + ")";
                    default:
                        synchronized (b1Var.a) {
                            b1Var.f = iVar;
                            break;
                        }
                        return "DeferrableSurface-close(" + b1Var + ")";
                }
            }
        });
        if (androidx.camera.core.c.G("DeferrableSurface")) {
            e(m.incrementAndGet(), l.get(), "Surface created");
            lVarH.b.addListener(new androidx.activity.d(25, this, Log.getStackTraceString(new Exception())), com.akamai.botman.a.C());
        }
    }

    public void a() {
        androidx.concurrent.futures.i iVar;
        synchronized (this.a) {
            try {
                if (this.c) {
                    iVar = null;
                } else {
                    this.c = true;
                    this.f.b(null);
                    if (this.b == 0) {
                        iVar = this.d;
                        this.d = null;
                    } else {
                        iVar = null;
                    }
                    if (androidx.camera.core.c.G("DeferrableSurface")) {
                        toString();
                        androidx.camera.core.c.t("DeferrableSurface");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (iVar != null) {
            iVar.b(null);
        }
    }

    public final void b() {
        androidx.concurrent.futures.i iVar;
        synchronized (this.a) {
            try {
                int i = this.b;
                if (i == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                int i2 = i - 1;
                this.b = i2;
                if (i2 == 0 && this.c) {
                    iVar = this.d;
                    this.d = null;
                } else {
                    iVar = null;
                }
                if (androidx.camera.core.c.G("DeferrableSurface")) {
                    toString();
                    androidx.camera.core.c.t("DeferrableSurface");
                    if (this.b == 0) {
                        e(m.get(), l.decrementAndGet(), "Surface no longer in use");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (iVar != null) {
            iVar.b(null);
        }
    }

    public final ListenableFuture c() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    return new androidx.camera.core.impl.utils.futures.i(new DeferrableSurface$SurfaceClosedException("DeferrableSurface already closed.", this), 1);
                }
                return f();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        synchronized (this.a) {
            try {
                int i = this.b;
                if (i == 0 && this.c) {
                    throw new DeferrableSurface$SurfaceClosedException("Cannot begin use on a closed surface.", this);
                }
                this.b = i + 1;
                if (androidx.camera.core.c.G("DeferrableSurface")) {
                    if (this.b == 1) {
                        e(m.get(), l.incrementAndGet(), "New surface in use");
                    }
                    toString();
                    androidx.camera.core.c.t("DeferrableSurface");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(int i, int i2, String str) {
        if (!k && androidx.camera.core.c.G("DeferrableSurface")) {
            androidx.camera.core.c.t("DeferrableSurface");
        }
        toString();
        androidx.camera.core.c.t("DeferrableSurface");
    }

    public abstract ListenableFuture f();
}

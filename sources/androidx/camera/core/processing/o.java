package androidx.camera.core.processing;

import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.impl.DeferrableSurface$SurfaceClosedException;
import androidx.camera.core.impl.i0;
import androidx.camera.core.impl.utils.t;
import androidx.camera.core.n1;
import androidx.camera.core.q1;
import androidx.camera.core.s1;
import androidx.camera.core.t1;
import androidx.core.util.Consumer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class o {
    public final int a;
    public final Matrix b;
    public final boolean c;
    public final Rect d;
    public final boolean e;
    public final int f;
    public final androidx.camera.core.impl.n g;
    public int h;
    public int i;
    public t1 k;
    public n l;
    public boolean j = false;
    public final HashSet m = new HashSet();
    public boolean n = false;
    public final ArrayList o = new ArrayList();

    public o(int i, int i2, androidx.camera.core.impl.n nVar, Matrix matrix, boolean z, Rect rect, int i3, int i4, boolean z2) {
        this.f = i;
        this.a = i2;
        this.g = nVar;
        this.b = matrix;
        this.c = z;
        this.d = rect;
        this.i = i3;
        this.h = i4;
        this.e = z2;
        this.l = new n(i2, nVar.a);
    }

    public final void a(Runnable runnable) {
        com.adyen.checkout.components.core.internal.util.a.t();
        b();
        this.m.add(runnable);
    }

    public final void b() {
        androidx.core.util.e.g("Edge is already closed.", !this.n);
    }

    public final void c() {
        com.adyen.checkout.components.core.internal.util.a.t();
        this.l.a();
        this.n = true;
        this.o.clear();
        this.m.clear();
    }

    public final t1 d(i0 i0Var, boolean z) {
        com.adyen.checkout.components.core.internal.util.a.t();
        b();
        androidx.camera.core.impl.n nVar = this.g;
        t1 t1Var = new t1(nVar.a, i0Var, z, nVar.c, nVar.d, nVar.e, new j(this, 0));
        try {
            q1 q1Var = t1Var.m;
            n nVar2 = this.l;
            Objects.requireNonNull(nVar2);
            if (nVar2.g(q1Var, new i(nVar2, 1))) {
                androidx.camera.core.impl.utils.futures.g.d(nVar2.e).addListener(new k(q1Var, 0), com.akamai.botman.a.C());
            }
            this.k = t1Var;
            f();
            return t1Var;
        } catch (DeferrableSurface$SurfaceClosedException e) {
            throw new AssertionError("Surface is somehow already closed", e);
        } catch (RuntimeException e2) {
            t1Var.c();
            throw e2;
        }
    }

    public final void e() {
        boolean z;
        com.adyen.checkout.components.core.internal.util.a.t();
        b();
        n nVar = this.l;
        nVar.getClass();
        com.adyen.checkout.components.core.internal.util.a.t();
        if (nVar.p == null) {
            synchronized (nVar.a) {
                z = nVar.c;
            }
            if (!z) {
                return;
            }
        }
        this.j = false;
        this.l.a();
        this.l = new n(this.a, this.g.a);
        Iterator it = this.m.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    public final void f() {
        s1 s1Var;
        Executor executor;
        com.adyen.checkout.components.core.internal.util.a.t();
        androidx.camera.core.j jVar = new androidx.camera.core.j(this.d, this.i, this.h, this.c, this.b, this.e);
        t1 t1Var = this.k;
        if (t1Var != null) {
            synchronized (t1Var.a) {
                t1Var.n = jVar;
                s1Var = t1Var.o;
                executor = t1Var.p;
            }
            if (s1Var != null && executor != null) {
                executor.execute(new n1(s1Var, jVar, 1));
            }
        }
        Iterator it = this.o.iterator();
        while (it.hasNext()) {
            ((Consumer) it.next()).accept(jVar);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SurfaceEdge{targets=");
        sb.append(this.f);
        sb.append(", format=");
        sb.append(this.a);
        sb.append(", resolution=");
        sb.append(this.g.a);
        sb.append(", cropRect=");
        sb.append(this.d);
        sb.append(", rotationDegrees=");
        sb.append(this.i);
        sb.append(", mirroring=");
        sb.append(this.e);
        sb.append(", sensorToBufferTransform= ");
        Matrix matrix = this.b;
        sb.append(matrix);
        sb.append(", rotationInTransform= ");
        sb.append(t.b(matrix));
        sb.append(", isMirrorInTransform= ");
        sb.append(t.f(matrix));
        sb.append(", isClosed=");
        return androidx.appcompat.app.s.x(sb, this.n, '}');
    }
}

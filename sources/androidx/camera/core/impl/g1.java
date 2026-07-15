package androidx.camera.core.impl;

import android.graphics.Rect;
import android.util.Range;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g1 implements g0 {
    public final g0 a;

    public g1(g0 g0Var) {
        this.a = g0Var;
    }

    @Override // androidx.camera.core.impl.g0
    public final void B(Executor executor, androidx.camera.view.g gVar) {
        this.a.B(executor, gVar);
    }

    @Override // androidx.camera.core.impl.g0
    public final boolean C() {
        return this.a.C();
    }

    @Override // androidx.camera.core.impl.g0
    public final v2 E() {
        return this.a.E();
    }

    @Override // androidx.camera.core.p
    public final String I() {
        return this.a.I();
    }

    @Override // androidx.camera.core.p
    public int M(int i) {
        return this.a.M(i);
    }

    @Override // androidx.camera.core.impl.g0
    public final d1 R() {
        return this.a.R();
    }

    @Override // androidx.camera.core.impl.g0
    public final List T() {
        return this.a.T();
    }

    @Override // androidx.camera.core.p
    public androidx.lifecycle.j0 V() {
        return this.a.V();
    }

    @Override // androidx.camera.core.impl.g0
    public final Set W() {
        return this.a.W();
    }

    @Override // androidx.camera.core.impl.g0
    public boolean Z() {
        return this.a.Z();
    }

    @Override // androidx.camera.core.impl.g0
    public final Set a() {
        return this.a.a();
    }

    @Override // androidx.camera.core.p
    public final androidx.lifecycle.j0 b() {
        return this.a.b();
    }

    @Override // androidx.camera.core.p
    public int c() {
        return this.a.c();
    }

    @Override // androidx.camera.core.impl.g0
    public final boolean e() {
        return this.a.e();
    }

    @Override // androidx.camera.core.impl.g0
    public String f() {
        return this.a.f();
    }

    @Override // androidx.camera.core.impl.g0
    public final Rect g() {
        return this.a.g();
    }

    @Override // androidx.camera.core.p
    public final int h() {
        return this.a.h();
    }

    @Override // androidx.camera.core.impl.g0
    public final Object i() {
        return this.a.i();
    }

    @Override // androidx.camera.core.impl.g0
    public final b2 j() {
        return this.a.j();
    }

    @Override // androidx.camera.core.impl.g0
    public final List k(int i) {
        return this.a.k(i);
    }

    @Override // androidx.camera.core.impl.g0
    public final Set l() {
        return this.a.l();
    }

    @Override // androidx.camera.core.impl.g0
    public final void n(p pVar) {
        this.a.n(pVar);
    }

    @Override // androidx.camera.core.impl.g0
    public boolean q() {
        return this.a.q();
    }

    @Override // androidx.camera.core.p
    public androidx.lifecycle.j0 s() {
        return this.a.s();
    }

    @Override // androidx.camera.core.impl.g0
    public final void t(com.google.firebase.messaging.t tVar) {
        this.a.t(tVar);
    }

    @Override // androidx.camera.core.impl.g0
    public g0 u() {
        return this.a.u();
    }

    @Override // androidx.camera.core.impl.g0
    public final List z(Range range) {
        return this.a.z(range);
    }
}

package androidx.compose.runtime;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class p extends v {
    public final long a;
    public final boolean b;
    public final boolean c;
    public HashSet d;
    public final LinkedHashSet e = new LinkedHashSet();
    public final b1 f = new ParcelableSnapshotMutableState(androidx.compose.runtime.internal.g.d, g.e);
    public final /* synthetic */ r g;

    public p(r rVar, long j, boolean z, boolean z2, com.airbnb.lottie.network.c cVar) {
        this.g = rVar;
        this.a = j;
        this.b = z;
        this.c = z2;
    }

    @Override // androidx.compose.runtime.v
    public final void a(y yVar, Function2 function2) {
        this.g.b.a(yVar, function2);
    }

    @Override // androidx.compose.runtime.v
    public final androidx.collection.s0 b(y yVar, androidx.compose.ui.graphics.colorspace.c cVar, Function2 function2) {
        return this.g.b.b(yVar, cVar, function2);
    }

    @Override // androidx.compose.runtime.v
    public final void c(a1 a1Var) {
        this.g.b.c(a1Var);
    }

    @Override // androidx.compose.runtime.v
    public final void d() {
        r rVar = this.g;
        rVar.A--;
    }

    @Override // androidx.compose.runtime.v
    public final boolean e() {
        return this.g.b.e();
    }

    @Override // androidx.compose.runtime.v
    public final boolean f() {
        return this.b;
    }

    @Override // androidx.compose.runtime.v
    public final boolean g() {
        return this.c;
    }

    @Override // androidx.compose.runtime.v
    public final long h() {
        return this.a;
    }

    @Override // androidx.compose.runtime.v
    public final u i() {
        return this.g.h;
    }

    @Override // androidx.compose.runtime.v
    public final androidx.compose.runtime.internal.g j() {
        return (androidx.compose.runtime.internal.g) ((o2) this.f).getValue();
    }

    @Override // androidx.compose.runtime.v
    public final kotlin.coroutines.f k() {
        return this.g.b.k();
    }

    @Override // androidx.compose.runtime.v
    public final boolean l() {
        return this.g.b.l();
    }

    @Override // androidx.compose.runtime.v
    public final void m(a1 a1Var) {
        this.g.b.m(a1Var);
    }

    @Override // androidx.compose.runtime.v
    public final void n(y yVar) {
        r rVar = this.g;
        rVar.b.n(rVar.h);
        rVar.b.n(yVar);
    }

    @Override // androidx.compose.runtime.v
    public final void o(a1 a1Var, z0 z0Var, d dVar) {
        this.g.b.o(a1Var, z0Var, dVar);
    }

    @Override // androidx.compose.runtime.v
    public final z0 p(a1 a1Var) {
        return this.g.b.p(a1Var);
    }

    @Override // androidx.compose.runtime.v
    public final androidx.collection.s0 q(y yVar, androidx.compose.ui.graphics.colorspace.c cVar, androidx.collection.s0 s0Var) {
        return this.g.b.q(yVar, cVar, s0Var);
    }

    @Override // androidx.compose.runtime.v
    public final void r(Set set) {
        HashSet hashSet = this.d;
        if (hashSet == null) {
            hashSet = new HashSet();
            this.d = hashSet;
        }
        hashSet.add(set);
    }

    @Override // androidx.compose.runtime.v
    public final void s(r rVar) {
        this.e.add(rVar);
    }

    @Override // androidx.compose.runtime.v
    public final void t(p1 p1Var) {
        this.g.b.t(p1Var);
    }

    @Override // androidx.compose.runtime.v
    public final void u(y yVar) {
        this.g.b.u(yVar);
    }

    @Override // androidx.compose.runtime.v
    public final h v(androidx.compose.animation.b0 b0Var) {
        return this.g.b.v(b0Var);
    }

    @Override // androidx.compose.runtime.v
    public final void w() {
        this.g.A++;
    }

    @Override // androidx.compose.runtime.v
    public final void x(Composer composer) {
        HashSet<Set> hashSet = this.d;
        if (hashSet != null) {
            for (Set set : hashSet) {
                composer.getClass();
                set.remove(((r) composer).A());
            }
        }
        kotlin.jvm.internal.n0.a(this.e).remove(composer);
    }

    @Override // androidx.compose.runtime.v
    public final void y(y yVar) {
        this.g.b.y(yVar);
    }

    public final void z() {
        LinkedHashSet<r> linkedHashSet = this.e;
        if (linkedHashSet.isEmpty()) {
            return;
        }
        HashSet hashSet = this.d;
        if (hashSet != null) {
            for (r rVar : linkedHashSet) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ((Set) it.next()).remove(rVar.A());
                }
            }
        }
        linkedHashSet.clear();
    }
}

package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.layout.d2;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class l0 implements androidx.compose.ui.layout.y0 {
    public final f0 a;
    public final d2 b;
    public final g0 c;
    public final androidx.collection.c0 d;

    public l0(f0 f0Var, d2 d2Var) {
        this.a = f0Var;
        this.b = d2Var;
        this.c = (g0) f0Var.b.invoke();
        androidx.collection.p.a();
        this.d = new androidx.collection.c0();
    }

    @Override // androidx.compose.ui.unit.c
    public final float A0() {
        return this.b.A0();
    }

    @Override // androidx.compose.ui.unit.c
    public final float B0(float f) {
        return this.b.B0(f);
    }

    @Override // androidx.compose.ui.unit.c
    public final long D(float f) {
        return this.b.D(f);
    }

    @Override // androidx.compose.ui.unit.c
    public final int G0(long j) {
        return this.b.G0(j);
    }

    @Override // androidx.compose.ui.layout.y0
    public final androidx.compose.ui.layout.x0 H0(int i, int i2, Map map, Function1 function1, Function1 function12) {
        return this.b.H0(i, i2, map, function1, function12);
    }

    @Override // androidx.compose.ui.unit.c
    public final long L0(long j) {
        return this.b.L0(j);
    }

    @Override // androidx.compose.ui.layout.t
    public final boolean N() {
        return this.b.N();
    }

    @Override // androidx.compose.ui.unit.c
    public final int X(float f) {
        return this.b.X(f);
    }

    @Override // androidx.compose.ui.unit.c
    public final float Z(long j) {
        return this.b.Z(j);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final List a(int i) {
        androidx.collection.c0 c0Var = this.d;
        List list = (List) c0Var.b(i);
        if (list != null) {
            return list;
        }
        g0 g0Var = this.c;
        Object objD = g0Var.d(i);
        List listN = this.b.n(objD, this.a.a(i, objD, g0Var.b(i)));
        c0Var.i(i, listN);
        return listN;
    }

    @Override // androidx.compose.ui.unit.c
    public final float c() {
        return this.b.c();
    }

    @Override // androidx.compose.ui.layout.t
    public final androidx.compose.ui.unit.m getLayoutDirection() {
        return this.b.getLayoutDirection();
    }

    @Override // androidx.compose.ui.layout.y0
    public final androidx.compose.ui.layout.x0 m0(int i, int i2, Map map, Function1 function1) {
        return this.b.m0(i, i2, map, function1);
    }

    @Override // androidx.compose.ui.unit.c
    public final long r(float f) {
        return this.b.r(f);
    }

    @Override // androidx.compose.ui.unit.c
    public final long s(long j) {
        return this.b.s(j);
    }

    @Override // androidx.compose.ui.unit.c
    public final float v0(int i) {
        return this.b.v0(i);
    }

    @Override // androidx.compose.ui.unit.c
    public final float w(long j) {
        return this.b.w(j);
    }

    @Override // androidx.compose.ui.unit.c
    public final float x0(float f) {
        return this.b.x0(f);
    }
}

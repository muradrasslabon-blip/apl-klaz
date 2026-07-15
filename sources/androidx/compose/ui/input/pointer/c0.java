package androidx.compose.ui.input.pointer;

import androidx.compose.ui.node.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c0 extends b1 {
    public final androidx.compose.ui.node.n a;

    public c0(androidx.compose.ui.node.n nVar) {
        this.a = nVar;
    }

    @Override // androidx.compose.ui.node.b1
    public final androidx.compose.ui.q c() {
        return new d0(androidx.compose.foundation.text.r.c, this.a);
    }

    @Override // androidx.compose.ui.node.b1
    public final void e(androidx.compose.ui.q qVar) {
        d0 d0Var = (d0) qVar;
        a aVar = androidx.compose.foundation.text.r.c;
        if (!kotlin.jvm.internal.n.d(d0Var.p, aVar)) {
            d0Var.p = aVar;
            if (d0Var.q) {
                d0Var.g1();
            }
        }
        d0Var.o = this.a;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        a aVar = androidx.compose.foundation.text.r.c;
        return aVar.equals(aVar) && kotlin.jvm.internal.n.d(this.a, c0Var.a);
    }

    public final int hashCode() {
        int iE = androidx.appcompat.app.s.e(1022 * 31, 31, false);
        androidx.compose.ui.node.n nVar = this.a;
        return iE + (nVar != null ? nVar.hashCode() : 0);
    }

    public final String toString() {
        return "StylusHoverIconModifierElement(icon=" + androidx.compose.foundation.text.r.c + ", overrideDescendants=false, touchBoundsExpansion=" + this.a + ')';
    }
}

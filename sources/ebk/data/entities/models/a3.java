package ebk.data.entities.models;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a3 implements e0 {
    @Override // ebk.data.entities.models.e0
    public final ClickableOptionsMapWrapper a() {
        return new ClickableOptionsMapWrapper(new LinkedHashMap());
    }

    @Override // ebk.data.entities.models.e0
    public final Set b() {
        return new HashSet(kotlin.collections.g0.a);
    }

    @Override // ebk.data.entities.models.e0
    public final boolean contains(String str) {
        return false;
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
        if (!(obj instanceof a3)) {
            return false;
        }
        kotlin.collections.h0 h0Var = kotlin.collections.h0.a;
        return h0Var.equals(h0Var);
    }

    public final int hashCode() {
        return 0;
    }

    public final String toString() {
        return "SimpleCategoryMetadata(attributeRules=" + kotlin.collections.h0.a + ")";
    }
}

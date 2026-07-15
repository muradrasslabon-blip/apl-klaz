package org.prebid.mobile;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class Host {
    private static final /* synthetic */ Host[] $VALUES;
    public static final Host CUSTOM;
    private String url;

    /* JADX INFO: Fake field, exist only in values array */
    Host EF0;

    static {
        Host host = new Host("CUSTOM", 0);
        host.url = "";
        CUSTOM = host;
        $VALUES = new Host[]{host};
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
    public static Host a(String str) {
        Host host = CUSTOM;
        if (host.equals(host)) {
            host.url = str;
        }
        return host;
    }

    public static Host valueOf(String str) {
        return (Host) Enum.valueOf(Host.class, str);
    }

    public static Host[] values() {
        return (Host[]) $VALUES.clone();
    }

    public final String b() {
        return this.url;
    }
}

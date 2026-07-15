package androidx.constraintlayout.core.widgets;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class f {
    private static final /* synthetic */ f[] $VALUES;
    public static final f FIXED;
    public static final f MATCH_CONSTRAINT;
    public static final f MATCH_PARENT;
    public static final f WRAP_CONTENT;

    static {
        f fVar = new f("FIXED", 0);
        FIXED = fVar;
        f fVar2 = new f("WRAP_CONTENT", 1);
        WRAP_CONTENT = fVar2;
        f fVar3 = new f("MATCH_CONSTRAINT", 2);
        MATCH_CONSTRAINT = fVar3;
        f fVar4 = new f("MATCH_PARENT", 3);
        MATCH_PARENT = fVar4;
        $VALUES = new f[]{fVar, fVar2, fVar3, fVar4};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) $VALUES.clone();
    }
}

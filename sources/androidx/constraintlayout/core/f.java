package androidx.constraintlayout.core;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class f {
    private static final /* synthetic */ f[] $VALUES;
    public static final f CONSTANT;
    public static final f ERROR;
    public static final f SLACK;
    public static final f UNKNOWN;
    public static final f UNRESTRICTED;

    static {
        f fVar = new f("UNRESTRICTED", 0);
        UNRESTRICTED = fVar;
        f fVar2 = new f("CONSTANT", 1);
        CONSTANT = fVar2;
        f fVar3 = new f("SLACK", 2);
        SLACK = fVar3;
        f fVar4 = new f("ERROR", 3);
        ERROR = fVar4;
        f fVar5 = new f("UNKNOWN", 4);
        UNKNOWN = fVar5;
        $VALUES = new f[]{fVar, fVar2, fVar3, fVar4, fVar5};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) $VALUES.clone();
    }
}

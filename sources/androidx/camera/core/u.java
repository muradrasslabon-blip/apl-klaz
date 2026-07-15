package androidx.camera.core;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class u {
    private static final /* synthetic */ u[] $VALUES;
    public static final u INITIALIZED;
    public static final u INITIALIZING;
    public static final u INITIALIZING_ERROR;
    public static final u SHUTDOWN;
    public static final u UNINITIALIZED;

    static {
        u uVar = new u("UNINITIALIZED", 0);
        UNINITIALIZED = uVar;
        u uVar2 = new u("INITIALIZING", 1);
        INITIALIZING = uVar2;
        u uVar3 = new u("INITIALIZING_ERROR", 2);
        INITIALIZING_ERROR = uVar3;
        u uVar4 = new u("INITIALIZED", 3);
        INITIALIZED = uVar4;
        u uVar5 = new u("SHUTDOWN", 4);
        SHUTDOWN = uVar5;
        $VALUES = new u[]{uVar, uVar2, uVar3, uVar4, uVar5};
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) $VALUES.clone();
    }
}

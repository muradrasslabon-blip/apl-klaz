package tSRLqt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class x {
    public static final x DESTROYED;
    public static final x FINISHED;
    public static int IBq = 5475;
    public static final x INIT;
    private static final /* synthetic */ x[] NTHfZX;
    public static final x RUNNING;

    static {
        x xVar = new x(j1.a("hSQ["), 0);
        INIT = xVar;
        x xVar2 = new x(j1.a("sHVA|Lf"), 1);
        RUNNING = xVar2;
        x xVar3 = new x(j1.a("gTVFfJdg"), 2);
        FINISHED = xVar3;
        x xVar4 = new x(j1.a("eXK[gMxfn"), 3);
        DESTROYED = xVar4;
        NTHfZX = new x[]{xVar, xVar2, xVar3, xVar4};
    }

    public static x valueOf(String str) {
        return (x) Enum.valueOf(x.class, str);
    }

    public static x[] values() {
        return (x[]) NTHfZX.clone();
    }
}

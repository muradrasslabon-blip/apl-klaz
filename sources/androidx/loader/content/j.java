package androidx.loader.content;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class j {
    private static final /* synthetic */ j[] $VALUES;
    public static final j FINISHED;
    public static final j PENDING;
    public static final j RUNNING;

    static {
        j jVar = new j("PENDING", 0);
        PENDING = jVar;
        j jVar2 = new j("RUNNING", 1);
        RUNNING = jVar2;
        j jVar3 = new j("FINISHED", 2);
        FINISHED = jVar3;
        $VALUES = new j[]{jVar, jVar2, jVar3};
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) $VALUES.clone();
    }
}

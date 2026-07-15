package androidx.compose.material3.tokens;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class u {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ u[] $VALUES;
    public static final u DefaultEffects;
    public static final u DefaultSpatial;
    public static final u FastEffects;
    public static final u FastSpatial;
    public static final u SlowEffects;
    public static final u SlowSpatial;

    static {
        u uVar = new u("DefaultSpatial", 0);
        DefaultSpatial = uVar;
        u uVar2 = new u("FastSpatial", 1);
        FastSpatial = uVar2;
        u uVar3 = new u("SlowSpatial", 2);
        SlowSpatial = uVar3;
        u uVar4 = new u("DefaultEffects", 3);
        DefaultEffects = uVar4;
        u uVar5 = new u("FastEffects", 4);
        FastEffects = uVar5;
        u uVar6 = new u("SlowEffects", 5);
        SlowEffects = uVar6;
        u[] uVarArr = {uVar, uVar2, uVar3, uVar4, uVar5, uVar6};
        $VALUES = uVarArr;
        $ENTRIES = new kotlin.enums.b(uVarArr);
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) $VALUES.clone();
    }
}

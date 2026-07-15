package androidx.compose.ui.node;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class u {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ u[] $VALUES;
    public static final u LookaheadMeasurement;
    public static final u LookaheadPlacement;
    public static final u Measurement;
    public static final u Placement;

    static {
        u uVar = new u("LookaheadMeasurement", 0);
        LookaheadMeasurement = uVar;
        u uVar2 = new u("LookaheadPlacement", 1);
        LookaheadPlacement = uVar2;
        u uVar3 = new u("Measurement", 2);
        Measurement = uVar3;
        u uVar4 = new u("Placement", 3);
        Placement = uVar4;
        u[] uVarArr = {uVar, uVar2, uVar3, uVar4};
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

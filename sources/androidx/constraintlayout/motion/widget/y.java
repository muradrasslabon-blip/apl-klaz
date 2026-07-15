package androidx.constraintlayout.motion.widget;

import ebk.data.entities.models.ad.a8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class y {
    private static final /* synthetic */ y[] $VALUES;
    public static final y FINISHED;
    public static final y MOVING;
    public static final y SETUP;
    public static final y UNDEFINED;

    static {
        y yVar = new y(a8.BACKEND_DEFINITION_UNDEFINED_1, 0);
        UNDEFINED = yVar;
        y yVar2 = new y("SETUP", 1);
        SETUP = yVar2;
        y yVar3 = new y("MOVING", 2);
        MOVING = yVar3;
        y yVar4 = new y("FINISHED", 3);
        FINISHED = yVar4;
        $VALUES = new y[]{yVar, yVar2, yVar3, yVar4};
    }

    public static y valueOf(String str) {
        return (y) Enum.valueOf(y.class, str);
    }

    public static y[] values() {
        return (y[]) $VALUES.clone();
    }
}

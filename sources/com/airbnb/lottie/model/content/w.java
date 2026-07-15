package com.airbnb.lottie.model.content;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class w {
    private static final /* synthetic */ w[] $VALUES;
    public static final w BEVEL;
    public static final w MITER;
    public static final w ROUND;

    static {
        w wVar = new w("MITER", 0);
        MITER = wVar;
        w wVar2 = new w("ROUND", 1);
        ROUND = wVar2;
        w wVar3 = new w("BEVEL", 2);
        BEVEL = wVar3;
        $VALUES = new w[]{wVar, wVar2, wVar3};
    }

    public static w valueOf(String str) {
        return (w) Enum.valueOf(w.class, str);
    }

    public static w[] values() {
        return (w[]) $VALUES.clone();
    }
}

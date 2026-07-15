package com.airbnb.lottie;

import ebk.data.entities.models.search.SavedSearch;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class x {
    private static final /* synthetic */ x[] $VALUES;
    public static final x NONE;
    public static final x PLAY;
    public static final x RESUME;

    static {
        x xVar = new x(SavedSearch.PUSH_TARGET_NONE, 0);
        NONE = xVar;
        x xVar2 = new x("PLAY", 1);
        PLAY = xVar2;
        x xVar3 = new x("RESUME", 2);
        RESUME = xVar3;
        $VALUES = new x[]{xVar, xVar2, xVar3};
    }

    public static x valueOf(String str) {
        return (x) Enum.valueOf(x.class, str);
    }

    public static x[] values() {
        return (x[]) $VALUES.clone();
    }
}

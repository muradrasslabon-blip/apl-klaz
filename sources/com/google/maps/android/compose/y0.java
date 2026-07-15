package com.google.maps.android.compose;

import ebk.data.entities.models.search.SavedSearch;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class y0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ y0[] $VALUES;
    public static final y0 HYBRID;
    public static final y0 NONE;
    public static final y0 NORMAL;
    public static final y0 SATELLITE;
    public static final y0 TERRAIN;
    private final int value;

    static {
        y0 y0Var = new y0(SavedSearch.PUSH_TARGET_NONE, 0, 0);
        NONE = y0Var;
        y0 y0Var2 = new y0("NORMAL", 1, 1);
        NORMAL = y0Var2;
        y0 y0Var3 = new y0("SATELLITE", 2, 2);
        SATELLITE = y0Var3;
        y0 y0Var4 = new y0("TERRAIN", 3, 3);
        TERRAIN = y0Var4;
        y0 y0Var5 = new y0("HYBRID", 4, 4);
        HYBRID = y0Var5;
        y0[] y0VarArr = {y0Var, y0Var2, y0Var3, y0Var4, y0Var5};
        $VALUES = y0VarArr;
        $ENTRIES = new kotlin.enums.b(y0VarArr);
    }

    public y0(String str, int i, int i2) {
        this.value = i2;
    }

    public static y0 valueOf(String str) {
        return (y0) Enum.valueOf(y0.class, str);
    }

    public static y0[] values() {
        return (y0[]) $VALUES.clone();
    }

    public final int a() {
        return this.value;
    }
}

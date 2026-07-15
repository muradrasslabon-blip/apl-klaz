package com.google.maps.android.compose;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class p {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ p[] $VALUES;
    public static final p DARK;
    public static final p FOLLOW_SYSTEM;
    public static final p LIGHT;
    private final int value;

    static {
        p pVar = new p("LIGHT", 0, 0);
        LIGHT = pVar;
        p pVar2 = new p("DARK", 1, 1);
        DARK = pVar2;
        p pVar3 = new p("FOLLOW_SYSTEM", 2, 2);
        FOLLOW_SYSTEM = pVar3;
        p[] pVarArr = {pVar, pVar2, pVar3};
        $VALUES = pVarArr;
        $ENTRIES = new kotlin.enums.b(pVarArr);
    }

    public p(String str, int i, int i2) {
        this.value = i2;
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) $VALUES.clone();
    }

    public final int a() {
        return this.value;
    }
}

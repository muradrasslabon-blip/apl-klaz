package com.adyen.checkout.card.internal.ui.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class s {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ s[] $VALUES;
    public static final s ACCEL;
    public static final r Companion;
    public static final s NYCE;
    public static final s PULSE;
    public static final s STAR;
    private final String txVariant;

    static {
        s sVar = new s("ACCEL", 0, "accel");
        ACCEL = sVar;
        s sVar2 = new s("PULSE", 1, "pulse");
        PULSE = sVar2;
        s sVar3 = new s("STAR", 2, "star");
        STAR = sVar3;
        s sVar4 = new s("NYCE", 3, "nyce");
        NYCE = sVar4;
        s[] sVarArr = {sVar, sVar2, sVar3, sVar4};
        $VALUES = sVarArr;
        $ENTRIES = new kotlin.enums.b(sVarArr);
        Companion = new r();
    }

    public s(String str, int i, String str2) {
        this.txVariant = str2;
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) $VALUES.clone();
    }

    public final String a() {
        return this.txVariant;
    }
}

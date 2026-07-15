package com.adyen.checkout.card.internal.ui.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class l {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ l[] $VALUES;
    public static final l HIDDEN;
    public static final l OPTIONAL;
    public static final l REQUIRED;

    static {
        l lVar = new l("REQUIRED", 0);
        REQUIRED = lVar;
        l lVar2 = new l("OPTIONAL", 1);
        OPTIONAL = lVar2;
        l lVar3 = new l("HIDDEN", 2);
        HIDDEN = lVar3;
        l[] lVarArr = {lVar, lVar2, lVar3};
        $VALUES = lVarArr;
        $ENTRIES = new kotlin.enums.b(lVarArr);
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) $VALUES.clone();
    }
}

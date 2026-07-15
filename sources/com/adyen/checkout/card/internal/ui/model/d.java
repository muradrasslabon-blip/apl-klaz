package com.adyen.checkout.card.internal.ui.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ d[] $VALUES;
    public static final d ALWAYS_HIDE;
    public static final d ALWAYS_SHOW;
    public static final d HIDE_FIRST;

    static {
        d dVar = new d("ALWAYS_SHOW", 0);
        ALWAYS_SHOW = dVar;
        d dVar2 = new d("HIDE_FIRST", 1);
        HIDE_FIRST = dVar2;
        d dVar3 = new d("ALWAYS_HIDE", 2);
        ALWAYS_HIDE = dVar3;
        d[] dVarArr = {dVar, dVar2, dVar3};
        $VALUES = dVarArr;
        $ENTRIES = new kotlin.enums.b(dVarArr);
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }
}

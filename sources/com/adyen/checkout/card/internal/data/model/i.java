package com.adyen.checkout.card.internal.data.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class i {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ i[] $VALUES;
    public static final h Companion;
    public static final i HIDDEN;
    public static final i OPTIONAL;
    public static final i REQUIRED;
    private final String value;

    static {
        i iVar = new i("REQUIRED", 0, "required");
        REQUIRED = iVar;
        i iVar2 = new i("OPTIONAL", 1, "optional");
        OPTIONAL = iVar2;
        i iVar3 = new i("HIDDEN", 2, "hidden");
        HIDDEN = iVar3;
        i[] iVarArr = {iVar, iVar2, iVar3};
        $VALUES = iVarArr;
        $ENTRIES = new kotlin.enums.b(iVarArr);
        Companion = new h();
    }

    public i(String str, int i, String str2) {
        this.value = str2;
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) $VALUES.clone();
    }

    public final String a() {
        return this.value;
    }
}

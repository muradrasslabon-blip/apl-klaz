package com.adyen.checkout.card.internal.ui.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class m {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ m[] $VALUES;
    public static final m ONE_TIME;
    public static final m REGULAR;
    public static final m REVOLVING;
    private final String type;

    static {
        m mVar = new m("ONE_TIME", 0, null);
        ONE_TIME = mVar;
        m mVar2 = new m("REGULAR", 1, "regular");
        REGULAR = mVar2;
        m mVar3 = new m("REVOLVING", 2, "revolving");
        REVOLVING = mVar3;
        m[] mVarArr = {mVar, mVar2, mVar3};
        $VALUES = mVarArr;
        $ENTRIES = new kotlin.enums.b(mVarArr);
    }

    public m(String str, int i, String str2) {
        this.type = str2;
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) $VALUES.clone();
    }

    public final String a() {
        return this.type;
    }
}

package com.adyen.checkout.ui.core.internal.util;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class m {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ m[] $VALUES;
    public static final m PERMISSION_DENIED;
    public static final m PERMISSION_GRANTED;
    public static final m PERMISSION_REQUEST_NOT_HANDLED;
    public static final m WRONG_PERMISSION;

    static {
        m mVar = new m("PERMISSION_GRANTED", 0);
        PERMISSION_GRANTED = mVar;
        m mVar2 = new m("PERMISSION_DENIED", 1);
        PERMISSION_DENIED = mVar2;
        m mVar3 = new m("PERMISSION_REQUEST_NOT_HANDLED", 2);
        PERMISSION_REQUEST_NOT_HANDLED = mVar3;
        m mVar4 = new m("WRONG_PERMISSION", 3);
        WRONG_PERMISSION = mVar4;
        m[] mVarArr = {mVar, mVar2, mVar3, mVar4};
        $VALUES = mVarArr;
        $ENTRIES = new kotlin.enums.b(mVarArr);
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) $VALUES.clone();
    }
}

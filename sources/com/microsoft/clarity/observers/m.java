package com.microsoft.clarity.observers;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m {
    private static final /* synthetic */ m[] $VALUES;
    public static final m Active;
    public static final m Inactive;
    public static final m Skipped;
    public static final m Undefined;
    public static final m WaitingChannel;

    static {
        m mVar = new m("Undefined", 0);
        Undefined = mVar;
        m mVar2 = new m("Inactive", 1);
        Inactive = mVar2;
        m mVar3 = new m("WaitingChannel", 2);
        WaitingChannel = mVar3;
        m mVar4 = new m("Active", 3);
        Active = mVar4;
        m mVar5 = new m("Skipped", 4);
        Skipped = mVar5;
        $VALUES = new m[]{mVar, mVar2, mVar3, mVar4, mVar5};
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) $VALUES.clone();
    }
}

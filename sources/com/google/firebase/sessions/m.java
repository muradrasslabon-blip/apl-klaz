package com.google.firebase.sessions;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m implements com.google.firebase.encoders.json.f {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ m[] $VALUES;
    public static final m EVENT_TYPE_UNKNOWN;
    public static final m SESSION_START;
    private final int number;

    static {
        m mVar = new m("EVENT_TYPE_UNKNOWN", 0, 0);
        EVENT_TYPE_UNKNOWN = mVar;
        m mVar2 = new m("SESSION_START", 1, 1);
        SESSION_START = mVar2;
        m[] mVarArr = {mVar, mVar2};
        $VALUES = mVarArr;
        $ENTRIES = new kotlin.enums.b(mVarArr);
    }

    public m(String str, int i, int i2) {
        this.number = i2;
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) $VALUES.clone();
    }

    @Override // com.google.firebase.encoders.json.f
    public final int a() {
        return this.number;
    }
}

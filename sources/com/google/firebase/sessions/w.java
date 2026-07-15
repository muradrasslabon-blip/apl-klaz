package com.google.firebase.sessions;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class w implements com.google.firebase.encoders.json.f {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ w[] $VALUES;
    public static final w LOG_ENVIRONMENT_AUTOPUSH;
    public static final w LOG_ENVIRONMENT_PROD;
    public static final w LOG_ENVIRONMENT_STAGING;
    public static final w LOG_ENVIRONMENT_UNKNOWN;
    private final int number;

    static {
        w wVar = new w("LOG_ENVIRONMENT_UNKNOWN", 0, 0);
        LOG_ENVIRONMENT_UNKNOWN = wVar;
        w wVar2 = new w("LOG_ENVIRONMENT_AUTOPUSH", 1, 1);
        LOG_ENVIRONMENT_AUTOPUSH = wVar2;
        w wVar3 = new w("LOG_ENVIRONMENT_STAGING", 2, 2);
        LOG_ENVIRONMENT_STAGING = wVar3;
        w wVar4 = new w("LOG_ENVIRONMENT_PROD", 3, 3);
        LOG_ENVIRONMENT_PROD = wVar4;
        w[] wVarArr = {wVar, wVar2, wVar3, wVar4};
        $VALUES = wVarArr;
        $ENTRIES = new kotlin.enums.b(wVarArr);
    }

    public w(String str, int i, int i2) {
        this.number = i2;
    }

    public static w valueOf(String str) {
        return (w) Enum.valueOf(w.class, str);
    }

    public static w[] values() {
        return (w[]) $VALUES.clone();
    }

    @Override // com.google.firebase.encoders.json.f
    public final int a() {
        return this.number;
    }
}

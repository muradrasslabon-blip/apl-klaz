package com.google.firebase.installations.remote;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {
    private static final /* synthetic */ e[] $VALUES;
    public static final e AUTH_ERROR;
    public static final e BAD_CONFIG;
    public static final e OK;

    static {
        e eVar = new e("OK", 0);
        OK = eVar;
        e eVar2 = new e("BAD_CONFIG", 1);
        BAD_CONFIG = eVar2;
        e eVar3 = new e("AUTH_ERROR", 2);
        AUTH_ERROR = eVar3;
        $VALUES = new e[]{eVar, eVar2, eVar3};
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) $VALUES.clone();
    }
}

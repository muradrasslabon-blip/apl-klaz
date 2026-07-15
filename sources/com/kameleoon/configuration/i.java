package com.kameleoon.configuration;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i {
    private static final /* synthetic */ i[] $VALUES;
    public static final i NOT_REQUIRED;
    public static final i REQUIRED;

    static {
        i iVar = new i("REQUIRED", 0);
        REQUIRED = iVar;
        i iVar2 = new i("NOT_REQUIRED", 1);
        NOT_REQUIRED = iVar2;
        $VALUES = new i[]{iVar, iVar2};
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) $VALUES.clone();
    }
}

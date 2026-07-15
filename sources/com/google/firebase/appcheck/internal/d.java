package com.google.firebase.appcheck.internal;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    private static final /* synthetic */ d[] $VALUES;
    public static final d DEFAULT_APP_CHECK_TOKEN;
    public static final d UNKNOWN_APP_CHECK_TOKEN;

    static {
        d dVar = new d("DEFAULT_APP_CHECK_TOKEN", 0);
        DEFAULT_APP_CHECK_TOKEN = dVar;
        d dVar2 = new d("UNKNOWN_APP_CHECK_TOKEN", 1);
        UNKNOWN_APP_CHECK_TOKEN = dVar2;
        $VALUES = new d[]{dVar, dVar2};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }
}

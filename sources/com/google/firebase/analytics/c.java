package com.google.firebase.analytics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c {
    public static final c AD_PERSONALIZATION;
    public static final c AD_STORAGE;
    public static final c AD_USER_DATA;
    public static final c ANALYTICS_STORAGE;
    private static final /* synthetic */ c[] zza;

    static {
        c cVar = new c("AD_STORAGE", 0);
        AD_STORAGE = cVar;
        c cVar2 = new c("ANALYTICS_STORAGE", 1);
        ANALYTICS_STORAGE = cVar2;
        c cVar3 = new c("AD_USER_DATA", 2);
        AD_USER_DATA = cVar3;
        c cVar4 = new c("AD_PERSONALIZATION", 3);
        AD_PERSONALIZATION = cVar4;
        zza = new c[]{cVar, cVar2, cVar3, cVar4};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) zza.clone();
    }
}

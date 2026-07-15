package com.google.firebase.analytics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public static final b DENIED;
    public static final b GRANTED;
    private static final /* synthetic */ b[] zza;

    static {
        b bVar = new b("GRANTED", 0);
        GRANTED = bVar;
        b bVar2 = new b("DENIED", 1);
        DENIED = bVar2;
        zza = new b[]{bVar, bVar2};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) zza.clone();
    }
}

package com.google.android.ump;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class f {
    public static final f NOT_REQUIRED;
    public static final f REQUIRED;
    public static final f UNKNOWN;
    private static final /* synthetic */ f[] zza;

    static {
        f fVar = new f("UNKNOWN", 0);
        UNKNOWN = fVar;
        f fVar2 = new f("NOT_REQUIRED", 1);
        NOT_REQUIRED = fVar2;
        f fVar3 = new f("REQUIRED", 2);
        REQUIRED = fVar3;
        zza = new f[]{fVar, fVar2, fVar3};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) zza.clone();
    }
}

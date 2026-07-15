package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
final class zzls {
    private static final Object zza = new Object();
    private static volatile boolean zzb = false;
    private static volatile zzlr zzc = null;
    private static volatile boolean zzd = false;
    private static volatile zzlr zze;

    public static void zza() {
        zzd = true;
    }

    public static boolean zzb() {
        synchronized (zza) {
        }
        return false;
    }

    public static void zzc() {
        if (zze == null) {
            zze = new zzlr(null);
        }
    }

    public static void zzd() {
        if (zzc == null) {
            zzc = new zzlr(null);
        }
    }
}

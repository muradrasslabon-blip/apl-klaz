package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public class zzbjo {
    private final String zza;
    private final Object zzb;
    private final int zzc;

    public zzbjo(String str, Object obj, int i) {
        this.zza = str;
        this.zzb = obj;
        this.zzc = i;
    }

    public static zzbjo zza(String str, boolean z) {
        return new zzbjo(str, Boolean.valueOf(z), 1);
    }

    public static zzbjo zzb(String str, long j) {
        return new zzbjo(str, Long.valueOf(j), 2);
    }

    public static zzbjo zzc(String str, double d) {
        return new zzbjo(str, Double.valueOf(d), 3);
    }

    public static zzbjo zzd(String str, String str2) {
        return new zzbjo("gad:dynamite_module:experiment_id", "", 4);
    }

    public final Object zze() {
        zzbku zzbkuVarZza = zzbkw.zza();
        if (zzbkuVarZza == null) {
            if (zzbkw.zzb() != null) {
                zzbkw.zzb().zza();
            }
            return this.zzb;
        }
        int i = this.zzc - 1;
        if (i == 0) {
            return zzbkuVarZza.zza(this.zza, ((Boolean) this.zzb).booleanValue());
        }
        if (i == 1) {
            return zzbkuVarZza.zzb(this.zza, ((Long) this.zzb).longValue());
        }
        String str = this.zza;
        return i != 2 ? zzbkuVarZza.zzd(str, (String) this.zzb) : zzbkuVarZza.zzc(str, ((Double) this.zzb).doubleValue());
    }
}

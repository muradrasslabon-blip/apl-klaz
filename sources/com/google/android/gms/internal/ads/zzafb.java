package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public class zzafb {
    protected final zzaev zza;
    protected final zzafa zzb;
    protected zzaex zzc;
    private final int zzd;

    public zzafb(zzaey zzaeyVar, zzafa zzafaVar, long j, long j2, long j3, long j4, long j5, long j6, int i) {
        this.zzb = zzafaVar;
        this.zzd = i;
        this.zza = new zzaev(zzaeyVar, j, 0L, j3, j4, j5, j6);
    }

    public static final int zzf(zzafq zzafqVar, long j, zzagp zzagpVar) {
        if (j == zzafqVar.zzn()) {
            return 0;
        }
        zzagpVar.zza = j;
        return 1;
    }

    public static final boolean zzg(zzafq zzafqVar, long j) {
        long jZzn = j - zzafqVar.zzn();
        if (jZzn < 0 || jZzn > 262144) {
            return false;
        }
        zzafqVar.zzf((int) jZzn);
        return true;
    }

    public final zzags zza() {
        return this.zza;
    }

    public final void zzb(long j) {
        zzaex zzaexVar = this.zzc;
        if (zzaexVar == null || zzaexVar.zze() != j) {
            zzaev zzaevVar = this.zza;
            this.zzc = new zzaex(j, zzaevVar.zzd(j), 0L, zzaevVar.zze(), zzaevVar.zzf(), zzaevVar.zzg(), zzaevVar.zzh());
        }
    }

    public final boolean zzc() {
        return this.zzc != null;
    }

    public final int zzd(zzafq zzafqVar, zzagp zzagpVar) {
        while (true) {
            zzaex zzaexVar = this.zzc;
            zzaexVar.getClass();
            long jZzb = zzaexVar.zzb();
            long jZzc = zzaexVar.zzc();
            long jZzh = zzaexVar.zzh();
            if (jZzc - jZzb <= this.zzd) {
                zze(false, jZzb);
                return zzf(zzafqVar, jZzb, zzagpVar);
            }
            if (!zzg(zzafqVar, jZzh)) {
                return zzf(zzafqVar, jZzh, zzagpVar);
            }
            zzafqVar.zzl();
            zzaez zzaezVarZza = this.zzb.zza(zzafqVar, zzaexVar.zzd());
            int iZzd = zzaezVarZza.zzd();
            if (iZzd == -3) {
                zze(false, jZzh);
                return zzf(zzafqVar, jZzh, zzagpVar);
            }
            if (iZzd == -2) {
                zzaexVar.zzf(zzaezVarZza.zze(), zzaezVarZza.zzf());
            } else {
                if (iZzd != -1) {
                    zzg(zzafqVar, zzaezVarZza.zzf());
                    zze(true, zzaezVarZza.zzf());
                    return zzf(zzafqVar, zzaezVarZza.zzf(), zzagpVar);
                }
                zzaexVar.zzg(zzaezVarZza.zze(), zzaezVarZza.zzf());
            }
        }
    }

    public final void zze(boolean z, long j) {
        this.zzc = null;
        this.zzb.zzb();
    }
}

package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzemv extends zzbuv implements zzddp {
    private zzbuw zza;
    private zzddo zzb;

    @Override // com.google.android.gms.internal.ads.zzddp
    public final synchronized void zza(zzddo zzddoVar) {
        this.zzb = zzddoVar;
    }

    public final synchronized void zzc(zzbuw zzbuwVar) {
        this.zza = zzbuwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final synchronized void zze() {
        zzbuw zzbuwVar = this.zza;
        if (zzbuwVar != null) {
            zzbuwVar.zze();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final synchronized void zzf() {
        zzbuw zzbuwVar = this.zza;
        if (zzbuwVar != null) {
            zzbuwVar.zzf();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final synchronized void zzg(int i) {
        zzddo zzddoVar = this.zzb;
        if (zzddoVar != null) {
            zzddoVar.zzb(i);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final synchronized void zzh() {
        zzbuw zzbuwVar = this.zza;
        if (zzbuwVar != null) {
            zzbuwVar.zzh();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final synchronized void zzi() {
        zzbuw zzbuwVar = this.zza;
        if (zzbuwVar != null) {
            zzbuwVar.zzi();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final synchronized void zzj() {
        try {
            zzbuw zzbuwVar = this.zza;
            if (zzbuwVar != null) {
                zzbuwVar.zzj();
            }
            zzddo zzddoVar = this.zzb;
            if (zzddoVar != null) {
                zzddoVar.zza();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final synchronized void zzk() {
        zzbuw zzbuwVar = this.zza;
        if (zzbuwVar != null) {
            zzbuwVar.zzk();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final synchronized void zzl(String str, String str2) {
        zzbuw zzbuwVar = this.zza;
        if (zzbuwVar != null) {
            zzbuwVar.zzl(str, str2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final synchronized void zzm(zzbmj zzbmjVar, String str) {
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final synchronized void zzn() {
        zzbuw zzbuwVar = this.zza;
        if (zzbuwVar != null) {
            zzbuwVar.zzn();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final synchronized void zzo() {
        zzbuw zzbuwVar = this.zza;
        if (zzbuwVar != null) {
            zzbuwVar.zzo();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final synchronized void zzp(zzcbp zzcbpVar) {
        zzbuw zzbuwVar = this.zza;
        if (zzbuwVar != null) {
            zzbuwVar.zzp(zzcbpVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final synchronized void zzq() {
        zzbuw zzbuwVar = this.zza;
        if (zzbuwVar != null) {
            zzbuwVar.zzq();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final synchronized void zzr(zzcbt zzcbtVar) {
        zzbuw zzbuwVar = this.zza;
        if (zzbuwVar != null) {
            zzbuwVar.zzr(zzcbtVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final synchronized void zzs(int i) {
        zzbuw zzbuwVar = this.zza;
        if (zzbuwVar != null) {
            zzbuwVar.zzs(i);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final synchronized void zzt() {
        zzbuw zzbuwVar = this.zza;
        if (zzbuwVar != null) {
            zzbuwVar.zzt();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final synchronized void zzu() {
        zzbuw zzbuwVar = this.zza;
        if (zzbuwVar != null) {
            zzbuwVar.zzu();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final synchronized void zzv(String str) {
        zzbuw zzbuwVar = this.zza;
        if (zzbuwVar != null) {
            zzbuwVar.zzv(str);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final synchronized void zzw(int i, String str) {
        zzddo zzddoVar = this.zzb;
        if (zzddoVar != null) {
            zzddoVar.zzc(i, str);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final synchronized void zzx(com.google.android.gms.ads.internal.client.zze zzeVar) {
        zzddo zzddoVar = this.zzb;
        if (zzddoVar != null) {
            zzddoVar.zzd(zzeVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final synchronized void zzy(com.google.android.gms.ads.internal.client.zze zzeVar) {
        zzbuw zzbuwVar = this.zza;
        if (zzbuwVar != null) {
            zzbuwVar.zzy(zzeVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final synchronized void zzz() {
        zzbuw zzbuwVar = this.zza;
        if (zzbuwVar != null) {
            zzbuwVar.zzz();
        }
    }
}

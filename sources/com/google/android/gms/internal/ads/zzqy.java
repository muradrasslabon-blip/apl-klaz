package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzqy {
    public final int zza;
    public final int zzb;
    public final int zzc;
    public final boolean zzd = false;
    public final int zze;
    public final zzd zzf;
    public final int zzg;
    public final int zzh;

    public /* synthetic */ zzqy(zzqx zzqxVar, byte[] bArr) {
        this.zza = zzqxVar.zzi();
        this.zzb = zzqxVar.zzj();
        this.zzc = zzqxVar.zzk();
        this.zze = zzqxVar.zzl();
        this.zzf = zzqxVar.zzm();
        this.zzg = zzqxVar.zzn();
        this.zzh = zzqxVar.zzo();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzqy.class == obj.getClass()) {
            zzqy zzqyVar = (zzqy) obj;
            if (this.zza == zzqyVar.zza && this.zzb == zzqyVar.zzb && this.zzc == zzqyVar.zzc && this.zze == zzqyVar.zze && this.zzg == zzqyVar.zzg && this.zzh == zzqyVar.zzh && this.zzf.equals(zzqyVar.zzf)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Integer numValueOf = Integer.valueOf(this.zza);
        Integer numValueOf2 = Integer.valueOf(this.zzb);
        Integer numValueOf3 = Integer.valueOf(this.zzc);
        Boolean bool = Boolean.FALSE;
        return Objects.hash(numValueOf, numValueOf2, numValueOf3, bool, bool, Integer.valueOf(this.zze), this.zzf, Integer.valueOf(this.zzg), Integer.valueOf(this.zzh), bool, bool);
    }
}

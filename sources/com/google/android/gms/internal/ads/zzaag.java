package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzaag extends zzaai implements Comparable {
    private final int zze;
    private final boolean zzf;
    private final boolean zzg;
    private final boolean zzh;
    private final int zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final int zzm;
    private final boolean zzn;

    public zzaag(int i, zzbg zzbgVar, int i2, zzaae zzaaeVar, int i3, String str, String str2) {
        int iZzj;
        super(i, zzbgVar, i2);
        int i4 = 0;
        this.zzf = zzmw.zzac(i3, false);
        int i5 = this.zzd.zze;
        int i6 = zzaaeVar.zzC;
        this.zzg = 1 == (i5 & 1);
        this.zzh = (i5 & 2) != 0;
        zzgvz zzgvzVarZzj = str2 != null ? zzgvz.zzj(str2) : zzaaeVar.zzy.isEmpty() ? zzgvz.zzj("") : zzaaeVar.zzy;
        int i7 = 0;
        while (true) {
            if (i7 >= zzgvzVarZzj.size()) {
                iZzj = 0;
                i7 = Integer.MAX_VALUE;
                break;
            } else {
                iZzj = zzaaq.zzj(this.zzd, (String) zzgvzVarZzj.get(i7), false);
                if (iZzj > 0) {
                    break;
                } else {
                    i7++;
                }
            }
        }
        this.zzi = i7;
        this.zzj = iZzj;
        int iZzm = zzaaq.zzm(this.zzd.zzf, str2 != null ? 1088 : 0);
        this.zzk = iZzm;
        zzv zzvVar = this.zzd;
        this.zzn = (1088 & zzvVar.zzf) != 0;
        int iZzn = zzaaq.zzn(zzvVar, zzaaeVar.zzz);
        this.zzl = iZzn;
        int iZzj2 = zzaaq.zzj(this.zzd, str, zzaaq.zzi(str) == null);
        this.zzm = iZzj2;
        boolean z = iZzj > 0 || (zzaaeVar.zzy.isEmpty() && iZzm > 0) || ((zzaaeVar.zzy.isEmpty() && iZzn != Integer.MAX_VALUE) || this.zzg || (this.zzh && iZzj2 > 0));
        if (zzmw.zzac(i3, zzaaeVar.zzV) && z) {
            i4 = 1;
        }
        this.zze = i4;
    }

    @Override // com.google.android.gms.internal.ads.zzaai
    public final int zza() {
        return this.zze;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final int compareTo(zzaag zzaagVar) {
        zzgvm zzgvmVarZza = zzgvm.zzg().zzd(this.zzf, zzaagVar.zzf).zza(Integer.valueOf(this.zzi), Integer.valueOf(zzaagVar.zzi), zzgxt.zzb().zza());
        int i = this.zzj;
        zzgvm zzgvmVarZzb = zzgvmVarZza.zzb(i, zzaagVar.zzj);
        int i2 = this.zzk;
        zzgvm zzgvmVarZzb2 = zzgvmVarZzb.zzb(i2, zzaagVar.zzk).zza(Integer.valueOf(this.zzl), Integer.valueOf(zzaagVar.zzl), zzgxt.zzb().zza()).zzd(this.zzg, zzaagVar.zzg).zza(Boolean.valueOf(this.zzh), Boolean.valueOf(zzaagVar.zzh), i == 0 ? zzgxt.zzb() : zzgxt.zzb().zza()).zzb(this.zzm, zzaagVar.zzm);
        if (i2 == 0) {
            zzgvmVarZzb2 = zzgvmVarZzb2.zzc(this.zzn, zzaagVar.zzn);
        }
        return zzgvmVarZzb2.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzaai
    public final /* bridge */ /* synthetic */ boolean zzc(zzaai zzaaiVar) {
        return false;
    }
}

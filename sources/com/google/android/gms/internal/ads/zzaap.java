package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzaap extends zzaai {
    private final boolean zze;
    private final zzaae zzf;
    private final boolean zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final int zzm;
    private final int zzn;
    private final int zzo;
    private final int zzp;
    private final boolean zzq;
    private final int zzr;
    private final int zzs;
    private final boolean zzt;
    private final boolean zzu;
    private final int zzv;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public zzaap(int r5, com.google.android.gms.internal.ads.zzbg r6, int r7, com.google.android.gms.internal.ads.zzaae r8, int r9, java.lang.String r10, int r11, boolean r12) {
        /*
            Method dump skipped, instruction units count: 426
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaap.<init>(int, com.google.android.gms.internal.ads.zzbg, int, com.google.android.gms.internal.ads.zzaae, int, java.lang.String, int, boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzi(zzaap zzaapVar, zzaap zzaapVar2) {
        zzgvm zzgvmVarZza = zzgvm.zzg().zzd(zzaapVar.zzh, zzaapVar2.zzh).zza(Integer.valueOf(zzaapVar.zzm), Integer.valueOf(zzaapVar2.zzm), zzgxt.zzb().zza()).zzb(zzaapVar.zzn, zzaapVar2.zzn).zzb(zzaapVar.zzo, zzaapVar2.zzo).zza(Integer.valueOf(zzaapVar.zzp), Integer.valueOf(zzaapVar2.zzp), zzgxt.zzb().zza()).zzd(zzaapVar.zzq, zzaapVar2.zzq).zzb(zzaapVar.zzr, zzaapVar2.zzr).zzd(zzaapVar.zzi, zzaapVar2.zzi).zzd(zzaapVar.zze, zzaapVar2.zze).zzd(zzaapVar.zzg, zzaapVar2.zzg).zza(Integer.valueOf(zzaapVar.zzl), Integer.valueOf(zzaapVar2.zzl), zzgxt.zzb().zza());
        boolean z = zzaapVar.zzt;
        zzgvm zzgvmVarZzd = zzgvmVarZza.zzd(z, zzaapVar2.zzt);
        boolean z2 = zzaapVar.zzu;
        zzgvm zzgvmVarZzd2 = zzgvmVarZzd.zzd(z2, zzaapVar2.zzu);
        if (z && z2) {
            zzgvmVarZzd2 = zzgvmVarZzd2.zzb(zzaapVar.zzv, zzaapVar2.zzv);
        }
        return zzgvmVarZzd2.zze();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzj(zzaap zzaapVar, zzaap zzaapVar2) {
        zzgxt zzgxtVarZza = (zzaapVar.zze && zzaapVar.zzh) ? zzaaq.zzc : zzaaq.zzc.zza();
        zzgvm zzgvmVarZzg = zzgvm.zzg();
        boolean z = zzaapVar.zzf.zzF;
        return zzgvmVarZzg.zza(Integer.valueOf(zzaapVar.zzk), Integer.valueOf(zzaapVar2.zzk), zzgxtVarZza).zza(Integer.valueOf(zzaapVar.zzj), Integer.valueOf(zzaapVar2.zzj), zzgxtVarZza).zze();
    }

    @Override // com.google.android.gms.internal.ads.zzaai
    public final int zza() {
        return this.zzs;
    }

    @Override // com.google.android.gms.internal.ads.zzaai
    public final /* bridge */ /* synthetic */ boolean zzc(zzaai zzaaiVar) {
        zzaap zzaapVar = (zzaap) zzaaiVar;
        if (!Objects.equals(this.zzd.zzp, zzaapVar.zzd.zzp)) {
            return false;
        }
        boolean z = this.zzf.zzN;
        return this.zzt == zzaapVar.zzt && this.zzu == zzaapVar.zzu;
    }
}

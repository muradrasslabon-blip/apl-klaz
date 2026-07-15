package com.google.android.gms.internal.ads;

import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.gms.common.api.Api;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzzp extends zzaai implements Comparable {
    private final int zze;
    private final boolean zzf;
    private final String zzg;
    private final zzaae zzh;
    private final boolean zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final int zzm;
    private final boolean zzn;
    private final int zzo;
    private final int zzp;
    private final boolean zzq;
    private final int zzr;
    private final int zzs;
    private final int zzt;
    private final int zzu;
    private final boolean zzv;
    private final boolean zzw;
    private final boolean zzx;

    public zzzp(int i, zzbg zzbgVar, int i2, zzaae zzaaeVar, int i3, boolean z, zzgsx zzgsxVar, int i4) {
        int i5;
        int iZzj;
        int iHashCode;
        int iZzj2;
        boolean z2;
        super(i, zzbgVar, i2);
        this.zzh = zzaaeVar;
        int i6 = 1;
        int i7 = true != zzaaeVar.zzT ? 16 : 24;
        this.zzg = zzaaq.zzi(this.zzd.zzd);
        this.zzi = zzmw.zzac(i3, false);
        int i8 = 0;
        while (true) {
            int size = zzaaeVar.zzq.size();
            i5 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
            if (i8 >= size) {
                iZzj = 0;
                i8 = Integer.MAX_VALUE;
                break;
            } else {
                iZzj = zzaaq.zzj(this.zzd, (String) zzaaeVar.zzq.get(i8), false);
                if (iZzj > 0) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        this.zzk = i8;
        this.zzj = iZzj;
        this.zzl = zzaaq.zzm(this.zzd.zzf, 0);
        this.zzm = zzaaq.zzn(this.zzd, zzaaeVar.zzr);
        zzv zzvVar = this.zzd;
        int i9 = zzvVar.zzf;
        this.zzn = i9 == 0 || (i9 & 1) != 0;
        this.zzq = 1 == (zzvVar.zze & 1);
        String str = zzvVar.zzp;
        this.zzx = str != null && ((iHashCode = str.hashCode()) == -2123537834 ? str.equals("audio/eac3-joc") : !(iHashCode == 187078297 ? !str.equals("audio/ac4") : !(iHashCode == 1504698186 && str.equals("audio/iamf"))));
        int i10 = zzvVar.zzH;
        this.zzr = i10;
        this.zzs = zzvVar.zzI;
        int i11 = zzvVar.zzj;
        this.zzt = i11;
        this.zzf = (i11 == -1 || i11 <= zzaaeVar.zzu) && (i10 == -1 || i10 <= zzaaeVar.zzt) && zzgsxVar.zza(zzvVar);
        String str2 = zzfk.zza;
        String[] strArrSplit = Resources.getSystem().getConfiguration().getLocales().toLanguageTags().split(",", -1);
        for (int i12 = 0; i12 < strArrSplit.length; i12++) {
            strArrSplit[i12] = zzfk.zzi(strArrSplit[i12]);
        }
        int i13 = 0;
        while (true) {
            if (i13 >= strArrSplit.length) {
                iZzj2 = 0;
                i13 = Integer.MAX_VALUE;
                break;
            } else {
                iZzj2 = zzaaq.zzj(this.zzd, strArrSplit[i13], false);
                if (iZzj2 > 0) {
                    break;
                } else {
                    i13++;
                }
            }
        }
        this.zzo = i13;
        this.zzp = iZzj2;
        int i14 = 0;
        while (true) {
            if (i14 >= zzaaeVar.zzv.size()) {
                break;
            }
            String str3 = this.zzd.zzp;
            if (str3 != null && str3.equals(zzaaeVar.zzv.get(i14))) {
                i5 = i14;
                break;
            }
            i14++;
        }
        this.zzu = i5;
        this.zzv = (i3 & 384) == 128;
        this.zzw = (i3 & 64) == 64;
        zzaae zzaaeVar2 = this.zzh;
        if (zzmw.zzac(i3, zzaaeVar2.zzV) && ((z2 = this.zzf) || zzaaeVar2.zzO)) {
            int i15 = zzaaeVar2.zzw.zzb;
            if (zzmw.zzac(i3, false) && z2 && this.zzd.zzj != -1 && ((zzaaeVar2.zzX || !z) && (i7 & i3) != 0)) {
                i6 = 2;
            }
        } else {
            i6 = 0;
        }
        this.zze = i6;
    }

    @Override // com.google.android.gms.internal.ads.zzaai
    public final int zza() {
        return this.zze;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final int compareTo(zzzp zzzpVar) {
        boolean z = this.zzf;
        zzgxt zzgxtVarZza = (z && this.zzi) ? zzaaq.zzc : zzaaq.zzc.zza();
        zzgvm zzgvmVarZza = zzgvm.zzg().zzd(this.zzi, zzzpVar.zzi).zza(Integer.valueOf(this.zzk), Integer.valueOf(zzzpVar.zzk), zzgxt.zzb().zza()).zzb(this.zzj, zzzpVar.zzj).zzb(this.zzl, zzzpVar.zzl).zza(Integer.valueOf(this.zzm), Integer.valueOf(zzzpVar.zzm), zzgxt.zzb().zza()).zzd(this.zzq, zzzpVar.zzq).zzd(this.zzn, zzzpVar.zzn).zza(Integer.valueOf(this.zzo), Integer.valueOf(zzzpVar.zzo), zzgxt.zzb().zza()).zzb(this.zzp, zzzpVar.zzp).zzd(z, zzzpVar.zzf).zza(Integer.valueOf(this.zzu), Integer.valueOf(zzzpVar.zzu), zzgxt.zzb().zza());
        boolean z2 = this.zzh.zzF;
        zzgvm zzgvmVarZza2 = zzgvmVarZza.zzd(this.zzv, zzzpVar.zzv).zzd(this.zzw, zzzpVar.zzw).zzd(this.zzx, zzzpVar.zzx).zza(Integer.valueOf(this.zzr), Integer.valueOf(zzzpVar.zzr), zzgxtVarZza).zza(Integer.valueOf(this.zzs), Integer.valueOf(zzzpVar.zzs), zzgxtVarZza);
        if (Objects.equals(this.zzg, zzzpVar.zzg)) {
            zzgvmVarZza2 = zzgvmVarZza2.zza(Integer.valueOf(this.zzt), Integer.valueOf(zzzpVar.zzt), zzgxtVarZza);
        }
        return zzgvmVarZza2.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzaai
    public final /* bridge */ /* synthetic */ boolean zzc(zzaai zzaaiVar) {
        String str;
        int i;
        zzzp zzzpVar = (zzzp) zzaaiVar;
        boolean z = this.zzh.zzR;
        zzv zzvVar = this.zzd;
        int i2 = zzvVar.zzH;
        if (i2 == -1) {
            return false;
        }
        zzv zzvVar2 = zzzpVar.zzd;
        return i2 == zzvVar2.zzH && (str = zzvVar.zzp) != null && TextUtils.equals(str, zzvVar2.zzp) && (i = zzvVar.zzI) != -1 && i == zzvVar2.zzI && this.zzv == zzzpVar.zzv && this.zzw == zzzpVar.zzw;
    }
}

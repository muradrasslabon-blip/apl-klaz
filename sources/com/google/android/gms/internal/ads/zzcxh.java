package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public class zzcxh implements zzeos {
    protected final zzfke zza;
    protected final zzfjt zzb;
    private final zzdde zzc;
    private final zzddr zzd;
    private final zzfhh zze;
    private final zzdby zzf;
    private final zzdgw zzg;
    private final zzddv zzh;
    private final zzdkb zzi;
    private final zzdbb zzj;
    private final zzeac zzk;

    public zzcxh(zzcxg zzcxgVar) {
        this.zza = zzcxgVar.zza();
        this.zzb = zzcxgVar.zzb();
        this.zzc = zzcxgVar.zzc();
        this.zzd = zzcxgVar.zzd();
        this.zze = zzcxgVar.zze();
        this.zzf = zzcxgVar.zzf();
        this.zzg = zzcxgVar.zzg();
        this.zzh = zzcxgVar.zzh();
        this.zzi = zzcxgVar.zzi();
        this.zzj = zzcxgVar.zzj();
        this.zzk = zzcxgVar.zzk();
    }

    public void zzd() {
        this.zzc.zzc(null);
    }

    public void zzj() {
        this.zzd.zzg();
        this.zzh.zza(this);
    }

    public final zzdde zzl() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzeos
    public final void zzm() {
        this.zzi.zzi();
    }

    public final zzdby zzn() {
        return this.zzf;
    }

    public final zzdbb zzo() {
        return this.zzj;
    }

    public final zzfhh zzp() {
        return this.zze;
    }

    public final zzdfv zzq() {
        return this.zzg.zzn();
    }

    public final zzfke zzr() {
        return this.zza;
    }

    public final boolean zzs() {
        return this.zzb.zzaq;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzt() {
        zzeac zzeacVar;
        List list = this.zzb.zzaC;
        if (list == null || list.isEmpty() || (zzeacVar = this.zzk) == null) {
            return;
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbie.zziL)).booleanValue() || list.isEmpty()) {
            return;
        }
        zzgyo zzgyoVarListIterator = ((zzgvz) list).listIterator(0);
        while (zzgyoVarListIterator.hasNext()) {
            zzead zzeadVar = (zzead) zzgyoVarListIterator.next();
            int[] iArr = zzeadVar.zzb;
            int length = iArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (iArr[i] == 1) {
                    zzeacVar.zza(zzeadVar.zza, 1, com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis());
                    break;
                }
                i++;
            }
        }
    }
}

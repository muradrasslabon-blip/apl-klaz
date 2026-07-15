package com.google.android.gms.internal.ads;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class zzhb implements zzhj {
    private final boolean zza;
    private final ArrayList zzb = new ArrayList(1);
    private int zzc;
    private zzhn zzd;

    public zzhb(boolean z) {
        this.zza = z;
    }

    @Override // com.google.android.gms.internal.ads.zzhj
    public final void zze(zzih zzihVar) {
        zzihVar.getClass();
        ArrayList arrayList = this.zzb;
        if (arrayList.contains(zzihVar)) {
            return;
        }
        arrayList.add(zzihVar);
        this.zzc++;
    }

    public final void zzf(zzhn zzhnVar) {
        for (int i = 0; i < this.zzc; i++) {
            ((zzih) this.zzb.get(i)).zza(this, zzhnVar, this.zza);
        }
    }

    public final void zzg(zzhn zzhnVar) {
        this.zzd = zzhnVar;
        for (int i = 0; i < this.zzc; i++) {
            ((zzih) this.zzb.get(i)).zzb(this, zzhnVar, this.zza);
        }
    }

    public final void zzh(int i) {
        zzhn zzhnVar = this.zzd;
        String str = zzfk.zza;
        for (int i2 = 0; i2 < this.zzc; i2++) {
            ((zzih) this.zzb.get(i2)).zzc(this, zzhnVar, this.zza, i);
        }
    }

    public final void zzi() {
        zzhn zzhnVar = this.zzd;
        String str = zzfk.zza;
        for (int i = 0; i < this.zzc; i++) {
            ((zzih) this.zzb.get(i)).zzd(this, zzhnVar, this.zza);
        }
        this.zzd = null;
    }
}

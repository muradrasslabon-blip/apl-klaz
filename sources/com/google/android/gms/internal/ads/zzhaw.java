package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzhaw extends zzhak {
    private zzhav zza;

    public zzhaw(zzgvv zzgvvVar, boolean z, Executor executor, Callable callable) {
        super(zzgvvVar, z, false);
        this.zza = new zzhau(this, callable, executor);
        zze();
    }

    @Override // com.google.android.gms.internal.ads.zzhak
    public final void zzA(int i) {
        super.zzA(i);
        if (i == 1) {
            this.zza = null;
        }
    }

    public final /* synthetic */ void zzD(zzhav zzhavVar) {
        this.zza = null;
    }

    @Override // com.google.android.gms.internal.ads.zzhab
    public final void zzi() {
        zzhav zzhavVar = this.zza;
        if (zzhavVar != null) {
            zzhavVar.zzh();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhak
    public final void zzx() {
        zzhav zzhavVar = this.zza;
        if (zzhavVar != null) {
            zzhavVar.zze();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhak
    public final void zzw(int i, Object obj) {
    }
}

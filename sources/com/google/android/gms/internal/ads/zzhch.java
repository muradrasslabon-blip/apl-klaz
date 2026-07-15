package com.google.android.gms.internal.ads;

import androidx.compose.material.c;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RunnableFuture;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzhch extends zzhaz implements RunnableFuture {
    private volatile zzhbp zza;

    public zzhch(zzhap zzhapVar) {
        this.zza = new zzhcf(this, zzhapVar);
    }

    public static zzhch zze(Runnable runnable, Object obj) {
        return new zzhch(Executors.callable(runnable, obj));
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        zzhbp zzhbpVar = this.zza;
        if (zzhbpVar != null) {
            zzhbpVar.run();
        }
        this.zza = null;
    }

    @Override // com.google.android.gms.internal.ads.zzhab
    public final void zzc() {
        zzhbp zzhbpVar;
        if (zzj() && (zzhbpVar = this.zza) != null) {
            zzhbpVar.zzh();
        }
        this.zza = null;
    }

    @Override // com.google.android.gms.internal.ads.zzhab
    public final String zzd() {
        zzhbp zzhbpVar = this.zza;
        if (zzhbpVar == null) {
            return super.zzd();
        }
        String string = zzhbpVar.toString();
        return c.k(new StringBuilder(string.length() + 7), "task=[", string, "]");
    }

    public zzhch(Callable callable) {
        this.zza = new zzhcg(this, callable);
    }
}

package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
abstract class zzaih {
    protected final zzahb zza;

    public zzaih(zzahb zzahbVar) {
        this.zza = zzahbVar;
    }

    public abstract boolean zza(zzes zzesVar);

    public abstract boolean zzb(zzes zzesVar, long j);

    public final boolean zzf(zzes zzesVar, long j) {
        return zza(zzesVar) && zzb(zzesVar, j);
    }
}

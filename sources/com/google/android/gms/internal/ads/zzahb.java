package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public interface zzahb {
    void zzA(zzv zzvVar);

    default int zza(zzj zzjVar, int i, boolean z) {
        return zzb(zzjVar, i, z, 0);
    }

    int zzb(zzj zzjVar, int i, boolean z, int i2);

    default void zzc(zzes zzesVar, int i) {
        zzd(zzesVar, i, 0);
    }

    void zzd(zzes zzesVar, int i, int i2);

    void zze(long j, int i, int i2, int i3, zzaha zzahaVar);

    default void zzO(long j) {
    }
}

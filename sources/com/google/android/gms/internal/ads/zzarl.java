package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzarl {
    public final int zza;
    public final long zzb;

    private zzarl(int i, long j) {
        this.zza = i;
        this.zzb = j;
    }

    public static zzarl zza(zzafq zzafqVar, zzes zzesVar) {
        zzafqVar.zzi(zzesVar.zzi(), 0, 8);
        zzesVar.zzh(0);
        return new zzarl(zzesVar.zzB(), zzesVar.zzA());
    }
}

package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzahy implements zzafa {
    private final zzagc zza;
    private final int zzb;
    private final zzafw zzc = new zzafw();

    public /* synthetic */ zzahy(zzagc zzagcVar, int i, byte[] bArr) {
        this.zza = zzagcVar;
        this.zzb = i;
    }

    private final long zzc(zzafq zzafqVar) {
        while (zzafqVar.zzm() < zzafqVar.zzo() - 6) {
            zzagc zzagcVar = this.zza;
            int i = this.zzb;
            zzafw zzafwVar = this.zzc;
            long jZzm = zzafqVar.zzm();
            zzes zzesVar = new zzes(17);
            zzafqVar.zzi(zzesVar.zzi(), 0, 2);
            if (zzesVar.zzo() != i) {
                zzafqVar.zzl();
                zzafqVar.zzk((int) (jZzm - zzafqVar.zzn()));
            } else {
                zzesVar.zzf(zzaft.zzb(zzafqVar, zzesVar.zzi(), 2, 15) + 2);
                zzafqVar.zzl();
                zzafqVar.zzk((int) (jZzm - zzafqVar.zzn()));
                if (zzafx.zza(zzesVar, zzagcVar, i, zzafwVar)) {
                    break;
                }
            }
            zzafqVar.zzk(1);
        }
        if (zzafqVar.zzm() < zzafqVar.zzo() - 6) {
            return this.zzc.zza;
        }
        zzafqVar.zzk((int) (zzafqVar.zzo() - zzafqVar.zzm()));
        return this.zza.zzj;
    }

    @Override // com.google.android.gms.internal.ads.zzafa
    public final zzaez zza(zzafq zzafqVar, long j) {
        long jZzn = zzafqVar.zzn();
        long jZzc = zzc(zzafqVar);
        long jZzm = zzafqVar.zzm();
        zzafqVar.zzk(Math.max(6, this.zza.zzc));
        long jZzc2 = zzc(zzafqVar);
        return (jZzc > j || jZzc2 <= j) ? jZzc2 <= j ? zzaez.zzb(jZzc2, zzafqVar.zzm()) : zzaez.zza(jZzc, jZzn) : zzaez.zzc(jZzm);
    }
}

package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzahz extends zzafb {
    public zzahz(final zzagc zzagcVar, int i, long j, long j2) {
        long j3;
        Objects.requireNonNull(zzagcVar);
        zzaey zzaeyVar = new zzaey() { // from class: com.google.android.gms.internal.ads.zzahx
            @Override // com.google.android.gms.internal.ads.zzaey
            public final /* synthetic */ long zza(long j4) {
                return zzagcVar.zzb(j4);
            }
        };
        zzahy zzahyVar = new zzahy(zzagcVar, i, null);
        long jZza = zzagcVar.zza();
        long j4 = zzagcVar.zzj;
        int i2 = zzagcVar.zzd;
        if (i2 > 0) {
            j3 = ((((long) i2) + ((long) zzagcVar.zzc)) / 2) + 1;
        } else {
            int i3 = zzagcVar.zza;
            long j5 = 4096;
            if (i3 == zzagcVar.zzb && i3 > 0) {
                j5 = i3;
            }
            j3 = 64 + (((j5 * ((long) zzagcVar.zzg)) * ((long) zzagcVar.zzh)) / 8);
        }
        super(zzaeyVar, zzahyVar, jZza, 0L, j4, j, j2, j3, Math.max(6, zzagcVar.zzc));
    }
}

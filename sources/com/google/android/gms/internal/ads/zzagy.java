package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzagy extends zzage {
    final /* synthetic */ zzags zza;
    final /* synthetic */ zzagz zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzagy(zzagz zzagzVar, zzags zzagsVar, zzags zzagsVar2) {
        super(zzagsVar);
        this.zza = zzagsVar2;
        Objects.requireNonNull(zzagzVar);
        this.zzb = zzagzVar;
    }

    @Override // com.google.android.gms.internal.ads.zzage, com.google.android.gms.internal.ads.zzags
    public final zzagq zzc(long j) {
        zzagq zzagqVarZzc = this.zza.zzc(j);
        zzagt zzagtVar = zzagqVarZzc.zza;
        long j2 = zzagtVar.zzb;
        zzagz zzagzVar = this.zzb;
        zzagt zzagtVar2 = new zzagt(j2, zzagzVar.zza() + zzagtVar.zzc);
        zzagt zzagtVar3 = zzagqVarZzc.zzb;
        return new zzagq(zzagtVar2, new zzagt(zzagtVar3.zzb, zzagzVar.zza() + zzagtVar3.zzc));
    }
}

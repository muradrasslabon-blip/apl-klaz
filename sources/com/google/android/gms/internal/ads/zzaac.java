package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzaac implements Comparable {
    private final boolean zza;
    private final boolean zzb;

    public zzaac(zzv zzvVar, int i) {
        this.zza = 1 == (zzvVar.zze & 1);
        this.zzb = zzmw.zzac(i, false);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final int compareTo(zzaac zzaacVar) {
        return zzgvm.zzg().zzd(this.zzb, zzaacVar.zzb).zzd(this.zza, zzaacVar.zza).zze();
    }
}

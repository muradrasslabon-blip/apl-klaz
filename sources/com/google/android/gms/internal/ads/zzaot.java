package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzaot implements Comparable {
    public final int zza;
    public final zzaoo zzb;

    public zzaot(int i, zzaoo zzaooVar) {
        this.zza = i;
        this.zzb = zzaooVar;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return Integer.compare(this.zza, ((zzaot) obj).zza);
    }
}

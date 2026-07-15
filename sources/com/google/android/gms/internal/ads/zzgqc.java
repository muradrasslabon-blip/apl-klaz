package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzgqc extends zzgqk {
    private String zza;
    private String zzb;

    @Override // com.google.android.gms.internal.ads.zzgqk
    public final zzgqk zza(String str) {
        this.zza = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgqk
    public final zzgqk zzb(String str) {
        this.zzb = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgqk
    public final zzgql zzc() {
        return new zzgqd(this.zza, this.zzb, null);
    }
}

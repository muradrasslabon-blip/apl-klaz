package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzczh implements com.google.android.gms.ads.internal.client.zza {
    private final zzczl zza;
    private final zzfkm zzb;

    public zzczh(zzczl zzczlVar, zzfkm zzfkmVar) {
        this.zza = zzczlVar;
        this.zzb = zzfkmVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zza
    public final void onAdClicked() {
        this.zza.zza(this.zzb.zzg);
    }
}

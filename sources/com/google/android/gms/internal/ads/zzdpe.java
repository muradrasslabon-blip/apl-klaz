package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzdpe {
    private zzblp zza;

    public zzdpe(zzdop zzdopVar) {
        this.zza = zzdopVar;
    }

    public final synchronized zzblp zza() {
        return this.zza;
    }

    public final synchronized void zzb(zzblp zzblpVar) {
        this.zza = zzblpVar;
    }
}

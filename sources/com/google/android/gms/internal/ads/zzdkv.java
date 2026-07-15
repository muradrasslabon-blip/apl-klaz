package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzdkv extends zzdid implements zzbpw {
    public zzdkv(Set set) {
        super(set);
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final synchronized void zza() {
        zzs(zzdku.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final void zzb(final zzcbp zzcbpVar) {
        zzs(new zzdic() { // from class: com.google.android.gms.internal.ads.zzdks
            @Override // com.google.android.gms.internal.ads.zzdic
            public final /* synthetic */ void zza(Object obj) {
                ((zzbpw) obj).zzb(zzcbpVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final void zzc() {
        zzs(zzdkt.zza);
    }
}

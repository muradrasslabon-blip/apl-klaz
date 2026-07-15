package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzdco extends zzdid implements zzdcj {
    public zzdco(Set set) {
        super(set);
    }

    @Override // com.google.android.gms.internal.ads.zzdcj
    public final void zzc(final com.google.android.gms.ads.internal.client.zze zzeVar) {
        zzs(new zzdic() { // from class: com.google.android.gms.internal.ads.zzdcn
            @Override // com.google.android.gms.internal.ads.zzdic
            public final /* synthetic */ void zza(Object obj) {
                ((zzdcv) obj).zzj(zzeVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzdcj
    public final void zzd(final zzdnb zzdnbVar) {
        zzs(new zzdic() { // from class: com.google.android.gms.internal.ads.zzdcl
            @Override // com.google.android.gms.internal.ads.zzdic
            public final /* synthetic */ void zza(Object obj) {
                zzdcv zzdcvVar = (zzdcv) obj;
                String message = zzdnbVar.getMessage();
                if (message == null) {
                    message = "Internal show error.";
                }
                zzdcvVar.zzj(zzflo.zzd(12, message, null));
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzdcj
    public final void zze() {
        zzs(zzdcm.zza);
    }
}

package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzedj {
    private final Context zza;
    private zzarq zzb;

    public zzedj(Context context) {
        this.zza = context;
    }

    public final void zza() {
        this.zzb = zzarp.zza(this.zza);
    }

    public final void zzb(zzart zzartVar) {
        this.zzb.zzb(zzartVar);
    }

    public final void zzc() {
        this.zzb.zzc();
    }

    public final zzaru zzd() {
        try {
            zzarq zzarqVar = this.zzb;
            if (zzarqVar != null && zzarqVar.zza()) {
                return zzarqVar.zzd();
            }
        } catch (RemoteException unused) {
        }
        return null;
    }
}

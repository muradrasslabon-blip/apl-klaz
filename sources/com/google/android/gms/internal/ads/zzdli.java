package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzdli extends zzdid {
    private boolean zzb;

    public zzdli(Set set) {
        super(set);
    }

    public final void zza() {
        zzs(zzdlh.zza);
    }

    public final void zzb() {
        zzs(zzdld.zza);
    }

    public final synchronized void zzc() {
        zzs(zzdle.zza);
        this.zzb = true;
    }

    public final synchronized void zzd() {
        try {
            if (!this.zzb) {
                zzs(zzdlg.zza);
                this.zzb = true;
            }
            zzs(zzdlf.zza);
        } catch (Throwable th) {
            throw th;
        }
    }
}

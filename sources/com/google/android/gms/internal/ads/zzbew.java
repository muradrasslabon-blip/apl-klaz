package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzbew implements Runnable {
    final /* synthetic */ zzbex zza;

    public zzbew(zzbex zzbexVar) {
        Objects.requireNonNull(zzbexVar);
        this.zza = zzbexVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbex zzbexVar = this.zza;
        synchronized (zzbexVar.zzf()) {
            if (zzbexVar.zzg().get() && zzbexVar.zzh()) {
                zzbexVar.zzg().set(false);
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzd("App went background");
                Iterator it = zzbexVar.zzi().iterator();
                while (it.hasNext()) {
                    try {
                        ((zzbey) it.next()).zza(false);
                    } catch (Exception e) {
                        com.google.android.gms.ads.internal.util.client.zzo.zzg("", e);
                    }
                }
            } else {
                int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzd("App is still foreground");
            }
        }
    }
}

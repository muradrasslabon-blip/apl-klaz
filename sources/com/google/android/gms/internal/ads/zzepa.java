package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzepa {
    private zzeor zza;

    private zzepa(zzeor zzeorVar) {
        this.zza = zzeorVar;
    }

    public static zzepa zza(zzeor zzeorVar) {
        return new zzepa(zzeorVar);
    }

    public final zzeor zzb(Clock clock, zzeot zzeotVar, zzell zzellVar, zzfro zzfroVar) {
        zzeor zzeorVar = this.zza;
        return zzeorVar != null ? zzeorVar : new zzeor(clock, zzeotVar, zzellVar, zzfroVar);
    }

    public zzepa() {
    }
}

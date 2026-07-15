package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhmg {
    private static final zzhmg zza = new zzhmg();
    private final AtomicReference zzb = new AtomicReference(new zzhnb(new zzhmy(null), null));

    public static zzhmg zza() {
        return zza;
    }

    public final synchronized void zzb(zzhmx zzhmxVar) {
        AtomicReference atomicReference = this.zzb;
        zzhmy zzhmyVar = new zzhmy((zzhnb) atomicReference.get(), null);
        zzhmyVar.zza(zzhmxVar);
        atomicReference.set(new zzhnb(zzhmyVar, null));
    }

    public final synchronized void zzc(zzhnd zzhndVar) {
        AtomicReference atomicReference = this.zzb;
        zzhmy zzhmyVar = new zzhmy((zzhnb) atomicReference.get(), null);
        zzhmyVar.zzb(zzhndVar);
        atomicReference.set(new zzhnb(zzhmyVar, null));
    }

    public final Object zzd(zzhdc zzhdcVar, Class cls) {
        return ((zzhnb) this.zzb.get()).zzb(zzhdcVar, cls);
    }

    public final Object zze(zzhdo zzhdoVar, Class cls) {
        return ((zzhnb) this.zzb.get()).zzc(zzhdoVar, cls);
    }
}

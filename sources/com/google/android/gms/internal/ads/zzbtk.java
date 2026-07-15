package com.google.android.gms.internal.ads;

import java.util.AbstractMap;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzbtk implements zzbsb, zzbtj {
    private final zzbtj zza;
    private final HashSet zzb = new HashSet();

    public zzbtk(zzbtj zzbtjVar) {
        this.zza = zzbtjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbsb, com.google.android.gms.internal.ads.zzbsm
    public final void zza(String str) {
        this.zza.zza(str);
    }

    public final void zzf() {
        HashSet<AbstractMap.SimpleEntry> hashSet = this.zzb;
        for (AbstractMap.SimpleEntry simpleEntry : hashSet) {
            com.google.android.gms.ads.internal.util.zze.zza("Unregistering eventhandler: ".concat(String.valueOf(((zzbpe) simpleEntry.getValue()).toString())));
            this.zza.zzn((String) simpleEntry.getKey(), (zzbpe) simpleEntry.getValue());
        }
        hashSet.clear();
    }

    @Override // com.google.android.gms.internal.ads.zzbtj
    public final void zzm(String str, zzbpe zzbpeVar) {
        this.zza.zzm(str, zzbpeVar);
        this.zzb.add(new AbstractMap.SimpleEntry(str, zzbpeVar));
    }

    @Override // com.google.android.gms.internal.ads.zzbtj
    public final void zzn(String str, zzbpe zzbpeVar) {
        this.zza.zzn(str, zzbpeVar);
        this.zzb.remove(new AbstractMap.SimpleEntry(str, zzbpeVar));
    }
}

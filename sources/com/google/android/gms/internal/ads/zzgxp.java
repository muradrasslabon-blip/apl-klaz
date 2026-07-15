package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzgxp extends zzgty {
    final transient zzgto zza;

    public zzgxp(Map map, zzgto zzgtoVar) {
        super(map);
        this.zza = zzgtoVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgty, com.google.android.gms.internal.ads.zzgup
    public final /* bridge */ /* synthetic */ Collection zzc() {
        return (List) this.zza.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzgup, com.google.android.gms.internal.ads.zzgus
    public final Set zzh() {
        return zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzgup, com.google.android.gms.internal.ads.zzgus
    public final Map zzl() {
        return zzm();
    }
}

package com.google.android.gms.internal.ads;

import java.util.ListIterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzgwv extends zzgym {
    final /* synthetic */ zzgww zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgwv(zzgww zzgwwVar, ListIterator listIterator) {
        super(listIterator);
        Objects.requireNonNull(zzgwwVar);
        this.zza = zzgwwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgyl
    public final Object zza(Object obj) {
        return this.zza.zzb.apply(obj);
    }
}

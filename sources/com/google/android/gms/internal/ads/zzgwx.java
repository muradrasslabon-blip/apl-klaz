package com.google.android.gms.internal.ads;

import java.util.ListIterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzgwx extends zzgym {
    final /* synthetic */ zzgwy zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgwx(zzgwy zzgwyVar, ListIterator listIterator) {
        super(listIterator);
        Objects.requireNonNull(zzgwyVar);
        this.zza = zzgwyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgyl
    public final Object zza(Object obj) {
        return this.zza.zzb.apply(obj);
    }
}

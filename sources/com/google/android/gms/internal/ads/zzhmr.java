package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzhmr implements Iterable {
    final /* synthetic */ List zza;
    final /* synthetic */ List zzb;

    public zzhmr(zzhmu zzhmuVar, List list, List list2) {
        this.zza = list;
        this.zzb = list2;
        Objects.requireNonNull(zzhmuVar);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new zzhmt(this.zza.iterator(), this.zzb.iterator(), null);
    }
}

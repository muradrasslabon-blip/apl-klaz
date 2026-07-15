package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzgwg extends zzgvv {
    private final transient zzgwh zza;

    public zzgwg(zzgwh zzgwhVar) {
        this.zza = zzgwhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgvv, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.zza.zzr(obj);
    }

    @Override // com.google.android.gms.internal.ads.zzgvv, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new zzgwe(this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.zza.size;
    }

    @Override // com.google.android.gms.internal.ads.zzgvv
    /* JADX INFO: renamed from: zza */
    public final zzgyn iterator() {
        return new zzgwe(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzgvv
    public final boolean zzf() {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzgvv
    public final int zzg(Object[] objArr, int i) {
        zzgyo zzgyoVarListIterator = ((zzgvz) this.zza.map.values()).listIterator(0);
        while (zzgyoVarListIterator.hasNext()) {
            i = ((zzgvv) zzgyoVarListIterator.next()).zzg(objArr, i);
        }
        return i;
    }
}

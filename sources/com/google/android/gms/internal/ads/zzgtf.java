package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzgtf implements Iterable {
    final /* synthetic */ CharSequence zza;
    final /* synthetic */ zzgtl zzb;

    public zzgtf(zzgtl zzgtlVar, CharSequence charSequence) {
        this.zza = charSequence;
        Objects.requireNonNull(zzgtlVar);
        this.zzb = zzgtlVar;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.zzb.zzf(this.zza);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        zzgsq.zzb(sb, this, ", ");
        sb.append(']');
        return sb.toString();
    }
}

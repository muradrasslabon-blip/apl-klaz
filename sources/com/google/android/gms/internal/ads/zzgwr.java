package com.google.android.gms.internal.ads;

import retrofit2.q0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzgwr extends zzgyn {
    private final Object zza;
    private boolean zzb;

    public zzgwr(Object obj) {
        this.zza = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.zzb;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.zzb) {
            q0.a();
            return null;
        }
        this.zzb = true;
        return this.zza;
    }
}

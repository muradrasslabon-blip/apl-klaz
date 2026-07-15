package com.google.android.gms.internal.consent_sdk;

import retrofit2.q0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzdx extends zzeb {
    private final Object zza;
    private boolean zzb;

    public zzdx(Object obj) {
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

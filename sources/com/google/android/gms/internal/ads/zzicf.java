package com.google.android.gms.internal.ads;

import java.util.Objects;
import retrofit2.q0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzicf extends zzicg {
    final /* synthetic */ zzicn zza;
    private int zzb;
    private final int zzc;

    public zzicf(zzicn zzicnVar) {
        Objects.requireNonNull(zzicnVar);
        this.zza = zzicnVar;
        this.zzb = 0;
        this.zzc = zzicnVar.zzb();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb < this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzici
    public final byte zza() {
        int i = this.zzb;
        if (i < this.zzc) {
            this.zzb = i + 1;
            return this.zza.zza(i);
        }
        q0.a();
        return (byte) 0;
    }
}

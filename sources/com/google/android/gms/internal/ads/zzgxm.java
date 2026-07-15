package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzgxm extends zzgxl {
    final /* synthetic */ zzgxn zza;

    public zzgxm(zzgxn zzgxnVar, int i) {
        Objects.requireNonNull(zzgxnVar);
        this.zza = zzgxnVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgxl
    public final zzgwu zza() {
        return new zzgxp(this.zza.zza(), new zzgxk(2));
    }
}

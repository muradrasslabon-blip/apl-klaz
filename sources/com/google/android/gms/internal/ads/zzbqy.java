package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzbqy implements zzhaq {
    final /* synthetic */ zzbqq zza;

    public zzbqy(zzbrc zzbrcVar, zzbqq zzbqqVar) {
        this.zza = zzbqqVar;
        Objects.requireNonNull(zzbrcVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final /* bridge */ /* synthetic */ ListenableFuture zza(Object obj) {
        zzcfk zzcfkVar = new zzcfk();
        ((zzbqw) obj).zze(this.zza, new zzbqx(this, zzcfkVar));
        return zzcfkVar;
    }
}

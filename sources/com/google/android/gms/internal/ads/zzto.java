package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzto implements zzrt {
    final /* synthetic */ zztp zza;

    public /* synthetic */ zzto(zztp zztpVar, byte[] bArr) {
        Objects.requireNonNull(zztpVar);
        this.zza = zztpVar;
    }

    @Override // com.google.android.gms.internal.ads.zzrt
    public final void zza(Exception exc) {
        zzef.zzf("MediaCodecAudioRenderer", "Audio sink error", exc);
        this.zza.zzaz().zzi(exc);
    }
}

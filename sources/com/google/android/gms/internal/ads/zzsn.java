package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzsn extends AudioTrack$StreamEventCallback {
    final /* synthetic */ zzsp zza;

    public zzsn(zzsp zzspVar) {
        Objects.requireNonNull(zzspVar);
        this.zza = zzspVar;
    }

    public final void onDataRequest(AudioTrack audioTrack, int i) {
        zzee zzeeVarZzu = this.zza.zza.zzu();
        zzeeVarZzu.zze(-1, zzsm.zza);
        zzeeVarZzu.zzf();
    }

    public final void onPresentationEnded(AudioTrack audioTrack) {
        zzee zzeeVarZzu = this.zza.zza.zzu();
        zzeeVarZzu.zze(-1, zzsk.zza);
        zzeeVarZzu.zzf();
    }

    public final void onTearDown(AudioTrack audioTrack) {
        zzee zzeeVarZzu = this.zza.zza.zzu();
        zzeeVarZzu.zze(-1, zzsl.zza);
        zzeeVarZzu.zzf();
    }
}

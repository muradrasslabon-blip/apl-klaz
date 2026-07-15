package com.google.android.gms.internal.ads;

import androidx.camera.core.internal.c;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class zzade implements zzgto {
    static final /* synthetic */ zzade zza = new zzade();

    private /* synthetic */ zzade() {
    }

    @Override // com.google.android.gms.internal.ads.zzgto
    public final /* synthetic */ Object zza() {
        int i = zzadf.zza;
        try {
            return Class.forName("androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder");
        } catch (Exception e) {
            c.j(e);
            return null;
        }
    }
}

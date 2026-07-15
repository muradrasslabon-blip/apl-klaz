package com.google.android.gms.internal.ads;

import android.webkit.WebView;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzfvl implements Runnable {
    final /* synthetic */ zzfvm zza;
    private final WebView zzb;

    public zzfvl(zzfvm zzfvmVar) {
        Objects.requireNonNull(zzfvmVar);
        this.zza = zzfvmVar;
        this.zzb = zzfvmVar.zzq();
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.destroy();
    }
}

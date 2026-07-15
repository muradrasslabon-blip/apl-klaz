package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzbxm implements View.OnClickListener {
    final /* synthetic */ zzbxo zza;

    public zzbxm(zzbxo zzbxoVar) {
        Objects.requireNonNull(zzbxoVar);
        this.zza = zzbxoVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.zza.zzb(true);
    }
}

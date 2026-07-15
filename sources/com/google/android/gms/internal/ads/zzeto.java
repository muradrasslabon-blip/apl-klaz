package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.compose.ui.platform.coreshims.b;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzeto implements zzfby {
    private final Context zza;

    public zzeto(Context context) {
        this.zza = context;
    }

    @Override // com.google.android.gms.internal.ads.zzfby
    public final ListenableFuture zza() {
        return zzhbi.zza(new zzetp(b.b(this.zza, "com.google.android.gms.permission.AD_ID") == 0));
    }

    @Override // com.google.android.gms.internal.ads.zzfby
    public final int zzb() {
        return 2;
    }
}

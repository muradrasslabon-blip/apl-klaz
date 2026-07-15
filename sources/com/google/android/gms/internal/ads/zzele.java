package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.privacysandbox.ads.adservices.topics.b;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class zzele {
    private final Context zza;

    public zzele(Context context) {
        this.zza = context;
    }

    public final ListenableFuture zza(boolean z) {
        try {
            b bVar = new b(z);
            androidx.privacysandbox.ads.adservices.java.topics.a aVarA = androidx.privacysandbox.ads.adservices.java.topics.a.a(this.zza);
            return aVarA != null ? aVarA.b(bVar) : zzhbi.zzc(new IllegalStateException());
        } catch (Exception e) {
            return zzhbi.zzc(e);
        }
    }
}

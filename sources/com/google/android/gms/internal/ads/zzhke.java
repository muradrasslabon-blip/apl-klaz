package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzhke implements zzhkg {
    private final AtomicBoolean zza = new AtomicBoolean(false);

    public zzhke(boolean z) {
    }

    @Override // com.google.android.gms.internal.ads.zzhkg
    public final boolean zza() {
        return this.zza.get();
    }
}

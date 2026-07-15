package com.google.android.gms.internal.ads;

import java.io.File;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzatp implements zzats {
    final /* synthetic */ File zza;

    public zzatp(zzatt zzattVar, File file) {
        this.zza = file;
        Objects.requireNonNull(zzattVar);
    }

    @Override // com.google.android.gms.internal.ads.zzats
    public final File zza() {
        return this.zza;
    }
}

package com.google.android.gms.internal.ads;

import java.io.File;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzgel {
    private final ExecutorService zza;

    public zzgel(ExecutorService executorService) {
        this.zza = executorService;
    }

    public final zzgec zza(File file, zzifc zzifcVar, zzgsn zzgsnVar) {
        return new zzgek(file, this.zza, new zzgei(zzifcVar), zzgsnVar);
    }

    public final zzgec zzb(File file, byte[] bArr, zzgsn zzgsnVar) {
        return new zzgek(file, this.zza, new zzgee(bArr), zzgsnVar);
    }
}

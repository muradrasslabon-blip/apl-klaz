package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutorService;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.b0;
import kotlinx.coroutines.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzgas {
    public static final zzgaq zza(final ExecutorService executorService) {
        executorService.getClass();
        return new zzgaq() { // from class: com.google.android.gms.internal.ads.zzgar
            @Override // com.google.android.gms.internal.ads.zzgaq
            public final a0 zza() {
                return b0.c(new b1(executorService));
            }
        };
    }
}

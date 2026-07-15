package com.google.android.gms.internal.ads;

import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzahu implements zzahl {
    public final String zza;

    private zzahu(String str) {
        this.zza = str;
    }

    public static zzahu zzb(zzes zzesVar) {
        return new zzahu(zzesVar.zzK(zzesVar.zzd(), StandardCharsets.UTF_8));
    }

    @Override // com.google.android.gms.internal.ads.zzahl
    public final int zza() {
        return 1852994675;
    }
}

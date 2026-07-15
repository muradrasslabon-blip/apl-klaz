package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzcaw implements Callable {
    final /* synthetic */ Context zza;
    final /* synthetic */ zzcay zzb;

    public zzcaw(zzcay zzcayVar, Context context) {
        this.zza = context;
        Objects.requireNonNull(zzcayVar);
        this.zzb = zzcayVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0038  */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final /* bridge */ /* synthetic */ java.lang.Object call() {
        /*
            r6 = this;
            com.google.android.gms.internal.ads.zzcay r0 = r6.zzb
            java.util.WeakHashMap r1 = r0.zzb()
            android.content.Context r6 = r6.zza
            java.lang.Object r1 = r1.get(r6)
            com.google.android.gms.internal.ads.zzcax r1 = (com.google.android.gms.internal.ads.zzcax) r1
            if (r1 == 0) goto L38
            com.google.android.gms.internal.ads.zzbjo r2 = com.google.android.gms.internal.ads.zzbjt.zzd
            java.lang.Object r2 = r2.zze()
            java.lang.Long r2 = (java.lang.Long) r2
            long r2 = r2.longValue()
            long r4 = r1.zza
            long r4 = r4 + r2
            com.google.android.gms.common.util.Clock r2 = com.google.android.gms.ads.internal.zzt.zzk()
            long r2 = r2.currentTimeMillis()
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 >= 0) goto L2c
            goto L38
        L2c:
            com.google.android.gms.internal.ads.zzcav r1 = r1.zzb
            com.google.android.gms.internal.ads.zzcau r2 = new com.google.android.gms.internal.ads.zzcau
            r2.<init>(r6, r1)
            com.google.android.gms.internal.ads.zzcav r1 = r2.zza()
            goto L41
        L38:
            com.google.android.gms.internal.ads.zzcau r1 = new com.google.android.gms.internal.ads.zzcau
            r1.<init>(r6)
            com.google.android.gms.internal.ads.zzcav r1 = r1.zza()
        L41:
            com.google.android.gms.internal.ads.zzcax r2 = new com.google.android.gms.internal.ads.zzcax
            r2.<init>(r0, r1)
            java.util.WeakHashMap r0 = r0.zzb()
            r0.put(r6, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzcaw.call():java.lang.Object");
    }
}

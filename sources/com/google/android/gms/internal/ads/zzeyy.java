package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzeyy implements zzfby {
    private final Context zza;
    private final zzhbs zzb;

    public zzeyy(zzhbs zzhbsVar, Context context) {
        this.zzb = zzhbsVar;
        this.zza = context;
    }

    @Override // com.google.android.gms.internal.ads.zzfby
    public final ListenableFuture zza() {
        return this.zzb.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzeyx
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzc();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzfby
    public final int zzb() {
        return 57;
    }

    public final /* synthetic */ zzeyz zzc() {
        com.google.android.gms.ads.internal.zzt.zzc();
        return new zzeyz(com.google.android.gms.ads.internal.util.zzs.zzu(this.zza));
    }
}

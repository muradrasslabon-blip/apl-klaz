package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzfce implements zzfby {
    private final Context zza;
    private final zzhbs zzb;

    public zzfce(Context context, zzhbs zzhbsVar) {
        this.zza = context;
        this.zzb = zzhbsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfby
    public final ListenableFuture zza() {
        return ((Boolean) zzbjw.zzb.zze()).booleanValue() ? this.zzb.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzfcd
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzc();
            }
        }) : zzhbi.zza(new zzfcf(-1, -1));
    }

    @Override // com.google.android.gms.internal.ads.zzfby
    public final int zzb() {
        return 59;
    }

    public final /* synthetic */ zzfcf zzc() {
        Context context = this.zza;
        return new zzfcf(zzbhp.zzc(context), zzbhp.zzd(context));
    }
}

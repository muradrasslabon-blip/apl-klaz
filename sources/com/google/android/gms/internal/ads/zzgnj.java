package com.google.android.gms.internal.ads;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzgnj implements zzimi {
    private final zzimr zza;

    private zzgnj(zzimr zzimrVar) {
        this.zza = zzimrVar;
    }

    public static zzgnj zza(zzimr zzimrVar) {
        return new zzgnj(zzimrVar);
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new File(new File(new File((File) this.zza.zzb(), "drgd"), ApsMetricsDataMap.APSMETRICS_FIELD_VERSION), "pcam.jar");
    }
}

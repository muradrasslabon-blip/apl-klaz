package com.google.android.gms.internal.ads;

import androidx.compose.material.c;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzglm {
    private final zzauq zza;
    private final long zzb;
    private final long zzc;
    private final String zzd;

    private zzglm(zzauq zzauqVar, long j, long j2, String str) {
        this.zza = zzauqVar;
        this.zzb = j;
        this.zzc = j2;
        this.zzd = str;
    }

    public static /* synthetic */ zzglm zza(zzauq zzauqVar, byte[] bArr, boolean z) {
        zzauqVar.zza();
        zzauqVar.zzb(bArr);
        List list = (List) zzauqVar.zzc(Optional.empty());
        long jLongValue = ((Long) list.get(0)).longValue();
        long jLongValue2 = ((Long) list.get(1)).longValue();
        long jLongValue3 = ((Long) list.get(2)).longValue();
        zzauqVar.zzd(jLongValue, Optional.empty());
        String strZza = zzgdj.zza(zzaut.zza(), false);
        int length = strZza.length();
        String str = true != z ? "" : "-s";
        return new zzglm(zzauqVar, jLongValue2, jLongValue3, c.k(new StringBuilder(str.length() + length + 12), "3.869425873.", strZza, str));
    }

    public final /* synthetic */ String zzb(Map map) {
        return zzgdj.zza((byte[]) this.zza.zzd(this.zzb, Optional.of(map)), true);
    }

    public final /* synthetic */ void zzc(Map map) {
        this.zza.zzd(this.zzc, Optional.of(map));
    }

    public final /* synthetic */ String zzd() {
        return this.zzd;
    }
}

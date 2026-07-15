package com.google.android.gms.internal.ads;

import android.app.AppOpsManager$OnOpActiveChangedListener;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzbbt implements AppOpsManager$OnOpActiveChangedListener {
    final /* synthetic */ zzbbu zza;

    public zzbbt(zzbbu zzbbuVar) {
        Objects.requireNonNull(zzbbuVar);
        this.zza = zzbbuVar;
    }

    public final void onOpActiveChanged(String str, int i, String str2, boolean z) {
        zzbbu zzbbuVar = this.zza;
        if (z) {
            zzbbuVar.zze(System.currentTimeMillis());
            zzbbuVar.zzh(true);
            return;
        }
        long jZzf = zzbbuVar.zzf();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jZzf > 0 && jCurrentTimeMillis >= zzbbuVar.zzf()) {
            zzbbuVar.zzg(jCurrentTimeMillis - zzbbuVar.zzf());
        }
        zzbbuVar.zzh(false);
    }
}

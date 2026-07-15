package com.google.android.gms.internal.ads;

import android.content.pm.ApkChecksum;
import android.content.pm.PackageManager$OnChecksumsReadyListener;
import com.google.android.exoplayer2.extractor.mp3.c;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzazd implements PackageManager$OnChecksumsReadyListener {
    final zzhcb zza = zzhcb.zze();

    public final void onChecksumsReady(List list) {
        int size;
        int i;
        if (list == null) {
            this.zza.zza("");
            return;
        }
        try {
            size = list.size();
        } catch (Throwable unused) {
        }
        for (i = 0; i < size; i++) {
            ApkChecksum apkChecksumC = c.c(list.get(i));
            if (apkChecksumC.getType() == 8) {
                zzhcb zzhcbVar = this.zza;
                zzgyu zzgyuVarZzi = zzgyu.zzn().zzi();
                byte[] value = apkChecksumC.getValue();
                zzhcbVar.zza(zzgyuVarZzi.zzj(value, 0, value.length));
                return;
            }
            this.zza.zza("");
        }
        this.zza.zza("");
    }
}

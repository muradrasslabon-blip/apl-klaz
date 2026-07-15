package com.google.android.gms.internal.ads;

import com.google.gson.internal.b;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzamy {
    public static void zza(zzamz zzamzVar, zzand zzandVar, zzds zzdsVar) {
        for (int i = 0; i < zzamzVar.zza(); i++) {
            long jZzb = zzamzVar.zzb(i);
            List listZzc = zzamzVar.zzc(jZzb);
            if (!listZzc.isEmpty()) {
                if (i == zzamzVar.zza() - 1) {
                    b.r();
                    return;
                } else {
                    long jZzb2 = zzamzVar.zzb(i + 1) - zzamzVar.zzb(i);
                    if (jZzb2 > 0) {
                        zzdsVar.zza(new zzamw(listZzc, jZzb, jZzb2));
                    }
                }
            }
        }
    }
}

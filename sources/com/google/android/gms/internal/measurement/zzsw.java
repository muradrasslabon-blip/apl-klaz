package com.google.android.gms.internal.measurement;

import java.io.OutputStream;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzsw implements zzrt {
    private zzro[] zza;

    private zzsw() {
    }

    public static zzsw zzb() {
        return new zzsw();
    }

    @Override // com.google.android.gms.internal.measurement.zzrt
    public final /* bridge */ /* synthetic */ Object zza(zzrs zzrsVar) {
        List listZzd = zzrsVar.zzd(zzrsVar.zza().zzj(zzrsVar.zzb()));
        zzro[] zzroVarArr = this.zza;
        if (zzroVarArr != null) {
            zzroVarArr[0].zza(listZzd);
        }
        return (OutputStream) listZzd.get(0);
    }

    public final zzsw zzc(zzro... zzroVarArr) {
        this.zza = zzroVarArr;
        return this;
    }
}

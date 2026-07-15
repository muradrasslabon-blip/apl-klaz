package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzfyl {
    final /* synthetic */ zzfym zza;
    private final byte[] zzb;
    private int zzc;
    private int zzd;

    public /* synthetic */ zzfyl(zzfym zzfymVar, byte[] bArr, byte[] bArr2) {
        Objects.requireNonNull(zzfymVar);
        this.zza = zzfymVar;
        this.zzb = bArr;
    }

    public final synchronized void zza() {
        try {
            zzfym zzfymVar = this.zza;
            if (zzfymVar.zzb) {
                zzfyp zzfypVar = zzfymVar.zza;
                zzfypVar.zzg(this.zzb);
                zzfypVar.zzh(this.zzc);
                zzfypVar.zzi(this.zzd);
                zzfypVar.zzf(null);
                zzfypVar.zze();
            }
        } catch (RemoteException unused) {
        }
    }

    public final zzfyl zzb(int i) {
        this.zzc = i;
        return this;
    }

    public final zzfyl zzc(int i) {
        this.zzd = i;
        return this;
    }
}

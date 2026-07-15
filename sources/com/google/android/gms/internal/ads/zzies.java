package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzies implements zzifa {
    private final zzifa[] zza;

    public zzies(zzifa... zzifaVarArr) {
        this.zza = zzifaVarArr;
    }

    @Override // com.google.android.gms.internal.ads.zzifa
    public final boolean zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.zza[i].zzb(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzifa
    public final zziez zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            zzifa zzifaVar = this.zza[i];
            if (zzifaVar.zzb(cls)) {
                return zzifaVar.zzc(cls);
            }
        }
        UjDApXYJO.a.i("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }
}

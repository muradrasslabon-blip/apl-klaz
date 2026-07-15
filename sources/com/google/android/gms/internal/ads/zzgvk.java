package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzgvk extends zzgvm {
    public zzgvk() {
        super(null);
    }

    public static final zzgvm zzf(int i) {
        return i < 0 ? zzgvm.zzb : i > 0 ? zzgvm.zzc : zzgvm.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzgvm
    public final zzgvm zza(Object obj, Object obj2, Comparator comparator) {
        return zzf(comparator.compare(obj, obj2));
    }

    @Override // com.google.android.gms.internal.ads.zzgvm
    public final zzgvm zzb(int i, int i2) {
        return zzf(Integer.compare(i, i2));
    }

    @Override // com.google.android.gms.internal.ads.zzgvm
    public final zzgvm zzc(boolean z, boolean z2) {
        return zzf(Boolean.compare(z2, z));
    }

    @Override // com.google.android.gms.internal.ads.zzgvm
    public final zzgvm zzd(boolean z, boolean z2) {
        return zzf(Boolean.compare(z, z2));
    }

    @Override // com.google.android.gms.internal.ads.zzgvm
    public final int zze() {
        return 0;
    }
}

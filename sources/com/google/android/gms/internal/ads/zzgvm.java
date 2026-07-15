package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class zzgvm {
    private static final zzgvm zza = new zzgvk();
    private static final zzgvm zzb = new zzgvl(-1);
    private static final zzgvm zzc = new zzgvl(1);

    public /* synthetic */ zzgvm(byte[] bArr) {
    }

    public static zzgvm zzg() {
        return zza;
    }

    public abstract zzgvm zza(Object obj, Object obj2, Comparator comparator);

    public abstract zzgvm zzb(int i, int i2);

    public abstract zzgvm zzc(boolean z, boolean z2);

    public abstract zzgvm zzd(boolean z, boolean z2);

    public abstract int zze();
}

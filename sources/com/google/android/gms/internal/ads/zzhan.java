package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzhan extends zzhal {
    public /* synthetic */ zzhan(byte[] bArr) {
        super(null);
    }

    @Override // com.google.android.gms.internal.ads.zzhal
    public final void zza(zzhao zzhaoVar, Set set, Set set2) {
        synchronized (zzhaoVar) {
            try {
                if (zzhaoVar.seenExceptionsField == null) {
                    zzhaoVar.seenExceptionsField = set2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhal
    public final int zzb(zzhao zzhaoVar) {
        int i;
        synchronized (zzhaoVar) {
            i = zzhaoVar.remainingField - 1;
            zzhaoVar.remainingField = i;
        }
        return i;
    }

    private zzhan() {
        throw null;
    }
}

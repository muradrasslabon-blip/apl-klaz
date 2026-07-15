package com.google.android.gms.internal.ads;

import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzham extends zzhal {
    private static final AtomicReferenceFieldUpdater zza = AtomicReferenceFieldUpdater.newUpdater(zzhao.class, Set.class, "seenExceptionsField");
    private static final AtomicIntegerFieldUpdater zzb = AtomicIntegerFieldUpdater.newUpdater(zzhao.class, "remainingField");

    public /* synthetic */ zzham(byte[] bArr) {
        super(null);
    }

    @Override // com.google.android.gms.internal.ads.zzhal
    public final void zza(zzhao zzhaoVar, Set set, Set set2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = zza;
        while (!atomicReferenceFieldUpdater.compareAndSet(zzhaoVar, null, set2) && atomicReferenceFieldUpdater.get(zzhaoVar) == null) {
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhal
    public final int zzb(zzhao zzhaoVar) {
        return zzb.decrementAndGet(zzhaoVar);
    }

    private zzham() {
        throw null;
    }
}

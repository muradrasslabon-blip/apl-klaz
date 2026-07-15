package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzgwo extends zzgtx {
    final /* synthetic */ Iterator zza;
    final /* synthetic */ zzgsx zzb;

    public zzgwo(Iterator it, zzgsx zzgsxVar) {
        this.zza = it;
        this.zzb = zzgsxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgtx
    public final Object zza() {
        zzgsx zzgsxVar;
        Object next;
        do {
            Iterator it = this.zza;
            if (!it.hasNext()) {
                zzb();
                return null;
            }
            zzgsxVar = this.zzb;
            next = it.next();
        } while (!zzgsxVar.zza(next));
        return next;
    }
}

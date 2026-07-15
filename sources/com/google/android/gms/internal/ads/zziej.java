package com.google.android.gms.internal.ads;

import com.google.gson.internal.b;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zziej implements Map.Entry {
    private final Map.Entry zza;

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.zza.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        zziel zzielVar = (zziel) this.zza.getValue();
        if (zzielVar == null) {
            return null;
        }
        zzielVar.zzd(null);
        return zzielVar.zza;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj instanceof zzifc) {
            return ((zziel) this.zza.getValue()).zza((zzifc) obj);
        }
        b.n("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        return null;
    }

    public final zziel zza() {
        return (zziel) this.zza.getValue();
    }
}

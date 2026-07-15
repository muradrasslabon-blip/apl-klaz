package com.google.android.gms.internal.measurement;

import com.google.gson.internal.b;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
final class zzaej implements Map.Entry {
    private final Map.Entry zza;

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.zza.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        zzael zzaelVar = (zzael) this.zza.getValue();
        if (zzaelVar == null) {
            return null;
        }
        zzaelVar.zzd(null);
        return zzaelVar.zza;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj instanceof zzafc) {
            return ((zzael) this.zza.getValue()).zza((zzafc) obj);
        }
        b.n("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        return null;
    }

    public final zzael zza() {
        return (zzael) this.zza.getValue();
    }
}

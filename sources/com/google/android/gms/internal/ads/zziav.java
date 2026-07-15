package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zziav extends zziat {
    private final zzibj zza = new zzibj(false);

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof zziav) && ((zziav) obj).zza.equals(this.zza);
        }
        return true;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final void zza(String str, zziat zziatVar) {
        this.zza.put(str, zziatVar);
    }

    public final Set zzb() {
        return this.zza.entrySet();
    }

    public final boolean zzc(String str) {
        return this.zza.containsKey(str);
    }

    public final zziat zzh(String str) {
        return (zziat) this.zza.get(str);
    }
}

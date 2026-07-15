package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzwo {
    private final Map zza = new HashMap();
    private final Map zzb = new HashMap();
    private zzhi zzc;

    public zzwo(zzafv zzafvVar, zzanc zzancVar) {
    }

    public final void zza(zzhi zzhiVar) {
        if (zzhiVar != this.zzc) {
            this.zzc = zzhiVar;
            this.zza.clear();
            this.zzb.clear();
        }
    }
}

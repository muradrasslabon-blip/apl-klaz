package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzjr {
    private final Map zza;
    private zzit zzb;

    public /* synthetic */ zzjr(zzlb zzlbVar, int i, byte[] bArr) {
        Objects.requireNonNull(zzlbVar);
        this.zza = new HashMap();
        this.zzb = zzit.zza;
    }

    private static final zzit zzb(zzit zzitVar, List list) {
        zzis zzisVar = new zzis(zzitVar, null);
        HashSet hashSet = new HashSet(list);
        for (String str : zzitVar.zza()) {
            if (!hashSet.contains(str)) {
                zzisVar.zzf(str);
            }
        }
        return zzisVar.zzg();
    }

    public final /* synthetic */ void zza(zzit zzitVar) {
        for (Map.Entry entry : new HashMap(this.zza).entrySet()) {
            zziu zziuVar = (zziu) entry.getKey();
            List list = (List) entry.getValue();
            if (!zzb(zzitVar, list).equals(zzb(this.zzb, list))) {
                zziuVar.zza();
            }
        }
        this.zzb = zzitVar;
    }
}

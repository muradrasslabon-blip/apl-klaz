package com.google.android.gms.internal.ads;

import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class zzfwd extends zzfwe {
    protected final HashSet zza;
    protected final JSONObject zzb;
    protected final long zzc;

    public zzfwd(zzfvw zzfvwVar, HashSet hashSet, JSONObject jSONObject, long j) {
        super(zzfvwVar);
        this.zza = new HashSet(hashSet);
        this.zzb = jSONObject;
        this.zzc = j;
    }
}

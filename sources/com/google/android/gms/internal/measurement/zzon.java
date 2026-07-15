package com.google.android.gms.internal.measurement;

import android.content.Context;
import com.google.common.base.f;
import com.google.common.collect.n0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
final class zzon {
    private final f zza;
    private final boolean zzb;
    private final n0 zzc;
    private volatile String zzd = null;

    public zzon(f fVar, boolean z, boolean z2, boolean z3, boolean z4, n0 n0Var) {
        this.zza = fVar;
        this.zzb = z3;
        this.zzc = n0Var;
    }

    public final String zza(Context context) {
        String str = this.zzd;
        if (str != null) {
            return str;
        }
        String str2 = (String) this.zza.apply(context);
        this.zzd = str2;
        return str2;
    }

    public final boolean zzb() {
        return this.zzb;
    }

    public final n0 zzc() {
        return this.zzc;
    }
}

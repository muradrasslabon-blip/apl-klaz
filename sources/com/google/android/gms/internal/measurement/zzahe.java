package com.google.android.gms.internal.measurement;

import com.google.common.base.l;
import com.google.common.base.o;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzahe implements l {
    private static final zzahe zza = new zzahe();
    private final l zzb = new o(new zzahg());

    public static String zza() {
        return zza.get().zza();
    }

    public static String zzb() {
        return zza.get().zzb();
    }

    public static String zzc() {
        return zza.get().zzc();
    }

    @Override // com.google.common.base.l
    /* JADX INFO: renamed from: zzd, reason: merged with bridge method [inline-methods] */
    public final zzahf get() {
        return (zzahf) this.zzb.get();
    }
}

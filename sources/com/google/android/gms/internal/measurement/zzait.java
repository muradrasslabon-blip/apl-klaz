package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzait implements zzais {

    @Deprecated
    public static final zzom zza = zzagr.zzc().zza("measurement.session_stitching_token_enabled", false);

    @Override // com.google.android.gms.internal.measurement.zzais
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzais
    public final boolean zzb() {
        return ((Boolean) zza.get()).booleanValue();
    }
}

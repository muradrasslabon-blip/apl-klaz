package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzdt extends zzdq {
    private final zzdv zza;

    public zzdt(zzdv zzdvVar, int i) {
        super(zzdvVar.size(), i);
        this.zza = zzdvVar;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzdq
    public final Object zza(int i) {
        return this.zza.get(i);
    }
}

package com.google.android.gms.internal.consent_sdk;

import com.google.android.ump.c;
import com.google.android.ump.h;
import com.google.android.ump.i;
import com.google.android.ump.j;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzbc implements j, i {
    private final j zza;
    private final i zzb;

    public /* synthetic */ zzbc(j jVar, i iVar, zzbd zzbdVar) {
        this.zza = jVar;
        this.zzb = iVar;
    }

    @Override // com.google.android.ump.i
    public final void onConsentFormLoadFailure(h hVar) {
        this.zzb.onConsentFormLoadFailure(hVar);
    }

    @Override // com.google.android.ump.j
    public final void onConsentFormLoadSuccess(c cVar) {
        this.zza.onConsentFormLoadSuccess(cVar);
    }
}

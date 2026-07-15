package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import com.google.android.ump.b;
import com.google.android.ump.c;
import com.google.android.ump.j;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zzbo implements j {
    public final /* synthetic */ Activity zza;
    public final /* synthetic */ b zzb;

    @Override // com.google.android.ump.j
    public final void onConsentFormLoadSuccess(c cVar) {
        cVar.show(this.zza, null);
    }
}

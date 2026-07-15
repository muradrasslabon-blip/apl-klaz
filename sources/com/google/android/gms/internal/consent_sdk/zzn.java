package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.confiant.android.sdk.x3;
import com.google.android.ump.a;
import com.google.android.ump.g;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzn {
    private final Application zza;
    private final zzaq zzb;

    public zzn(Application application, zzaq zzaqVar) {
        this.zza = application;
        this.zzb = zzaqVar;
    }

    public final zzcl zzc(Activity activity, g gVar) {
        gVar.getClass();
        x3 x3Var = new x3(this.zza, 10);
        boolean z = true;
        if (!zzdb.zza(true) && !((ArrayList) x3Var.b).contains(zzct.zza((Context) x3Var.c))) {
            z = false;
        }
        return zzp.zza(new zzp(this, activity, new a(z, x3Var), gVar, null));
    }
}

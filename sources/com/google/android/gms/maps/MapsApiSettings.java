package com.google.android.gms.maps;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.maps.internal.zzcc;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class MapsApiSettings {
    public static final /* synthetic */ int zza = 0;
    private static final String zzb = "MapsApiSettings";

    private MapsApiSettings() {
    }

    public static void addInternalUsageAttributionId(Context context, String str) {
        try {
            zzcc.zzb(new zzaj(context, str));
        } catch (RemoteException e) {
            Log.e(zzb, "Failed to add internal usage attribution id.", e);
        }
    }
}

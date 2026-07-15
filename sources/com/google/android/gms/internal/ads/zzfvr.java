package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.IntentFilter;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzfvr {
    private static int zza = 2;

    public static void zza(Context context) {
        context.registerReceiver(new zzfvq(), new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"));
    }

    public static int zzb() {
        if (zzfvn.zzb() != zzfua.CTV) {
            return 2;
        }
        return zza;
    }
}

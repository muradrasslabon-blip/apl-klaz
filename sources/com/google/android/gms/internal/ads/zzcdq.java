package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzcdq implements SharedPreferences.OnSharedPreferenceChangeListener {
    final /* synthetic */ zzcdt zza;
    private final String zzb;

    public zzcdq(zzcdt zzcdtVar, String str) {
        Objects.requireNonNull(zzcdtVar);
        this.zza = zzcdtVar;
        this.zzb = str;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        zzcdt zzcdtVar = this.zza;
        synchronized (zzcdtVar) {
            try {
                Iterator it = zzcdtVar.zzd().iterator();
                while (it.hasNext()) {
                    ((zzcdr) it.next()).zza(sharedPreferences, this.zzb, str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

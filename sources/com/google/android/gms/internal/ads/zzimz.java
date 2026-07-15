package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.browser.customtabs.l;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzimz extends l {
    private final WeakReference zza;

    public zzimz(zzbjf zzbjfVar) {
        this.zza = new WeakReference(zzbjfVar);
    }

    @Override // androidx.browser.customtabs.l
    public final void onCustomTabsServiceConnected(ComponentName componentName, CustomTabsClient customTabsClient) {
        zzbjf zzbjfVar = (zzbjf) this.zza.get();
        if (zzbjfVar != null) {
            zzbjfVar.zzf(customTabsClient);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        zzbjf zzbjfVar = (zzbjf) this.zza.get();
        if (zzbjfVar != null) {
            zzbjfVar.zzg();
        }
    }
}

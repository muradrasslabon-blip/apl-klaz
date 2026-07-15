package com.google.android.gms.internal.ads;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzgpc extends ConnectivityManager.NetworkCallback {
    final /* synthetic */ zzgpe zza;

    public zzgpc(zzgpe zzgpeVar) {
        Objects.requireNonNull(zzgpeVar);
        this.zza = zzgpeVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        zzgpe zzgpeVar = this.zza;
        synchronized (zzgpeVar) {
            zzgpeVar.zzf(networkCapabilities);
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        zzgpe zzgpeVar = this.zza;
        synchronized (zzgpeVar) {
            zzgpeVar.zzf(null);
        }
    }
}

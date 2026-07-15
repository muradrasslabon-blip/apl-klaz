package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzfvz implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        if (zzfwc.zzc != null) {
            zzfwc.zzc.post(zzfwc.zzk);
            zzfwc.zzc.postDelayed(zzfwc.zzl, 200L);
        }
    }
}

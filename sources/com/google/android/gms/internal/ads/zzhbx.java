package com.google.android.gms.internal.ads;

import androidx.compose.material.c;
import com.google.android.gms.internal.ads.zzhab;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzhbx extends zzhab.zzf implements Runnable {
    private final Runnable zza;

    public zzhbx(Runnable runnable) {
        runnable.getClass();
        this.zza = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.zza.run();
        } catch (Throwable th) {
            zzb(th);
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhab
    public final String zzd() {
        String string = this.zza.toString();
        return c.k(new StringBuilder(string.length() + 7), "task=[", string, "]");
    }
}

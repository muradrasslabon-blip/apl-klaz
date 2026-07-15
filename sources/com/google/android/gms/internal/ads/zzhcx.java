package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhcx {
    private final OutputStream zza;

    private zzhcx(OutputStream outputStream) {
        this.zza = outputStream;
    }

    public static zzhcx zzb(OutputStream outputStream) {
        return new zzhcx(outputStream);
    }

    public final void zza(zzhso zzhsoVar) throws IOException {
        try {
            zzhsoVar.zzaO(this.zza);
        } finally {
            this.zza.close();
        }
    }
}

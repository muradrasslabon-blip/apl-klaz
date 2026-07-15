package com.google.android.gms.internal.ads;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhcw implements zzhdp {
    private final InputStream zza;

    private zzhcw(InputStream inputStream) {
        this.zza = inputStream;
    }

    public static zzhdp zza(byte[] bArr) {
        return new zzhcw(new ByteArrayInputStream(bArr));
    }

    @Override // com.google.android.gms.internal.ads.zzhdp
    public final zzhso zzb() throws IOException {
        try {
            return zzhso.zzg(this.zza, zzidb.zza());
        } finally {
            this.zza.close();
        }
    }
}

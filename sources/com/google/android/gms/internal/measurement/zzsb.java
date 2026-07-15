package com.google.android.gms.internal.measurement;

import android.net.Uri;
import com.google.common.collect.e0;
import com.google.common.collect.i0;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzsb {
    private final Uri.Builder zza = new Uri.Builder().scheme("file").authority("").path("/");
    private final e0 zzb = i0.k();

    private zzsb() {
    }

    public final zzsb zza(File file) {
        this.zza.path(file.getAbsolutePath());
        return this;
    }

    public final Uri zzb() {
        return this.zza.encodedFragment(zzsp.zzb(this.zzb.d())).build();
    }

    public /* synthetic */ zzsb(byte[] bArr) {
    }
}

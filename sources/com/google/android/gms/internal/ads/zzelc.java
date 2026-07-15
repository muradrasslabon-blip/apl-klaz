package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
import androidx.privacysandbox.ads.adservices.java.measurement.b;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class zzelc {
    private b zza;
    private final Context zzb;

    public zzelc(Context context) {
        this.zzb = context;
    }

    public final ListenableFuture zza() {
        try {
            androidx.privacysandbox.ads.adservices.java.measurement.a aVarA = b.a(this.zzb);
            this.zza = aVarA;
            return aVarA == null ? zzhbi.zzc(new IllegalStateException("MeasurementManagerFutures is null")) : aVarA.b();
        } catch (Exception e) {
            return zzhbi.zzc(e);
        }
    }

    public final ListenableFuture zzb(Uri uri, InputEvent inputEvent) {
        try {
            b bVar = this.zza;
            Objects.requireNonNull(bVar);
            return bVar.c(uri, inputEvent);
        } catch (Exception e) {
            return zzhbi.zzc(e);
        }
    }
}

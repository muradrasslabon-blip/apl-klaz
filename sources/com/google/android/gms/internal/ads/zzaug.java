package com.google.android.gms.internal.ads;

import com.adyen.checkout.components.core.internal.data.model.i;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzaug extends zzilt implements Closeable {
    static {
        zzima.zzb(zzaug.class);
    }

    public zzaug(zzilu zziluVar, zzauf zzaufVar) {
        zzd(zziluVar, zziluVar.zzb(), zzaufVar);
    }

    @Override // com.google.android.gms.internal.ads.zzilt
    public final String toString() {
        String string = this.zzc.toString();
        StringBuilder sb = new StringBuilder(i.a(7, string));
        sb.append("model(");
        sb.append(string);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzilt, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}

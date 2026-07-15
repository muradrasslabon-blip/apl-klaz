package com.google.android.gms.internal.ads;

import androidx.camera.core.internal.c;
import java.security.GeneralSecurityException;
import java.util.Objects;
import javax.crypto.Mac;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zziaa extends ThreadLocal {
    final /* synthetic */ zziab zza;

    public zziaa(zziab zziabVar) {
        Objects.requireNonNull(zziabVar);
        this.zza = zziabVar;
    }

    @Override // java.lang.ThreadLocal
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final Mac initialValue() {
        try {
            zzhzm zzhzmVar = zzhzm.zzb;
            zziab zziabVar = this.zza;
            Mac mac = (Mac) zzhzmVar.zzb(zziabVar.zzb());
            mac.init(zziabVar.zzc());
            return mac;
        } catch (GeneralSecurityException e) {
            c.j(e);
            return null;
        }
    }
}

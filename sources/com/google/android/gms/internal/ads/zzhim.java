package com.google.android.gms.internal.ads;

import androidx.camera.core.internal.c;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzhim extends ThreadLocal {
    public static final Cipher zza() {
        try {
            return (Cipher) zzhzm.zza.zzb("AES/GCM/NoPadding");
        } catch (GeneralSecurityException e) {
            c.j(e);
            return null;
        }
    }

    @Override // java.lang.ThreadLocal
    public final /* bridge */ /* synthetic */ Object initialValue() {
        return zza();
    }
}

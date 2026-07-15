package com.google.android.gms.internal.measurement;

import android.net.Uri;
import androidx.compose.material.c;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public interface zzsx {
    String zzc();

    default InputStream zzd(Uri uri) throws zzsk {
        throw new zzsk("openForRead not supported by ".concat(String.valueOf(zzc())));
    }

    default boolean zze(Uri uri) throws zzsk {
        throw new zzsk("exists not supported by ".concat(String.valueOf(zzc())));
    }

    default File zzg(Uri uri) {
        String strZzc = zzc();
        String strValueOf = String.valueOf(uri);
        throw new zzsk(c.l(new StringBuilder(String.valueOf(strZzc).length() + 28 + strValueOf.length()), "Cannot convert uri to file ", strZzc, " ", strValueOf));
    }

    default OutputStream zzj(Uri uri) throws zzsk {
        throw new zzsk("openForWrite not supported by ".concat(String.valueOf(zzc())));
    }

    default void zzk(Uri uri) throws zzsk {
        throw new zzsk("deleteFile not supported by ".concat(String.valueOf(zzc())));
    }

    default void zzl(Uri uri, Uri uri2) throws zzsk {
        throw new zzsk("rename not supported by ".concat(String.valueOf(zzc())));
    }
}

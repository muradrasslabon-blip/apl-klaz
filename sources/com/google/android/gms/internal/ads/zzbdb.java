package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.ApkChecksum;
import android.content.pm.PackageManager;
import android.content.pm.PackageManager$OnChecksumsReadyListener;
import android.os.Build;
import com.google.android.exoplayer2.extractor.mp3.c;
import java.security.cert.CertificateEncodingException;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzbdb {
    public static String zza(Context context, String str, List list, Executor executor) throws PackageManager.NameNotFoundException, CertificateEncodingException {
        if (Build.VERSION.SDK_INT <= 30 && !Build.VERSION.CODENAME.equals("S")) {
            return null;
        }
        final zzhcb zzhcbVarZze = zzhcb.zze();
        context.getPackageManager().requestChecksums(str, false, 8, list, new PackageManager$OnChecksumsReadyListener() { // from class: com.google.android.gms.internal.ads.zzbda
            public final /* synthetic */ void onChecksumsReady(List list2) {
                zzhcb zzhcbVar = zzhcbVarZze;
                if (list2 == null) {
                    zzhcbVar.zza((Object) null);
                    return;
                }
                try {
                    int size = list2.size();
                    for (int i = 0; i < size; i++) {
                        ApkChecksum apkChecksumC = c.c(list2.get(i));
                        if (apkChecksumC.getType() == 8) {
                            zzhcbVar.zza(zzbbo.zza(apkChecksumC.getValue()));
                            return;
                        }
                    }
                    zzhcbVar.zza((Object) null);
                } catch (Throwable unused) {
                    zzhcbVar.zza((Object) null);
                }
            }
        });
        return (String) zzhcbVarZze.get();
    }
}

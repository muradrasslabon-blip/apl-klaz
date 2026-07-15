package com.google.android.gms.internal.ads;

import com.adjust.sdk.Constants;
import com.google.gson.internal.b;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhyx {
    private static final Charset zza = Charset.forName(Constants.ENCODING);

    public static byte[] zza(String str, int i) {
        byte[] bytes = str.getBytes(zza);
        int length = bytes.length;
        zzhyw zzhywVar = new zzhyw(2, new byte[(length * 3) / 4]);
        if (!zzhywVar.zza(bytes, 0, length, true)) {
            b.n("bad base-64");
            return null;
        }
        int i2 = zzhywVar.zzb;
        byte[] bArr = zzhywVar.zza;
        if (i2 == bArr.length) {
            return bArr;
        }
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, 0, bArr2, 0, i2);
        return bArr2;
    }
}

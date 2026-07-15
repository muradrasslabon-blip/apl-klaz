package com.google.android.gms.internal.ads;

import java.io.UnsupportedEncodingException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public class zzaua extends zzasx {
    private final Object zza;
    private final zzatc zzb;

    public zzaua(int i, String str, zzatc zzatcVar, zzatb zzatbVar) {
        super(i, str, zzatbVar);
        this.zza = new Object();
        this.zzb = zzatcVar;
    }

    @Override // com.google.android.gms.internal.ads.zzasx
    public final zzatd zzr(zzast zzastVar) {
        String str;
        String str2;
        try {
            byte[] bArr = zzastVar.zzb;
            Map map = zzastVar.zzc;
            String str3 = "ISO-8859-1";
            if (map != null && (str2 = (String) map.get("Content-Type")) != null) {
                String[] strArrSplit = str2.split(";", 0);
                int i = 1;
                while (true) {
                    if (i >= strArrSplit.length) {
                        break;
                    }
                    String[] strArrSplit2 = strArrSplit[i].trim().split("=", 0);
                    if (strArrSplit2.length == 2 && strArrSplit2[0].equals("charset")) {
                        str3 = strArrSplit2[1];
                        break;
                    }
                    i++;
                }
            }
            str = new String(bArr, str3);
        } catch (UnsupportedEncodingException unused) {
            str = new String(zzastVar.zzb);
        }
        return zzatd.zza(str, zzatu.zza(zzastVar));
    }

    @Override // com.google.android.gms.internal.ads.zzasx
    /* JADX INFO: renamed from: zzz, reason: merged with bridge method [inline-methods] */
    public void zzs(String str) {
        zzatc zzatcVar;
        synchronized (this.zza) {
            zzatcVar = this.zzb;
        }
        zzatcVar.zza(str);
    }
}

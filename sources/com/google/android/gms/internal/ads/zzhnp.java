package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhnp extends RuntimeException {
    public zzhnp(String str) {
        super(str);
    }

    public static Object zza(zzhno zzhnoVar) {
        try {
            return zzhnoVar.zza();
        } catch (Exception e) {
            throw new zzhnp(e);
        }
    }

    public zzhnp(String str, Throwable th) {
        super(str, th);
    }

    public zzhnp(Throwable th) {
        super(th);
    }
}

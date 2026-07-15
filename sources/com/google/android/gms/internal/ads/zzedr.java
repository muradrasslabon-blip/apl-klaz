package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public class zzedr extends Exception {
    private final int zza;

    public zzedr(int i, String str, Throwable th) {
        super(str, th);
        this.zza = 1;
    }

    public final int zza() {
        return this.zza;
    }

    public zzedr(int i, String str) {
        super(str);
        this.zza = i;
    }

    public zzedr(int i) {
        this.zza = i;
    }
}

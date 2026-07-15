package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public class zzhk extends IOException {
    public final int zza;

    public zzhk(int i) {
        this.zza = i;
    }

    public zzhk(String str, int i) {
        super(str);
        this.zza = i;
    }

    public zzhk(String str, Throwable th, int i) {
        super(str, th);
        this.zza = i;
    }

    public zzhk(Throwable th, int i) {
        super(th);
        this.zza = i;
    }
}

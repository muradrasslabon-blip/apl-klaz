package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public interface zzmw {
    static boolean zzac(int i, boolean z) {
        int i2 = i & 7;
        if (i2 != 4) {
            return z && i2 == 3;
        }
        return true;
    }

    String zzU();

    int zza();

    int zzad(zzv zzvVar);

    int zzu();

    default void zzw() {
    }

    default void zzv(zzmv zzmvVar) {
    }
}

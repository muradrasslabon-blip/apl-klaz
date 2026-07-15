package com.google.android.gms.internal.ads;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzazg implements Runnable {
    public /* synthetic */ zzazg(byte[] bArr) {
    }

    @Override // java.lang.Runnable
    public final void run() {
        CountDownLatch countDownLatch;
        try {
            zzazh.zzd = MessageDigest.getInstance("MD5");
            countDownLatch = zzazh.zzb;
        } catch (NoSuchAlgorithmException unused) {
            countDownLatch = zzazh.zzb;
        } catch (Throwable th) {
            zzazh.zzb.countDown();
            throw th;
        }
        countDownLatch.countDown();
    }

    private zzazg() {
        throw null;
    }
}

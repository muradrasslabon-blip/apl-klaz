package com.google.common.util.concurrent;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class m {
    public static /* synthetic */ boolean a(Unsafe unsafe, s sVar, long j, r rVar, r rVar2) {
        while (!unsafe.compareAndSwapObject(sVar, j, rVar, rVar2)) {
            if (unsafe.getObject(sVar, j) != rVar) {
                return false;
            }
        }
        return true;
    }
}

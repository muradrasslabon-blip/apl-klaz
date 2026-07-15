package com.google.common.util.concurrent;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class n {
    public static /* synthetic */ boolean a(Unsafe unsafe, s sVar, long j, g gVar, g gVar2) {
        while (!unsafe.compareAndSwapObject(sVar, j, gVar, gVar2)) {
            if (unsafe.getObject(sVar, j) != gVar) {
                return false;
            }
        }
        return true;
    }
}

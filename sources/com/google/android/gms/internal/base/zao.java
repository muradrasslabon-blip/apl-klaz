package com.google.android.gms.internal.base;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public interface zao {
    ExecutorService zaa(int i, int i2);

    ExecutorService zab(int i, ThreadFactory threadFactory, int i2);

    ExecutorService zac(ThreadFactory threadFactory, int i);
}

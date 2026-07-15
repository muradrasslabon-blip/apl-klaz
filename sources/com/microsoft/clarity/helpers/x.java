package com.microsoft.clarity.helpers;

import java.io.PipedInputStream;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class x {
    public final com.microsoft.clarity.models.observers.b a;
    public final PipedInputStream b;
    public final androidx.compose.animation.e c;
    public final CountDownLatch d;

    public x(com.microsoft.clarity.models.observers.b bVar, PipedInputStream pipedInputStream, androidx.compose.animation.e eVar) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.a = bVar;
        this.b = pipedInputStream;
        this.c = eVar;
        this.d = countDownLatch;
    }
}

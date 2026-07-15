package io.reactivex.rxjava3.internal.functions;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements Callable, io.reactivex.rxjava3.functions.b {
    public final Object a;

    public a(Object obj) {
        this.a = obj;
    }

    @Override // io.reactivex.rxjava3.functions.b
    public final Object apply(Object obj) {
        return this.a;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.a;
    }
}

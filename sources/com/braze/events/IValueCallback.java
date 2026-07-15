package com.braze.events;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public interface IValueCallback<T> {
    void onSuccess(T t);

    default void onError() {
    }
}

package com.google.firebase.sessions.dagger.internal;

import com.braze.models.r;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements b {
    public Object a;

    public /* synthetic */ c(Object obj) {
        this.a = obj;
    }

    public static c a(Object obj) {
        if (obj != null) {
            return new c(obj);
        }
        r.c("instance cannot be null");
        return null;
    }

    @Override // javax.inject.a
    public Object get() {
        return this.a;
    }
}

package com.google.firebase.components;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public interface b {
    default Object a(Class cls) {
        return e(p.a(cls));
    }

    com.google.firebase.inject.b b(p pVar);

    default Set c(p pVar) {
        return (Set) d(pVar).get();
    }

    com.google.firebase.inject.b d(p pVar);

    default Object e(p pVar) {
        com.google.firebase.inject.b bVarB = b(pVar);
        if (bVarB == null) {
            return null;
        }
        return bVarB.get();
    }

    default com.google.firebase.inject.b f(Class cls) {
        return b(p.a(cls));
    }

    n h(p pVar);
}

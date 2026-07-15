package com.google.android.material.circularreveal;

import android.util.Property;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends Property {
    public static final c a = new c(e.class, "circularReveal");

    @Override // android.util.Property
    public final Object get(Object obj) {
        return ((f) obj).getRevealInfo();
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        ((f) obj).setRevealInfo((e) obj2);
    }
}

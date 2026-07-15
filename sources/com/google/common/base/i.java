package com.google.common.base;

import androidx.camera.camera2.pipe.g1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends h {
    public final Object a;

    public i(Object obj) {
        this.a = obj;
    }

    @Override // com.google.common.base.h
    public final Object a() {
        return this.a;
    }

    @Override // com.google.common.base.h
    public final boolean b() {
        return true;
    }

    @Override // com.google.common.base.h
    public final Object c(l lVar) {
        return this.a;
    }

    @Override // com.google.common.base.h
    public final Object d() {
        return this.a;
    }

    @Override // com.google.common.base.h
    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            return this.a.equals(((i) obj).a);
        }
        return false;
    }

    @Override // com.google.common.base.h
    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return g1.t(new StringBuilder("Optional.of("), this.a, ")");
    }
}

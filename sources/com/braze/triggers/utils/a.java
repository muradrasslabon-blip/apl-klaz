package com.braze.triggers.utils;

import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public final com.braze.triggers.enums.b a;
    public final String b;

    public a(com.braze.triggers.enums.b bVar, String str) {
        bVar.getClass();
        str.getClass();
        this.a = bVar;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && n.d(this.b, aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "RemotePath(pathType=" + this.a + ", remoteUrl=" + this.b + ")";
    }
}

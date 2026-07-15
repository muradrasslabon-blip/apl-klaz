package com.auth0.android.result;

import androidx.appcompat.app.s;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class MfaFactor {

    @com.google.gson.annotations.b("type")
    private final String type;

    public MfaFactor(String str) {
        str.getClass();
        this.type = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MfaFactor) && n.d(this.type, ((MfaFactor) obj).type);
    }

    public final int hashCode() {
        return this.type.hashCode();
    }

    public final String toString() {
        return s.s("MfaFactor(type=", this.type, ")");
    }
}

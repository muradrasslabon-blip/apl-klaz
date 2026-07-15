package com.google.gson;

import com.google.gson.internal.bind.b1;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class q {
    public final s b() {
        if (this instanceof s) {
            return (s) this;
        }
        com.google.firebase.datatransport.c.b(this, "Not a JSON Object: ");
        return null;
    }

    public String c() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public final String toString() {
        try {
            StringBuilder sb = new StringBuilder();
            com.google.gson.stream.c cVar = new com.google.gson.stream.c(new com.google.gson.internal.s(sb));
            cVar.F(y.LENIENT);
            b1.z.getClass();
            com.google.gson.internal.bind.g.f(cVar, this);
            return sb.toString();
        } catch (IOException e) {
            okhttp3.internal.f.f(e);
            return null;
        }
    }
}

package com.confiant.android.sdk;

import android.content.Context;
import java.io.IOException;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class t implements org.bouncycastle.crypto.b {
    public final String a;

    public t(Context context) {
        context.getClass();
        com.microsoft.clarity.models.h hVarC = com.microsoft.clarity.di.a.c(context);
        this.a = hVarC != null ? hVarC.l : null;
    }

    @Override // org.bouncycastle.crypto.b
    public String a() {
        return this.a;
    }

    public void b(StringBuilder sb, Iterator it) {
        try {
            if (it.hasNext()) {
                Object next = it.next();
                Objects.requireNonNull(next);
                sb.append(next instanceof CharSequence ? (CharSequence) next : next.toString());
                while (it.hasNext()) {
                    sb.append((CharSequence) this.a);
                    Object next2 = it.next();
                    Objects.requireNonNull(next2);
                    sb.append(next2 instanceof CharSequence ? (CharSequence) next2 : next2.toString());
                }
            }
        } catch (IOException e) {
            okhttp3.internal.f.f(e);
        }
    }

    public t(String str) {
        str.getClass();
        this.a = str;
    }
}

package org.bouncycastle.pqc.crypto.xmss;

import com.google.android.gms.common.api.Api;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements Serializable, Cloneable {
    public s a;
    public final int b;
    public int c;
    public int d;
    public boolean e = false;
    public boolean f = false;

    public c(int i) {
        this.b = i;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final c clone() {
        c cVar = new c(this.b);
        cVar.a = this.a;
        cVar.c = this.c;
        cVar.d = this.d;
        cVar.e = this.e;
        cVar.f = this.f;
        return cVar;
    }

    public final int b() {
        return (!this.e || this.f) ? Api.BaseClientBuilder.API_PRIORITY_OTHER : this.c;
    }
}

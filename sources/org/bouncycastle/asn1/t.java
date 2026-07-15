package org.bouncycastle.asn1;

import java.util.Enumeration;

/* JADX INFO: loaded from: classes5.dex */
public final class t implements Enumeration {
    public int a = 0;
    public final /* synthetic */ u b;

    public t(u uVar) {
        this.b = uVar;
    }

    @Override // java.util.Enumeration
    public final boolean hasMoreElements() {
        return this.a < this.b.a.length;
    }

    @Override // java.util.Enumeration
    public final Object nextElement() {
        int i = this.a;
        e[] eVarArr = this.b.a;
        if (i < eVarArr.length) {
            this.a = i + 1;
            return eVarArr[i];
        }
        retrofit2.q0.a();
        return null;
    }
}

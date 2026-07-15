package org.bouncycastle.pqc.crypto.snova;

import ebk.ui.msgbox.messages.entities.view.q;
import org.bouncycastle.util.d;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends q {
    public final byte[] b;
    public final a c;

    public b(a aVar, byte[] bArr) {
        super(true);
        this.b = d.b(bArr);
        this.c = aVar;
    }

    public final a a() {
        return this.c;
    }

    public final byte[] getEncoded() {
        return d.b(this.b);
    }
}

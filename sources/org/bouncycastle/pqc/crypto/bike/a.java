package org.bouncycastle.pqc.crypto.bike;

import ebk.ui.msgbox.messages.entities.view.q;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a extends q {
    public final Object b;

    public a(boolean z, org.bouncycastle.pqc.crypto.rainbow.c cVar) {
        super(z);
        this.b = cVar;
        cVar.getClass();
    }

    public org.bouncycastle.pqc.crypto.mayo.a a() {
        return (org.bouncycastle.pqc.crypto.mayo.a) this.b;
    }

    public org.bouncycastle.pqc.crypto.rainbow.c b() {
        return (org.bouncycastle.pqc.crypto.rainbow.c) this.b;
    }

    public a(org.bouncycastle.pqc.crypto.hqc.a aVar) {
        super(true);
        this.b = aVar;
    }

    public /* synthetic */ a(Object obj, boolean z) {
        super(z);
        this.b = obj;
    }
}

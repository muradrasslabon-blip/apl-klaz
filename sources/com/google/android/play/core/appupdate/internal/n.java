package com.google.android.play.core.appupdate.internal;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends l {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ n(Object obj, int i) {
        this.b = i;
        this.c = obj;
    }

    @Override // com.google.android.play.core.appupdate.internal.l
    public final void a() {
        switch (this.b) {
            case 0:
                synchronized (((q) this.c).f) {
                    try {
                        if (((q) this.c).k.get() > 0 && ((q) this.c).k.decrementAndGet() > 0) {
                            ((q) this.c).b.h("Leaving the connection open for other ongoing calls.", new Object[0]);
                            return;
                        }
                        q qVar = (q) this.c;
                        if (qVar.m != null) {
                            qVar.b.h("Unbind from service.", new Object[0]);
                            q qVar2 = (q) this.c;
                            qVar2.a.unbindService(qVar2.l);
                            q qVar3 = (q) this.c;
                            qVar3.g = false;
                            qVar3.m = null;
                            qVar3.l = null;
                        }
                        ((q) this.c).d();
                        return;
                    } finally {
                    }
                }
            default:
                q qVar4 = ((p) this.c).a;
                qVar4.b.h("unlinkToDeath", new Object[0]);
                qVar4.m.asBinder().unlinkToDeath(qVar4.j, 0);
                qVar4.m = null;
                qVar4.g = false;
                return;
        }
    }
}

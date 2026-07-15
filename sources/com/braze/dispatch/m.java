package com.braze.dispatch;

import com.braze.events.IEventSubscriber;
import com.braze.events.internal.c0;
import com.braze.events.internal.p;
import com.braze.events.internal.y;
import com.braze.managers.y0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements IEventSubscriber {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // com.braze.events.IEventSubscriber
    public final void trigger(Object obj) {
        int i = this.a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                h.a((h) obj2, (com.braze.events.internal.dispatchmanager.c) obj);
                break;
            case 1:
                com.braze.managers.n.a((com.braze.managers.n) obj2, (y) obj);
                break;
            case 2:
                y0.a((y0) obj2, (p) obj);
                break;
            default:
                com.braze.triggers.managers.f.a((com.braze.triggers.managers.f) obj2, (c0) obj);
                break;
        }
    }
}

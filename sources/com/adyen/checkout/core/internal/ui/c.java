package com.adyen.checkout.core.internal.ui;

import android.util.LruCache;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c extends LruCache {
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(int i, int i2) {
        super(i);
        this.a = i2;
    }

    @Override // android.util.LruCache
    public int sizeOf(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                b bVar = (b) obj2;
                ((String) obj).getClass();
                bVar.getClass();
                return bVar.b;
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}

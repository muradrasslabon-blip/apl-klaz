package com.adjust.sdk;

import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;

    public /* synthetic */ p(Object obj, boolean z, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = z;
        this.d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        Object obj = this.d;
        boolean z = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                ((ActivityHandler) obj2).lambda$setPushToken$33(z, (String) obj);
                break;
            case 1:
                ((ActivityHandler) obj2).lambda$setPushToken$32(z, (String) obj);
                break;
            default:
                com.google.firebase.messaging.q.a((Context) obj2, z, (TaskCompletionSource) obj);
                break;
        }
    }
}

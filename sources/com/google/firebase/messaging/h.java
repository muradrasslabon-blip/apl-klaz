package com.google.firebase.messaging;

import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.gson.JsonIOException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h implements SuccessContinuation, com.google.gson.internal.n {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;

    public /* synthetic */ h(String str, int i) {
        this.a = i;
        this.b = str;
    }

    @Override // com.google.gson.internal.n
    public Object c() {
        int i = this.a;
        String str = this.b;
        switch (i) {
            case 2:
                throw new JsonIOException(str);
            case 3:
                throw new JsonIOException(str);
            case 4:
                throw new JsonIOException(str);
            case 5:
                throw new JsonIOException(str);
            case 6:
                throw new JsonIOException(str);
            default:
                throw new JsonIOException(str);
        }
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        int i = this.a;
        String str = this.b;
        a0 a0Var = (a0) obj;
        switch (i) {
            case 0:
                return FirebaseMessaging.lambda$subscribeToTopic$10(str, a0Var);
            default:
                return FirebaseMessaging.lambda$unsubscribeFromTopic$11(str, a0Var);
        }
    }
}

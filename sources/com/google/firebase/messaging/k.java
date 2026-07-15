package com.google.firebase.messaging;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ FirebaseMessaging b;
    public final /* synthetic */ TaskCompletionSource c;

    public /* synthetic */ k(FirebaseMessaging firebaseMessaging, TaskCompletionSource taskCompletionSource, int i) {
        this.a = i;
        this.b = firebaseMessaging;
        this.c = taskCompletionSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        TaskCompletionSource taskCompletionSource = this.c;
        FirebaseMessaging firebaseMessaging = this.b;
        switch (i) {
            case 0:
                firebaseMessaging.lambda$getToken$7(taskCompletionSource);
                break;
            default:
                firebaseMessaging.lambda$deleteToken$9(taskCompletionSource);
                break;
        }
    }
}

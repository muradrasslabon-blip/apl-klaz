package com.google.firebase.installations;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements i {
    public final TaskCompletionSource a;

    public g(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override // com.google.firebase.installations.i
    public final boolean a(com.google.firebase.installations.local.b bVar) {
        com.google.firebase.installations.local.d dVar = bVar.b;
        if (dVar != com.google.firebase.installations.local.d.UNREGISTERED && dVar != com.google.firebase.installations.local.d.REGISTERED && dVar != com.google.firebase.installations.local.d.REGISTER_ERROR) {
            return false;
        }
        this.a.trySetResult(bVar.a);
        return true;
    }

    @Override // com.google.firebase.installations.i
    public final boolean b(Exception exc) {
        return false;
    }
}

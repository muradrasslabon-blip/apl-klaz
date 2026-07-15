package com.google.firebase.components;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class n implements com.google.firebase.inject.b {
    public static final com.google.android.material.drawable.a c = new com.google.android.material.drawable.a(15);
    public static final e d = new e(1);
    public com.google.firebase.inject.a a;
    public volatile com.google.firebase.inject.b b;

    public n(com.google.android.material.drawable.a aVar, com.google.firebase.inject.b bVar) {
        this.a = aVar;
        this.b = bVar;
    }

    public final void a(com.google.firebase.inject.a aVar) {
        com.google.firebase.inject.b bVar;
        com.google.firebase.inject.b bVar2;
        com.google.firebase.inject.b bVar3 = this.b;
        e eVar = d;
        if (bVar3 != eVar) {
            aVar.c(bVar3);
            return;
        }
        synchronized (this) {
            bVar = this.b;
            if (bVar != eVar) {
                bVar2 = bVar;
            } else {
                this.a = new androidx.camera.camera2.interop.e(17, this.a, aVar);
                bVar2 = null;
            }
        }
        if (bVar2 != null) {
            aVar.c(bVar);
        }
    }

    @Override // com.google.firebase.inject.b
    public final Object get() {
        return this.b.get();
    }
}

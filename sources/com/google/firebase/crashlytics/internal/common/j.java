package com.google.firebase.crashlytics.internal.common;

import androidx.camera.camera2.pipe.compat.e4;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j {
    public final e4 a;
    public final i b;

    public j(e4 e4Var, com.google.firebase.crashlytics.internal.persistence.c cVar) {
        this.a = e4Var;
        this.b = new i(cVar);
    }

    public final void a(String str) {
        i iVar = this.b;
        synchronized (iVar) {
            if (!Objects.equals(iVar.b, str)) {
                i.a(iVar.a, str, iVar.c);
                iVar.b = str;
            }
        }
    }
}

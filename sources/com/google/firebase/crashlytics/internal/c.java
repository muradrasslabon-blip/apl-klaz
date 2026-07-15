package com.google.firebase.crashlytics.internal;

import android.util.Log;
import androidx.appcompat.widget.u3;
import androidx.compose.foundation.gestures.z1;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.firebase.components.f;
import com.google.firebase.crashlytics.internal.metadata.n;
import java.util.ArrayList;
import java.util.HashSet;
import kotlin.collections.x;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public final u3 a;

    public c(u3 u3Var) {
        this.a = u3Var;
    }

    public final void a(com.google.firebase.remoteconfig.interop.rollouts.d dVar) {
        u3 u3Var = this.a;
        HashSet<com.google.firebase.remoteconfig.interop.rollouts.e> hashSet = dVar.a;
        ArrayList arrayList = new ArrayList(x.o(hashSet, 10));
        for (com.google.firebase.remoteconfig.interop.rollouts.e eVar : hashSet) {
            String str = ((com.google.firebase.remoteconfig.interop.rollouts.c) eVar).b;
            com.google.firebase.remoteconfig.interop.rollouts.c cVar = (com.google.firebase.remoteconfig.interop.rollouts.c) eVar;
            String str2 = cVar.d;
            String strSubstring = cVar.e;
            String str3 = cVar.c;
            long j = cVar.f;
            org.bouncycastle.jcajce.util.a aVar = n.a;
            if (strSubstring.length() > 256) {
                strSubstring = strSubstring.substring(0, UserVerificationMethods.USER_VERIFY_HANDPRINT);
            }
            arrayList.add(new com.google.firebase.crashlytics.internal.metadata.b(str, str2, strSubstring, str3, j));
        }
        synchronized (((z1) u3Var.f)) {
            try {
                if (((z1) u3Var.f).b(arrayList)) {
                    ((com.google.firebase.crashlytics.internal.concurrency.d) u3Var.b).b.b(new f(7, u3Var, ((z1) u3Var.f).a()));
                }
            } finally {
            }
        }
        Log.isLoggable("FirebaseCrashlytics", 3);
    }
}

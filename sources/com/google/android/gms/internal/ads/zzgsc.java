package com.google.android.gms.internal.ads;

import io.ktor.http.e0;
import kotlin.c0;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.b0;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.i0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzgsc {
    public static final i0 zza(a0 a0Var, zzgrz zzgrzVar, Function2 function2) {
        a0Var.getClass();
        zzgrzVar.getClass();
        function2.getClass();
        return b0.f(a0Var, null, d0.UNDISPATCHED, new zzgsb(zzgrzVar, function2, null), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object zzd(kotlinx.coroutines.sync.a aVar, Continuation continuation) {
        Object objA = aVar.a(continuation);
        return objA == kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED ? objA : c0.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object zze(kotlinx.coroutines.sync.a aVar, Continuation continuation) {
        Object objJ = e0.j(zzgsa.zza, aVar, continuation);
        kotlin.coroutines.intrinsics.a aVar2 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED;
        if (objJ != aVar2) {
            e0.f(continuation).resumeWith(c0.a);
        }
        continuation.getClass();
        return aVar2;
    }
}

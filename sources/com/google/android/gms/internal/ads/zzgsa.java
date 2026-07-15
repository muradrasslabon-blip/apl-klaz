package com.google.android.gms.internal.ads;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class zzgsa extends k implements Function2 {
    public static final zzgsa zza = new zzgsa();

    public zzgsa() {
        super(2, zzgsc.class, "lockWithoutOwner", "lockWithoutOwner(Lkotlinx/coroutines/sync/Mutex;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return zzgsc.zzd((kotlinx.coroutines.sync.a) obj, (Continuation) obj2);
    }
}

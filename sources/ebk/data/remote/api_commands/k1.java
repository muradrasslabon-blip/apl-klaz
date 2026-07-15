package ebk.data.remote.api_commands;

import com.behaviosec.android.BuildConfig;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public interface k1 {
    @retrofit2.http.f("api/users/{userId}/pro/edit-showcased-ads")
    Object a(@retrofit2.http.s("userId") long j, Continuation<? super ebk.data.entities.models.showcase.i> continuation);

    @retrofit2.http.p("api/users/{userId}/pro/edit-showcased-ads")
    Object b(@retrofit2.http.s("userId") long j, @retrofit2.http.a ebk.data.entities.models.showcase.f fVar, Continuation<? super ebk.data.entities.models.showcase.i> continuation);

    @retrofit2.http.h(hasBody = BuildConfig.BUILT_AS_MODULE, method = "DELETE", path = "api/users/{userId}/pro/edit-showcased-ads/{ad-id}")
    Object c(@retrofit2.http.s("userId") long j, @retrofit2.http.s("ad-id") String str, @retrofit2.http.a ebk.data.entities.models.showcase.f fVar, Continuation<? super kotlin.c0> continuation);

    @retrofit2.http.o("api/users/{userId}/pro/edit-showcased-ads")
    Object d(@retrofit2.http.s("userId") long j, @retrofit2.http.a ebk.data.entities.models.showcase.f fVar, Continuation<? super kotlin.c0> continuation);
}

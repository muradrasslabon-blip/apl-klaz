package ebk.data.remote.api_commands;

import ebk.data.remote.converter.UnwrapResponseParser;
import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public interface t1 {
    @retrofit2.http.p("api/users/{userId}/following/{userIdToFollow}")
    @UnwrapResponseParser(path = "following")
    Object a(@retrofit2.http.s("userId") String str, @retrofit2.http.s("userIdToFollow") String str2, Continuation<? super List<ebk.data.entities.models.g1>> continuation);

    @UnwrapResponseParser(path = "following")
    @retrofit2.http.f("api/users/{userId}/following")
    Object b(@retrofit2.http.s("userId") String str, Continuation<? super List<ebk.data.entities.models.g1>> continuation);

    @UnwrapResponseParser(path = "following")
    @retrofit2.http.b("api/users/{userId}/following/{userIdToUnfollow}")
    Object c(@retrofit2.http.s("userId") String str, @retrofit2.http.s("userIdToUnfollow") String str2, Continuation<? super List<ebk.data.entities.models.g1>> continuation);

    @retrofit2.http.o("api/users/{userId}/watchlist.json?_in=id")
    @retrofit2.http.e
    Object d(@retrofit2.http.s("userId") String str, @retrofit2.http.c("ids") String str2, Continuation<? super kotlin.c0> continuation);

    @retrofit2.http.p("api/users/{userId}/followingBranding/{storeId}")
    @UnwrapResponseParser(path = "following")
    Object e(@retrofit2.http.s("userId") String str, @retrofit2.http.s("storeId") String str2, Continuation<? super List<ebk.data.entities.models.g1>> continuation);

    @retrofit2.http.b("api/users/{userId}/watchlist.json?_in=id")
    Object f(@retrofit2.http.s("userId") String str, @retrofit2.http.t("ids") String str2, Continuation<? super kotlin.c0> continuation);

    @UnwrapResponseParser(path = "following")
    @retrofit2.http.b("api/users/{userId}/followingBranding/{storeId}")
    Object g(@retrofit2.http.s("userId") String str, @retrofit2.http.s("storeId") String str2, Continuation<? super List<ebk.data.entities.models.g1>> continuation);

    @retrofit2.http.p("api/users/{userId}/following/{userIdToVisit}/visit")
    Object h(@retrofit2.http.s("userId") String str, @retrofit2.http.s("userIdToVisit") String str2, Continuation<? super kotlin.c0> continuation);
}

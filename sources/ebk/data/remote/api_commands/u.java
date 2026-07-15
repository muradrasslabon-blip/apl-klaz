package ebk.data.remote.api_commands;

import ebk.data.remote.converter.UnwrapResponseParser;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public interface u {
    @retrofit2.http.p("follower-network-backend/api/v1/user/follows/{userId}/add/{userIdToFollow}")
    @UnwrapResponseParser(path = "follows")
    Object a(@retrofit2.http.s("userId") String str, @retrofit2.http.s("userIdToFollow") String str2, Continuation<? super ebk.data.entities.models.q1> continuation);

    @retrofit2.http.f("follower-network-backend/api/v1/user/following/{userId}")
    Object b(@retrofit2.http.s("userId") String str, Continuation<? super ebk.data.entities.models.q1> continuation);

    @UnwrapResponseParser(path = "follows")
    @retrofit2.http.b("follower-network-backend/api/v1/user/follows/{userId}/delete/{userIdToUnfollow}")
    Object c(@retrofit2.http.s("userId") String str, @retrofit2.http.s("userIdToUnfollow") String str2, Continuation<? super Boolean> continuation);

    @UnwrapResponseParser(path = "follows")
    @retrofit2.http.f("follower-network-backend/api/v1/user/follows/{userId}/total")
    Object d(@retrofit2.http.s("userId") String str, Continuation<? super ebk.data.entities.models.t1> continuation);

    @UnwrapResponseParser(path = "follows")
    @retrofit2.http.b("follower-network-backend/api/v1/user/following/{userId}/delete/{followerId}")
    boolean e(@retrofit2.http.s("userId") String str, @retrofit2.http.s("followerId") String str2);

    @UnwrapResponseParser(path = "following")
    @retrofit2.http.f("follower-network-backend/api/v1/user/following/{userId}/total")
    Object f(@retrofit2.http.s("userId") String str, Continuation<? super ebk.data.entities.models.j1> continuation);

    @UnwrapResponseParser(path = "follows")
    @retrofit2.http.f("follower-network-backend/api/v1/user/follows/{userId}")
    Object g(@retrofit2.http.s("userId") String str, Continuation<? super ebk.data.entities.models.q1> continuation);
}

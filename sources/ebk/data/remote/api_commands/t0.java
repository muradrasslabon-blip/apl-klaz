package ebk.data.remote.api_commands;

import java.util.List;
import java.util.Set;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public interface t0 {
    @retrofit2.http.b("/knocker-public-api-gateway/notifications/users/{userId}/inapp/{notificationId}")
    Object a(@retrofit2.http.s("userId") String str, @retrofit2.http.s("notificationId") String str2, Continuation<? super kotlin.c0> continuation);

    @retrofit2.http.p("/knocker-public-api-gateway/notifications/users/{userId}/inapp/{notificationId}")
    Object b(@retrofit2.http.s("userId") String str, @retrofit2.http.s("notificationId") String str2, Continuation<? super kotlin.c0> continuation);

    @retrofit2.http.f("/knocker-public-api-gateway/notifications/users/{userId}/inapp")
    Object c(@retrofit2.http.s("userId") String str, Continuation<? super List<ebk.data.entities.models.notification_center.c>> continuation);

    @retrofit2.http.o("/knocker-public-api-gateway/notifications/users/{userId}/inapp/bulk-delete")
    Object d(@retrofit2.http.s("userId") String str, @retrofit2.http.a Set<String> set, Continuation<? super kotlin.c0> continuation);

    @retrofit2.http.b("/knocker-public-api-gateway/notifications/users/{userId}/inapp/count")
    Object e(@retrofit2.http.s("userId") String str, Continuation<? super kotlin.c0> continuation);

    @retrofit2.http.p("/knocker-public-api-gateway/notifications/users/{userId}/inapp/bulk-mark-as-read")
    Object f(@retrofit2.http.s("userId") String str, @retrofit2.http.a Set<String> set, Continuation<? super kotlin.c0> continuation);

    @retrofit2.http.f("/knocker-public-api-gateway/notifications/users/{userId}/inapp/count")
    Object g(@retrofit2.http.s("userId") String str, Continuation<? super ebk.data.entities.models.notification_center.f0> continuation);
}

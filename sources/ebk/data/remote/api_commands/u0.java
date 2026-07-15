package ebk.data.remote.api_commands;

import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public interface u0 {
    @retrofit2.http.l
    @retrofit2.http.o
    Object a(@retrofit2.http.y String str, @retrofit2.http.i("x-opp-files-token") String str2, @retrofit2.http.q List<okhttp3.x> list, Continuation<? super kotlin.c0> continuation);
}

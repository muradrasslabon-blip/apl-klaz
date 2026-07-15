package io.ktor.util;

import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.e0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public interface n {
    static {
        int i = m.a;
    }

    Set a();

    boolean b();

    List e(String str);

    default void f(Function2 function2) {
        for (Map.Entry entry : a()) {
            function2.invoke((String) entry.getKey(), (List) entry.getValue());
        }
    }

    default String g(String str) {
        List listE = e(str);
        if (listE != null) {
            return (String) e0.M(listE);
        }
        return null;
    }

    default boolean h() {
        return e("Content-Encoding") != null;
    }

    boolean isEmpty();

    Set names();
}

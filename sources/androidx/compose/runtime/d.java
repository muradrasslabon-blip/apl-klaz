package androidx.compose.runtime;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public interface d {
    void d(int i, int i2, int i3);

    void e(int i, int i2);

    default void g(Object obj, Function2 function2) {
        function2.invoke(j(), obj);
    }

    void h(int i, Object obj);

    Object j();

    void n(int i, Object obj);

    void o(Object obj);

    default void p() {
        Object objJ = j();
        j jVar = objJ instanceof j ? (j) objJ : null;
        if (jVar != null) {
            jVar.e();
        }
    }

    void w();

    default void i() {
    }
}

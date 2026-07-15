package androidx.camera.core.impl;

import android.graphics.Rect;
import android.util.Range;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public interface g0 extends androidx.camera.core.p {
    void B(Executor executor, androidx.camera.view.g gVar);

    boolean C();

    v2 E();

    d1 R();

    List T();

    Set W();

    boolean Z();

    Set a();

    boolean e();

    String f();

    Rect g();

    Object i();

    b2 j();

    List k(int i);

    Set l();

    void n(p pVar);

    boolean q();

    default void t(com.google.firebase.messaging.t tVar) {
        tVar.getClass();
        androidx.work.impl.v.a = tVar;
    }

    List z(Range range);

    default g0 u() {
        return this;
    }
}

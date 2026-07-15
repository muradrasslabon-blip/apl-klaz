package kotlin.random;

import androidx.camera.core.impl.utils.f;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends a {
    public final f c = new f(9);

    @Override // kotlin.random.a
    public final Random h() {
        Object obj = this.c.get();
        obj.getClass();
        return (Random) obj;
    }
}

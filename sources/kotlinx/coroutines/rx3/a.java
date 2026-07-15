package kotlinx.coroutines.rx3;

import androidx.compose.foundation.lazy.d0;
import ebk.ui.watchlist.compose.f;
import io.reactivex.rxjava3.core.l;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.p;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements l, org.slf4j.spi.a {
    public final Object a;

    public a(int i) {
        switch (i) {
            case 2:
                new ThreadLocal();
                this.a = new org.slf4j.helpers.a();
                break;
            default:
                this.a = new LinkedHashSet();
                break;
        }
    }

    @Override // org.slf4j.spi.a
    public Map a() {
        Map map = (Map) ((org.slf4j.helpers.a) this.a).get();
        if (map != null) {
            return new HashMap(map);
        }
        return null;
    }

    public ebk.ui.home.gallery.domain.b b() {
        return new ebk.ui.home.gallery.domain.b(((d0) this.a).j());
    }

    @Override // io.reactivex.rxjava3.core.l
    public void c(io.reactivex.rxjava3.disposables.b bVar) {
        ((kotlinx.coroutines.l) this.a).w(new f(bVar, 21));
    }

    @Override // org.slf4j.spi.a
    public void clear() {
        org.slf4j.helpers.a aVar = (org.slf4j.helpers.a) this.a;
        Map map = (Map) aVar.get();
        if (map != null) {
            map.clear();
            aVar.remove();
        }
    }

    @Override // org.slf4j.spi.a
    public void d(Map map) {
        ((org.slf4j.helpers.a) this.a).set(map != null ? new HashMap(map) : null);
    }

    @Override // io.reactivex.rxjava3.core.l
    public void onError(Throwable th) {
        ((kotlinx.coroutines.l) this.a).resumeWith(p.e(th));
    }

    @Override // io.reactivex.rxjava3.core.l
    public void onSuccess(Object obj) {
        ((kotlinx.coroutines.l) this.a).resumeWith(obj);
    }

    public /* synthetic */ a(Object obj) {
        this.a = obj;
    }
}

package ebk.util.delegates;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c<T> implements Comparable<c<T>> {
    private final Type a;

    public c() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        genericSuperclass.getClass();
        Type type = ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0];
        type.getClass();
        this.a = type;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(c<T> cVar) {
        cVar.getClass();
        return 0;
    }

    public final Type b() {
        return this.a;
    }
}

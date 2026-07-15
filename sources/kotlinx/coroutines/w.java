package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class w extends kotlin.coroutines.a implements kotlin.coroutines.d {
    public static final v a = new v(kotlin.coroutines.c.a, new kotlin.time.j(4));

    public w() {
        super(kotlin.coroutines.c.a);
    }

    public abstract void S(kotlin.coroutines.f fVar, Runnable runnable);

    public void U(kotlin.coroutines.f fVar, Runnable runnable) {
        kotlinx.coroutines.internal.b.k(this, fVar, runnable);
    }

    public boolean X(kotlin.coroutines.f fVar) {
        return !(this instanceof l2);
    }

    public w Y(int i) {
        kotlinx.coroutines.internal.b.c(i);
        return new kotlinx.coroutines.internal.f(this, i);
    }

    @Override // kotlin.coroutines.a, kotlin.coroutines.f
    public final kotlin.coroutines.d get(kotlin.coroutines.e eVar) {
        kotlin.coroutines.d dVar;
        eVar.getClass();
        if (eVar instanceof v) {
            v vVar = (v) eVar;
            kotlin.coroutines.e key = getKey();
            key.getClass();
            if ((key == vVar || vVar.b == key) && (dVar = (kotlin.coroutines.d) vVar.a.invoke(this)) != null) {
                return dVar;
            }
        } else if (kotlin.coroutines.c.a == eVar) {
            return this;
        }
        return null;
    }

    @Override // kotlin.coroutines.a, kotlin.coroutines.f
    public final kotlin.coroutines.f minusKey(kotlin.coroutines.e eVar) {
        eVar.getClass();
        if (eVar instanceof v) {
            v vVar = (v) eVar;
            kotlin.coroutines.e key = getKey();
            key.getClass();
            if ((key != vVar && vVar.b != key) || ((kotlin.coroutines.d) vVar.a.invoke(this)) == null) {
                return this;
            }
        } else if (kotlin.coroutines.c.a != eVar) {
            return this;
        }
        return kotlin.coroutines.g.a;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + f0.d(this);
    }
}

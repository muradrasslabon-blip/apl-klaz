package kotlinx.collections.immutable.implementations.immutableMap;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements Function2 {
    public static final b b = new b(0);
    public static final b c = new b(1);
    public static final b d = new b(2);
    public static final b e = new b(3);
    public static final b f = new b(4);
    public static final b g = new b(5);
    public static final b h = new b(6);
    public static final b i = new b(7);
    public final /* synthetic */ int a;

    public /* synthetic */ b(int i2) {
        this.a = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                kotlinx.collections.immutable.implementations.persistentOrderedMap.a aVar = (kotlinx.collections.immutable.implementations.persistentOrderedMap.a) obj2;
                aVar.getClass();
                return Boolean.valueOf(n.d(obj, aVar.a));
            case 1:
                kotlinx.collections.immutable.implementations.persistentOrderedMap.a aVar2 = (kotlinx.collections.immutable.implementations.persistentOrderedMap.a) obj2;
                aVar2.getClass();
                return Boolean.valueOf(n.d(obj, aVar2.a));
            case 2:
                return Boolean.valueOf(n.d(obj, obj2));
            case 3:
                return Boolean.valueOf(n.d(obj, obj2));
            case 4:
                return Boolean.valueOf(n.d(obj, obj2));
            case 5:
                return Boolean.valueOf(n.d(obj, obj2));
            case 6:
                kotlinx.collections.immutable.implementations.persistentOrderedMap.a aVar3 = (kotlinx.collections.immutable.implementations.persistentOrderedMap.a) obj2;
                aVar3.getClass();
                return Boolean.valueOf(n.d(obj, aVar3.a));
            default:
                kotlinx.collections.immutable.implementations.persistentOrderedMap.a aVar4 = (kotlinx.collections.immutable.implementations.persistentOrderedMap.a) obj2;
                aVar4.getClass();
                return Boolean.valueOf(n.d(obj, aVar4.a));
        }
    }
}

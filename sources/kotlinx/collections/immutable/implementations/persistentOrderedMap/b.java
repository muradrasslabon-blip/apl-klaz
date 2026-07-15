package kotlinx.collections.immutable.implementations.persistentOrderedMap;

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
                a aVar = (a) obj;
                a aVar2 = (a) obj2;
                aVar.getClass();
                aVar2.getClass();
                return Boolean.valueOf(n.d(aVar.a, aVar2.a));
            case 1:
                a aVar3 = (a) obj;
                a aVar4 = (a) obj2;
                aVar3.getClass();
                aVar4.getClass();
                return Boolean.valueOf(n.d(aVar3.a, aVar4.a));
            case 2:
                a aVar5 = (a) obj;
                aVar5.getClass();
                return Boolean.valueOf(n.d(aVar5.a, obj2));
            case 3:
                a aVar6 = (a) obj;
                aVar6.getClass();
                return Boolean.valueOf(n.d(aVar6.a, obj2));
            case 4:
                a aVar7 = (a) obj;
                a aVar8 = (a) obj2;
                aVar7.getClass();
                aVar8.getClass();
                return Boolean.valueOf(n.d(aVar7.a, aVar8.a));
            case 5:
                a aVar9 = (a) obj;
                a aVar10 = (a) obj2;
                aVar9.getClass();
                aVar10.getClass();
                return Boolean.valueOf(n.d(aVar9.a, aVar10.a));
            case 6:
                a aVar11 = (a) obj;
                aVar11.getClass();
                return Boolean.valueOf(n.d(aVar11.a, obj2));
            default:
                a aVar12 = (a) obj;
                aVar12.getClass();
                return Boolean.valueOf(n.d(aVar12.a, obj2));
        }
    }
}

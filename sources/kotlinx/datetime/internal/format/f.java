package kotlinx.datetime.internal.format;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.e0;
import kotlin.collections.x;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class f implements j {
    public final List a;

    public f(List list) {
        list.getClass();
        this.a = list;
    }

    @Override // kotlinx.datetime.internal.format.j
    public kotlinx.datetime.internal.format.formatter.c a() {
        List list = this.a;
        ArrayList arrayList = new ArrayList(x.o(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((n) it.next()).a());
        }
        return arrayList.size() == 1 ? (kotlinx.datetime.internal.format.formatter.c) e0.i0(arrayList) : new kotlinx.datetime.internal.format.formatter.a();
    }

    @Override // kotlinx.datetime.internal.format.j
    public kotlinx.datetime.internal.format.parser.o b() {
        List list = this.a;
        ArrayList arrayList = new ArrayList(x.o(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((n) it.next()).b());
        }
        return io.ktor.serialization.f.b(arrayList);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return kotlin.jvm.internal.n.d(this.a, ((f) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return androidx.appcompat.app.s.v(new StringBuilder("ConcatenatedFormatStructure("), e0.S(this.a, ", ", null, null, null, 62), ')');
    }
}

package kotlinx.datetime.internal.format;

import androidx.camera.camera2.adapter.b0;
import com.braze.l1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class r implements kotlinx.datetime.internal.format.parser.a {
    public final kotlin.jvm.internal.s a;
    public final String b;

    public r(kotlin.jvm.internal.s sVar, String str) {
        sVar.getClass();
        str.getClass();
        this.a = sVar;
        this.b = str;
    }

    public final Object a(Object obj) {
        Object obj2 = this.a.get(obj);
        if (obj2 != null) {
            return obj2;
        }
        l1.a(b0.d(this.b, " is not set", new StringBuilder("Field ")));
        return null;
    }

    @Override // kotlinx.datetime.internal.format.parser.a
    public final Object b(Object obj, Object obj2) {
        kotlin.jvm.internal.s sVar = this.a;
        Object obj3 = sVar.get(obj);
        if (obj3 == null) {
            sVar.j(obj, obj2);
            return null;
        }
        if (obj3.equals(obj2)) {
            return null;
        }
        return obj3;
    }
}

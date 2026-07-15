package kotlinx.datetime.serializers;

import j$.time.format.DateTimeFormatter;
import kotlin.r;
import kotlinx.datetime.format.l1;
import kotlinx.datetime.format.n1;
import kotlinx.datetime.u;
import kotlinx.datetime.v;
import kotlinx.datetime.x;
import kotlinx.serialization.internal.f1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i implements kotlinx.serialization.b {
    public static final i a = new i();
    public static final f1 b = io.ktor.utils.io.core.b.a("kotlinx.datetime.UtcOffset");

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        u uVar = v.Companion;
        String strW = cVar.w();
        r rVar = n1.a;
        l1 l1Var = (l1) rVar.getValue();
        uVar.getClass();
        strW.getClass();
        l1Var.getClass();
        if (l1Var == ((l1) rVar.getValue())) {
            DateTimeFormatter dateTimeFormatter = (DateTimeFormatter) x.a.getValue();
            dateTimeFormatter.getClass();
            return x.a(strW, dateTimeFormatter);
        }
        if (l1Var == ((l1) n1.b.getValue())) {
            DateTimeFormatter dateTimeFormatter2 = (DateTimeFormatter) x.b.getValue();
            dateTimeFormatter2.getClass();
            return x.a(strW, dateTimeFormatter2);
        }
        if (l1Var != ((l1) n1.c.getValue())) {
            return (v) l1Var.c(strW);
        }
        DateTimeFormatter dateTimeFormatter3 = (DateTimeFormatter) x.c.getValue();
        dateTimeFormatter3.getClass();
        return x.a(strW, dateTimeFormatter3);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        v vVar = (v) obj;
        vVar.getClass();
        dVar.F(vVar.toString());
    }
}

package kotlinx.datetime.serializers;

import j$.time.LocalTime;
import j$.time.format.DateTimeParseException;
import kotlinx.datetime.DateTimeFormatException;
import kotlinx.datetime.format.m0;
import kotlinx.datetime.format.n0;
import kotlinx.datetime.r;
import kotlinx.datetime.s;
import kotlinx.serialization.internal.f1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f implements kotlinx.serialization.b {
    public static final f a = new f();
    public static final f1 b = io.ktor.utils.io.core.b.a("kotlinx.datetime.LocalTime");

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        r rVar = s.Companion;
        String strW = cVar.w();
        kotlin.r rVar2 = n0.a;
        m0 m0Var = (m0) rVar2.getValue();
        rVar.getClass();
        strW.getClass();
        m0Var.getClass();
        if (m0Var != ((m0) rVar2.getValue())) {
            return (s) m0Var.c(strW);
        }
        try {
            return new s(LocalTime.parse(strW));
        } catch (DateTimeParseException e) {
            throw new DateTimeFormatException(e);
        }
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        s sVar = (s) obj;
        sVar.getClass();
        dVar.F(sVar.toString());
    }
}

package j$.time.temporal;

import j$.time.format.a0;
import j$.time.format.b0;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes2.dex */
public interface TemporalField {
    default TemporalAccessor E(Map map, a0 a0Var, b0 b0Var) {
        return null;
    }

    long L(TemporalAccessor temporalAccessor);

    Temporal R(Temporal temporal, long j);

    boolean isDateBased();

    boolean q(TemporalAccessor temporalAccessor);

    r range();

    r y(TemporalAccessor temporalAccessor);
}

package j$.time.temporal;

import j$.time.DateTimeException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes2.dex */
public interface TemporalAccessor {
    default Object d(TemporalQuery temporalQuery) {
        if (temporalQuery == o.a || temporalQuery == o.b || temporalQuery == o.c) {
            return null;
        }
        return temporalQuery.queryFrom(this);
    }

    default int g(TemporalField temporalField) {
        r rVarK = k(temporalField);
        if (!rVarK.d()) {
            throw new q("Invalid field " + temporalField + " for get() method, use getLong() instead");
        }
        long j = j(temporalField);
        if (rVarK.e(j)) {
            return (int) j;
        }
        throw new DateTimeException("Invalid value for " + temporalField + " (valid values " + rVarK + "): " + j);
    }

    boolean h(TemporalField temporalField);

    long j(TemporalField temporalField);

    default r k(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            Objects.requireNonNull(temporalField, "field");
            return temporalField.y(this);
        }
        if (h(temporalField)) {
            return ((ChronoField) temporalField).b;
        }
        throw new q(j$.time.b.a("Unsupported field: ", temporalField));
    }
}

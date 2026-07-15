package j$.time.temporal;

import j$.time.Duration;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes2.dex */
public enum h implements p {
    WEEK_BASED_YEARS("WeekBasedYears"),
    QUARTER_YEARS("QuarterYears");

    public final String a;

    static {
        Duration.y(31556952L, 0);
        Duration.y(7889238L, 0);
    }

    h(String str) {
        this.a = str;
    }

    @Override // j$.time.temporal.p
    public final long q(Temporal temporal, Temporal temporal2) {
        if (temporal.getClass() != temporal2.getClass()) {
            return temporal.l(temporal2, this);
        }
        int i = b.a[ordinal()];
        if (i == 1) {
            g gVar = i.c;
            return Math.subtractExact(temporal2.j(gVar), temporal.j(gVar));
        }
        if (i == 2) {
            return temporal.l(temporal2, a.MONTHS) / 3;
        }
        throw new IllegalStateException("Unreachable");
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.a;
    }

    @Override // j$.time.temporal.p
    public final Temporal y(Temporal temporal, long j) {
        int i = b.a[ordinal()];
        if (i == 1) {
            return temporal.a(Math.addExact(temporal.g(r4), j), i.c);
        }
        if (i == 2) {
            return temporal.b(j / 4, a.YEARS).b((j % 4) * 3, a.MONTHS);
        }
        throw new IllegalStateException("Unreachable");
    }
}

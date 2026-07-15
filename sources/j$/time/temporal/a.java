package j$.time.temporal;

import j$.time.Duration;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes2.dex */
public enum a implements p {
    NANOS("Nanos"),
    MICROS("Micros"),
    MILLIS("Millis"),
    SECONDS("Seconds"),
    MINUTES("Minutes"),
    HOURS("Hours"),
    HALF_DAYS("HalfDays"),
    DAYS("Days"),
    WEEKS("Weeks"),
    MONTHS("Months"),
    YEARS("Years"),
    DECADES("Decades"),
    CENTURIES("Centuries"),
    MILLENNIA("Millennia"),
    ERAS("Eras"),
    FOREVER("Forever");

    public final String a;

    static {
        Duration.E(1L);
        Duration.E(1000L);
        Duration.E(1000000L);
        Duration.y(1L, 0);
        Duration.y(60L, 0);
        Duration.y(3600L, 0);
        Duration.y(43200L, 0);
        Duration.y(86400L, 0);
        Duration.y(604800L, 0);
        Duration.y(2629746L, 0);
        Duration.y(31556952L, 0);
        Duration.y(315569520L, 0);
        Duration.y(3155695200L, 0);
        Duration.y(31556952000L, 0);
        Duration.y(31556952000000000L, 0);
        Duration.y(Math.addExact(Long.MAX_VALUE, Math.floorDiv(999999999L, 1000000000L)), (int) Math.floorMod(999999999L, 1000000000L));
    }

    a(String str) {
        this.a = str;
    }

    @Override // j$.time.temporal.p
    public final long q(Temporal temporal, Temporal temporal2) {
        return temporal.l(temporal2, this);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.a;
    }

    @Override // j$.time.temporal.p
    public final Temporal y(Temporal temporal, long j) {
        return temporal.b(j, this);
    }
}

package j$.time.temporal;

import j$.time.DayOfWeek;
import j$.time.LocalDate;
import j$.time.chrono.Chronology;
import j$.time.format.a0;
import j$.time.format.b0;
import java.util.Map;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g implements TemporalField {
    public static final g DAY_OF_QUARTER;
    public static final g QUARTER_OF_YEAR;
    public static final g WEEK_BASED_YEAR;
    public static final g WEEK_OF_WEEK_BASED_YEAR;
    public static final int[] a;
    public static final /* synthetic */ g[] b;

    static {
        g gVar = new g() { // from class: j$.time.temporal.c
            @Override // j$.time.temporal.TemporalField
            public final TemporalAccessor E(Map map, a0 a0Var, b0 b0Var) {
                LocalDate localDateOf;
                long jSubtractExact;
                ChronoField chronoField = ChronoField.YEAR;
                Long l = (Long) map.get(chronoField);
                TemporalField temporalField = g.QUARTER_OF_YEAR;
                Long l2 = (Long) map.get(temporalField);
                if (l != null && l2 != null) {
                    int iA = chronoField.b.a(l.longValue(), chronoField);
                    long jLongValue = ((Long) map.get(g.DAY_OF_QUARTER)).longValue();
                    g gVar2 = i.a;
                    if (Chronology.p(a0Var).equals(j$.time.chrono.p.d)) {
                        if (b0Var == b0.LENIENT) {
                            localDateOf = LocalDate.of(iA, 1, 1).plusMonths(Math.multiplyExact(Math.subtractExact(l2.longValue(), 1L), 3L));
                            jSubtractExact = Math.subtractExact(jLongValue, 1L);
                        } else {
                            localDateOf = LocalDate.of(iA, ((temporalField.range().a(l2.longValue(), temporalField) - 1) * 3) + 1, 1);
                            if (jLongValue < 1 || jLongValue > 90) {
                                if (b0Var == b0.STRICT) {
                                    y(localDateOf).b(jLongValue, this);
                                } else {
                                    range().b(jLongValue, this);
                                }
                            }
                            jSubtractExact = jLongValue - 1;
                        }
                        map.remove(this);
                        map.remove(chronoField);
                        map.remove(temporalField);
                        return localDateOf.a0(jSubtractExact);
                    }
                    j$.time.g.a("Resolve requires IsoChronology");
                }
                return null;
            }

            @Override // j$.time.temporal.TemporalField
            public final long L(TemporalAccessor temporalAccessor) {
                if (!q(temporalAccessor)) {
                    throw new q("Unsupported field: DayOfQuarter");
                }
                return temporalAccessor.g(ChronoField.DAY_OF_YEAR) - g.a[((temporalAccessor.g(ChronoField.MONTH_OF_YEAR) - 1) / 3) + (j$.time.chrono.p.d.S(temporalAccessor.j(ChronoField.YEAR)) ? 4 : 0)];
            }

            @Override // j$.time.temporal.TemporalField
            public final Temporal R(Temporal temporal, long j) {
                long jL = L(temporal);
                range().b(j, this);
                ChronoField chronoField = ChronoField.DAY_OF_YEAR;
                return temporal.a((j - jL) + temporal.j(chronoField), chronoField);
            }

            @Override // j$.time.temporal.TemporalField
            public final boolean q(TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.h(ChronoField.DAY_OF_YEAR) || !temporalAccessor.h(ChronoField.MONTH_OF_YEAR) || !temporalAccessor.h(ChronoField.YEAR)) {
                    return false;
                }
                g gVar2 = i.a;
                return Chronology.p(temporalAccessor).equals(j$.time.chrono.p.d);
            }

            @Override // j$.time.temporal.TemporalField
            public final r range() {
                return r.g(1L, 90L, 92L);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "DayOfQuarter";
            }

            @Override // j$.time.temporal.TemporalField
            public final r y(TemporalAccessor temporalAccessor) {
                if (!q(temporalAccessor)) {
                    throw new q("Unsupported field: DayOfQuarter");
                }
                long j = temporalAccessor.j(g.QUARTER_OF_YEAR);
                if (j == 1) {
                    return j$.time.chrono.p.d.S(temporalAccessor.j(ChronoField.YEAR)) ? r.f(1L, 91L) : r.f(1L, 90L);
                }
                return j == 2 ? r.f(1L, 91L) : (j == 3 || j == 4) ? r.f(1L, 92L) : range();
            }
        };
        DAY_OF_QUARTER = gVar;
        g gVar2 = new g() { // from class: j$.time.temporal.d
            @Override // j$.time.temporal.TemporalField
            public final long L(TemporalAccessor temporalAccessor) {
                if (q(temporalAccessor)) {
                    return (temporalAccessor.j(ChronoField.MONTH_OF_YEAR) + 2) / 3;
                }
                throw new q("Unsupported field: QuarterOfYear");
            }

            @Override // j$.time.temporal.TemporalField
            public final Temporal R(Temporal temporal, long j) {
                long jL = L(temporal);
                range().b(j, this);
                ChronoField chronoField = ChronoField.MONTH_OF_YEAR;
                return temporal.a(((j - jL) * 3) + temporal.j(chronoField), chronoField);
            }

            @Override // j$.time.temporal.TemporalField
            public final boolean q(TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.h(ChronoField.MONTH_OF_YEAR)) {
                    return false;
                }
                g gVar3 = i.a;
                return Chronology.p(temporalAccessor).equals(j$.time.chrono.p.d);
            }

            @Override // j$.time.temporal.TemporalField
            public final r range() {
                return r.f(1L, 4L);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "QuarterOfYear";
            }

            @Override // j$.time.temporal.TemporalField
            public final r y(TemporalAccessor temporalAccessor) {
                if (q(temporalAccessor)) {
                    return range();
                }
                throw new q("Unsupported field: QuarterOfYear");
            }
        };
        QUARTER_OF_YEAR = gVar2;
        g gVar3 = new g() { // from class: j$.time.temporal.e
            @Override // j$.time.temporal.TemporalField
            public final TemporalAccessor E(Map map, a0 a0Var, b0 b0Var) {
                LocalDate localDateA;
                long j;
                TemporalField temporalField = g.WEEK_BASED_YEAR;
                Long l = (Long) map.get(temporalField);
                ChronoField chronoField = ChronoField.DAY_OF_WEEK;
                Long l2 = (Long) map.get(chronoField);
                if (l != null && l2 != null) {
                    int iA = temporalField.range().a(l.longValue(), temporalField);
                    long jLongValue = ((Long) map.get(g.WEEK_OF_WEEK_BASED_YEAR)).longValue();
                    g gVar4 = i.a;
                    if (Chronology.p(a0Var).equals(j$.time.chrono.p.d)) {
                        LocalDate localDateOf = LocalDate.of(iA, 1, 4);
                        if (b0Var == b0.LENIENT) {
                            long jLongValue2 = l2.longValue();
                            if (jLongValue2 > 7) {
                                long j2 = jLongValue2 - 1;
                                localDateOf = localDateOf.b0(j2 / 7);
                                j = j2 % 7;
                            } else {
                                if (jLongValue2 < 1) {
                                    localDateOf = localDateOf.b0(Math.subtractExact(jLongValue2, 7L) / 7);
                                    j = (jLongValue2 + 6) % 7;
                                }
                                localDateA = localDateOf.b0(Math.subtractExact(jLongValue, 1L)).a(jLongValue2, chronoField);
                            }
                            jLongValue2 = j + 1;
                            localDateA = localDateOf.b0(Math.subtractExact(jLongValue, 1L)).a(jLongValue2, chronoField);
                        } else {
                            int iA2 = chronoField.b.a(l2.longValue(), chronoField);
                            if (jLongValue < 1 || jLongValue > 52) {
                                if (b0Var == b0.STRICT) {
                                    g.W(localDateOf).b(jLongValue, this);
                                } else {
                                    range().b(jLongValue, this);
                                }
                            }
                            localDateA = localDateOf.b0(jLongValue - 1).a(iA2, chronoField);
                        }
                        map.remove(this);
                        map.remove(temporalField);
                        map.remove(chronoField);
                        return localDateA;
                    }
                    j$.time.g.a("Resolve requires IsoChronology");
                }
                return null;
            }

            @Override // j$.time.temporal.TemporalField
            public final long L(TemporalAccessor temporalAccessor) {
                if (q(temporalAccessor)) {
                    return g.T(LocalDate.E(temporalAccessor));
                }
                throw new q("Unsupported field: WeekOfWeekBasedYear");
            }

            @Override // j$.time.temporal.TemporalField
            public final Temporal R(Temporal temporal, long j) {
                range().b(j, this);
                return temporal.b(Math.subtractExact(j, L(temporal)), a.WEEKS);
            }

            @Override // j$.time.temporal.TemporalField
            public final boolean q(TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.h(ChronoField.EPOCH_DAY)) {
                    return false;
                }
                g gVar4 = i.a;
                return Chronology.p(temporalAccessor).equals(j$.time.chrono.p.d);
            }

            @Override // j$.time.temporal.TemporalField
            public final r range() {
                return r.g(1L, 52L, 53L);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekOfWeekBasedYear";
            }

            @Override // j$.time.temporal.TemporalField
            public final r y(TemporalAccessor temporalAccessor) {
                if (q(temporalAccessor)) {
                    return g.W(LocalDate.E(temporalAccessor));
                }
                throw new q("Unsupported field: WeekOfWeekBasedYear");
            }
        };
        WEEK_OF_WEEK_BASED_YEAR = gVar3;
        g gVar4 = new g() { // from class: j$.time.temporal.f
            @Override // j$.time.temporal.TemporalField
            public final long L(TemporalAccessor temporalAccessor) {
                if (q(temporalAccessor)) {
                    return g.U(LocalDate.E(temporalAccessor));
                }
                throw new q("Unsupported field: WeekBasedYear");
            }

            @Override // j$.time.temporal.TemporalField
            public final Temporal R(Temporal temporal, long j) {
                if (!q(temporal)) {
                    throw new q("Unsupported field: WeekBasedYear");
                }
                int iA = ChronoField.YEAR.b.a(j, g.WEEK_BASED_YEAR);
                LocalDate localDateE = LocalDate.E(temporal);
                int iG = localDateE.g(ChronoField.DAY_OF_WEEK);
                int iT = g.T(localDateE);
                if (iT == 53 && g.V(iA) == 52) {
                    iT = 52;
                }
                return temporal.i(LocalDate.of(iA, 1, 4).a0(((iT - 1) * 7) + (iG - r3.g(r6))));
            }

            @Override // j$.time.temporal.TemporalField
            public final boolean q(TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.h(ChronoField.EPOCH_DAY)) {
                    return false;
                }
                g gVar5 = i.a;
                return Chronology.p(temporalAccessor).equals(j$.time.chrono.p.d);
            }

            @Override // j$.time.temporal.TemporalField
            public final r range() {
                return ChronoField.YEAR.b;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekBasedYear";
            }

            @Override // j$.time.temporal.TemporalField
            public final r y(TemporalAccessor temporalAccessor) {
                if (q(temporalAccessor)) {
                    return ChronoField.YEAR.b;
                }
                throw new q("Unsupported field: WeekBasedYear");
            }
        };
        WEEK_BASED_YEAR = gVar4;
        b = new g[]{gVar, gVar2, gVar3, gVar4};
        a = new int[]{0, 90, 181, 273, 0, 91, 182, 274};
    }

    public static int T(LocalDate localDate) {
        int iOrdinal = localDate.getDayOfWeek().ordinal();
        int iR = localDate.R() - 1;
        int i = (3 - iOrdinal) + iR;
        int i2 = i - ((i / 7) * 7);
        int i3 = i2 - 3;
        if (i3 < -3) {
            i3 = i2 + 4;
        }
        if (iR < i3) {
            if (localDate.R() != 180) {
                localDate = LocalDate.Y(localDate.a, 180);
            }
            return (int) W(localDate.c0(-1L)).d;
        }
        int i4 = ((iR - i3) / 7) + 1;
        if (i4 != 53 || i3 == -3 || (i3 == -2 && localDate.v())) {
            return i4;
        }
        return 1;
    }

    public static int U(LocalDate localDate) {
        int year = localDate.getYear();
        int iR = localDate.R();
        if (iR <= 3) {
            return iR - localDate.getDayOfWeek().ordinal() < -2 ? year - 1 : year;
        }
        if (iR >= 363) {
            return ((iR - 363) - (localDate.v() ? 1 : 0)) - localDate.getDayOfWeek().ordinal() >= 0 ? year + 1 : year;
        }
        return year;
    }

    public static int V(int i) {
        LocalDate localDateOf = LocalDate.of(i, 1, 1);
        if (localDateOf.getDayOfWeek() != DayOfWeek.THURSDAY) {
            return (localDateOf.getDayOfWeek() == DayOfWeek.WEDNESDAY && localDateOf.v()) ? 53 : 52;
        }
        return 53;
    }

    public static r W(LocalDate localDate) {
        return r.f(1L, V(U(localDate)));
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) b.clone();
    }

    @Override // j$.time.temporal.TemporalField
    public final boolean isDateBased() {
        return true;
    }
}

package j$.time;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Clock {

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public final /* synthetic */ class VivifiedWrapper extends Clock {
        public final /* synthetic */ java.time.Clock a;

        public VivifiedWrapper(java.time.Clock clock) {
            this.a = clock;
        }

        public static /* synthetic */ Clock convert(java.time.Clock clock) {
            if (clock == null) {
                return null;
            }
            return new VivifiedWrapper(clock);
        }

        @Override // j$.time.Clock
        public final ZoneId a() {
            java.time.ZoneId zone = this.a.getZone();
            if (zone == null) {
                return null;
            }
            return ZoneId.of(zone.getId());
        }

        @Override // j$.time.Clock
        public final Instant b() {
            java.time.Instant instant = this.a.instant();
            if (instant == null) {
                return null;
            }
            return Instant.ofEpochSecond(instant.getEpochSecond(), instant.getNano());
        }

        @Override // j$.time.Clock
        public final /* synthetic */ boolean equals(Object obj) {
            java.time.Clock clock = this.a;
            if (obj instanceof VivifiedWrapper) {
                obj = ((VivifiedWrapper) obj).a;
            }
            return clock.equals(obj);
        }

        public final /* synthetic */ int hashCode() {
            return this.a.hashCode();
        }

        @Override // j$.time.Clock
        public final /* synthetic */ long millis() {
            return this.a.millis();
        }
    }

    public static Clock systemDefaultZone() {
        return new a(ZoneId.systemDefault());
    }

    public abstract ZoneId a();

    public abstract Instant b();

    public boolean equals(Object obj) {
        return this == obj;
    }

    public long millis() {
        return b().toEpochMilli();
    }
}

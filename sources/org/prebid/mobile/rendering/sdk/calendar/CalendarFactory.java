package org.prebid.mobile.rendering.sdk.calendar;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class CalendarFactory {
    public ICalendar a;

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static class CalendarImplHolder {
        public static final CalendarFactory a;

        static {
            CalendarFactory calendarFactory = new CalendarFactory();
            calendarFactory.a = new CalendarGTE14();
            a = calendarFactory;
        }
    }

    public static ICalendar a() {
        return CalendarImplHolder.a.a;
    }
}

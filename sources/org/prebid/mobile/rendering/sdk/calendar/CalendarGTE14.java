package org.prebid.mobile.rendering.sdk.calendar;

import android.content.Context;
import android.content.Intent;
import androidx.camera.camera2.adapter.b0;
import com.adjust.sdk.plugin.AdjustSociomantic;
import java.util.Date;
import org.prebid.mobile.rendering.sdk.calendar.CalendarRepeatRule;
import org.prebid.mobile.rendering.utils.helpers.ExternalViewerUtils;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
final class CalendarGTE14 implements ICalendar {

    /* JADX INFO: renamed from: org.prebid.mobile.rendering.sdk.calendar.CalendarGTE14$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[CalendarRepeatRule.Frequency.values().length];
            a = iArr;
            try {
                iArr[CalendarRepeatRule.Frequency.DAILY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[CalendarRepeatRule.Frequency.MONTHLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[CalendarRepeatRule.Frequency.WEEKLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[CalendarRepeatRule.Frequency.YEARLY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static String b(Short[] shArr, String str) {
        if (shArr == null || shArr.length <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Short sh2 : shArr) {
            if (sh2 != null) {
                sb.append(",");
                sb.append(sh2);
            }
        }
        if (sb.length() <= 0) {
            return "";
        }
        StringBuilder sbDeleteCharAt = sb.deleteCharAt(0);
        StringBuilder sbG = b0.g(";", str, "=");
        sbG.append(sbDeleteCharAt.toString());
        return sbG.toString();
    }

    @Override // org.prebid.mobile.rendering.sdk.calendar.ICalendar
    public final void a(Context context, CalendarEventWrapper calendarEventWrapper) {
        long jCurrentTimeMillis;
        long jCurrentTimeMillis2;
        String str = calendarEventWrapper.c;
        String str2 = calendarEventWrapper.a;
        String str3 = calendarEventWrapper.b;
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        if (str3 == null) {
            str3 = "";
        }
        Intent intent = new Intent("android.intent.action.INSERT");
        intent.setType("vnd.android.cursor.item/event");
        intent.putExtra("title", str);
        intent.putExtra(AdjustSociomantic.SCMDescription, str2);
        intent.putExtra("eventLocation", str3);
        DateWrapper dateWrapper = calendarEventWrapper.d;
        if (dateWrapper != null) {
            Date date = dateWrapper.a;
            jCurrentTimeMillis = date != null ? date.getTime() : 0L;
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        intent.putExtra("beginTime", jCurrentTimeMillis);
        DateWrapper dateWrapper2 = calendarEventWrapper.e;
        if (dateWrapper2 != null) {
            Date date2 = dateWrapper2.a;
            jCurrentTimeMillis2 = date2 != null ? date2.getTime() : 0L;
        } else {
            jCurrentTimeMillis2 = System.currentTimeMillis() + 1800000;
        }
        intent.putExtra("endTime", jCurrentTimeMillis2);
        intent.putExtra("allDay", false);
        intent.putExtra("accessLevel", 0);
        intent.putExtra("availability", 1);
        CalendarRepeatRule calendarRepeatRule = calendarEventWrapper.f;
        if (calendarRepeatRule != null) {
            StringBuilder sb = new StringBuilder();
            int i = AnonymousClass1.a[calendarRepeatRule.a.ordinal()];
            if (i == 1) {
                sb.append("FREQ=DAILY");
            } else if (i == 2) {
                sb.append("FREQ=MONTHLY");
            } else if (i == 3) {
                sb.append("FREQ=WEEKLY");
            } else if (i == 4) {
                sb.append("FREQ=YEARLY");
            }
            if (calendarRepeatRule.b != null) {
                sb.append(";INTERVAL=");
                sb.append(calendarRepeatRule.b);
            }
            Short[] shArr = calendarRepeatRule.e;
            if (shArr != null && shArr.length > 0) {
                StringBuilder sb2 = new StringBuilder();
                for (Short sh2 : calendarRepeatRule.e) {
                    if (sh2 != null) {
                        switch (sh2.shortValue()) {
                            case 0:
                                sb2.append(",SU");
                                break;
                            case 1:
                                sb2.append(",MO");
                                break;
                            case 2:
                                sb2.append(",TU");
                                break;
                            case 3:
                                sb2.append(",WE");
                                break;
                            case 4:
                                sb2.append(",TH");
                                break;
                            case 5:
                                sb2.append(",FR");
                                break;
                            case 6:
                                sb2.append(",SA");
                                break;
                        }
                    }
                }
                if (sb2.length() > 0) {
                    StringBuilder sbDeleteCharAt = sb2.deleteCharAt(0);
                    sb.append(";BYDAY=");
                    sb.append(sbDeleteCharAt.toString());
                }
            }
            sb.append(b(calendarRepeatRule.f, "BYMONTHDAY"));
            sb.append(b(calendarRepeatRule.g, "BYYEARDAY"));
            sb.append(b(calendarRepeatRule.i, "BYMONTH"));
            sb.append(b(calendarRepeatRule.h, "BYWEEKNO"));
            if (calendarRepeatRule.c != null) {
                sb.append(";UNTIL=");
                Date date3 = calendarRepeatRule.c.a;
                sb.append(date3 != null ? date3.getTime() : 0L);
            }
            intent.putExtra("rrule", sb.toString());
        }
        DateWrapper dateWrapper3 = calendarEventWrapper.g;
        if (dateWrapper3 != null && !dateWrapper3.b) {
            intent.putExtra("hasAlarm", true);
        }
        ExternalViewerUtils.c(context, intent);
    }
}

package org.prebid.mobile.rendering.sdk.calendar;

import java.text.ParseException;
import org.json.JSONArray;
import org.json.JSONObject;
import org.prebid.mobile.LogUtil;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class CalendarRepeatRule {
    public final Frequency a;
    public final Integer b;
    public final DateWrapper c;
    public DateWrapper[] d;
    public final Short[] e;
    public final Short[] f;
    public final Short[] g;
    public final Short[] h;
    public final Short[] i;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class Frequency {
        private static final /* synthetic */ Frequency[] $VALUES;
        public static final Frequency DAILY;
        public static final Frequency MONTHLY;
        public static final Frequency UNKNOWN;
        public static final Frequency WEEKLY;
        public static final Frequency YEARLY;

        static {
            Frequency frequency = new Frequency("DAILY", 0);
            DAILY = frequency;
            Frequency frequency2 = new Frequency("WEEKLY", 1);
            WEEKLY = frequency2;
            Frequency frequency3 = new Frequency("MONTHLY", 2);
            MONTHLY = frequency3;
            Frequency frequency4 = new Frequency("YEARLY", 3);
            YEARLY = frequency4;
            Frequency frequency5 = new Frequency("UNKNOWN", 4);
            UNKNOWN = frequency5;
            $VALUES = new Frequency[]{frequency, frequency2, frequency3, frequency4, frequency5};
        }

        public static Frequency valueOf(String str) {
            return (Frequency) Enum.valueOf(Frequency.class, str);
        }

        public static Frequency[] values() {
            return (Frequency[]) $VALUES.clone();
        }
    }

    public CalendarRepeatRule(JSONObject jSONObject) {
        this.b = 1;
        String strOptString = jSONObject.optString("frequency", null);
        if (strOptString == null || strOptString.equals("")) {
            this.a = Frequency.UNKNOWN;
        } else if (strOptString.equalsIgnoreCase("daily")) {
            this.a = Frequency.DAILY;
        } else if (strOptString.equalsIgnoreCase("monthly")) {
            this.a = Frequency.MONTHLY;
        } else if (strOptString.equalsIgnoreCase("weekly")) {
            this.a = Frequency.WEEKLY;
        } else if (strOptString.equalsIgnoreCase("yearly")) {
            this.a = Frequency.YEARLY;
        } else {
            this.a = Frequency.UNKNOWN;
        }
        String strOptString2 = jSONObject.optString("interval", null);
        if (strOptString2 != null && !strOptString2.equals("")) {
            try {
                this.b = Integer.valueOf(Integer.parseInt(strOptString2));
            } catch (Exception e) {
                LogUtil.c("CalendarRepeatRule", "Failed to set interval:" + e.getMessage());
            }
        }
        String strOptString3 = jSONObject.optString("expires", null);
        if (strOptString3 != null && !strOptString3.equals("")) {
            try {
                this.c = new DateWrapper(strOptString3);
            } catch (ParseException e2) {
                LogUtil.c("CalendarRepeatRule", "Failed to parse expires date:" + e2.getMessage());
            }
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("exceptionDates");
        if (jSONArrayOptJSONArray != null) {
            try {
                String[] strArr = new String[jSONArrayOptJSONArray.length()];
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    strArr[i] = jSONArrayOptJSONArray.optString(i, null);
                }
                a(strArr);
            } catch (Exception e3) {
                LogUtil.c("CalendarRepeatRule", "Failed to set exception days:" + e3.getMessage());
            }
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("daysInWeek");
        if (jSONArrayOptJSONArray2 != null) {
            try {
                Short[] shArr = new Short[jSONArrayOptJSONArray2.length()];
                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                    String strOptString4 = jSONArrayOptJSONArray2.optString(i2, null);
                    shArr[i2] = (strOptString4 == null || strOptString4.equals("")) ? null : Short.valueOf(strOptString4);
                }
                this.e = shArr;
            } catch (Exception e4) {
                LogUtil.c("CalendarRepeatRule", "Failed to set days in week:" + e4.getMessage());
            }
        }
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("daysInMonth");
        if (jSONArrayOptJSONArray3 != null) {
            try {
                Short[] shArr2 = new Short[jSONArrayOptJSONArray3.length()];
                for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                    String strOptString5 = jSONArrayOptJSONArray3.optString(i3, null);
                    shArr2[i3] = (strOptString5 == null || strOptString5.equals("")) ? null : Short.valueOf(strOptString5);
                }
                this.f = shArr2;
            } catch (Exception e5) {
                LogUtil.c("CalendarRepeatRule", "Failed to set days in month:" + e5.getMessage());
            }
        }
        JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("daysInYear");
        if (jSONArrayOptJSONArray4 != null) {
            try {
                Short[] shArr3 = new Short[jSONArrayOptJSONArray4.length()];
                for (int i4 = 0; i4 < jSONArrayOptJSONArray4.length(); i4++) {
                    String strOptString6 = jSONArrayOptJSONArray4.optString(i4, null);
                    shArr3[i4] = (strOptString6 == null || strOptString6.equals("")) ? null : Short.valueOf(strOptString6);
                }
                this.g = shArr3;
            } catch (Exception e6) {
                LogUtil.c("CalendarRepeatRule", "Failed to set days in year:" + e6.getMessage());
            }
        }
        JSONArray jSONArrayOptJSONArray5 = jSONObject.optJSONArray("weeksInMonth");
        if (jSONArrayOptJSONArray5 != null) {
            try {
                Short[] shArr4 = new Short[jSONArrayOptJSONArray5.length()];
                for (int i5 = 0; i5 < jSONArrayOptJSONArray5.length(); i5++) {
                    String strOptString7 = jSONArrayOptJSONArray5.optString(i5, null);
                    shArr4[i5] = (strOptString7 == null || strOptString7.equals("")) ? null : Short.valueOf(strOptString7);
                }
                this.h = shArr4;
            } catch (Exception e7) {
                LogUtil.c("CalendarRepeatRule", "Failed to set weeks in month:" + e7.getMessage());
            }
        }
        JSONArray jSONArrayOptJSONArray6 = jSONObject.optJSONArray("monthsInYear");
        if (jSONArrayOptJSONArray6 != null) {
            try {
                Short[] shArr5 = new Short[jSONArrayOptJSONArray6.length()];
                for (int i6 = 0; i6 < jSONArrayOptJSONArray6.length(); i6++) {
                    String strOptString8 = jSONArrayOptJSONArray6.optString(i6, null);
                    shArr5[i6] = (strOptString8 == null || strOptString8.equals("")) ? null : Short.valueOf(strOptString8);
                }
                this.i = shArr5;
            } catch (Exception e8) {
                LogUtil.c("CalendarRepeatRule", "Failed to set months in year:" + e8.getMessage());
            }
        }
    }

    public final void a(String[] strArr) {
        this.d = new DateWrapper[strArr.length];
        int i = 0;
        for (String str : strArr) {
            try {
                this.d[i] = new DateWrapper(str);
            } catch (ParseException e) {
                this.d[i] = null;
                LogUtil.c("CalendarRepeatRule", "Failed to parse exception date:" + e.getMessage());
            }
            i++;
        }
    }
}

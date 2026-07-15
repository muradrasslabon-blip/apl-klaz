package org.prebid.mobile.rendering.sdk.calendar;

import com.adjust.sdk.plugin.AdjustSociomantic;
import java.text.ParseException;
import org.json.JSONObject;
import org.prebid.mobile.LogUtil;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class CalendarEventWrapper {
    public final String a;
    public final String b;
    public final String c;
    public final DateWrapper d;
    public final DateWrapper e;
    public final CalendarRepeatRule f;
    public final DateWrapper g;

    public CalendarEventWrapper(JSONObject jSONObject) {
        jSONObject.optString("id", null);
        this.a = jSONObject.optString(AdjustSociomantic.SCMDescription, null);
        this.b = jSONObject.optString("location", null);
        this.c = jSONObject.optString("summary", null);
        try {
            this.d = new DateWrapper(jSONObject.optString("start", null));
        } catch (ParseException e) {
            LogUtil.c("CalendarEventWrapper", "Failed to parse start date:" + e.getMessage());
        }
        try {
            this.e = new DateWrapper(jSONObject.optString("end", null));
        } catch (ParseException e2) {
            LogUtil.c("CalendarEventWrapper", "Failed to parse end date:" + e2.getMessage());
        }
        String strOptString = jSONObject.optString("status", null);
        if (strOptString != null && !strOptString.equals("") && !strOptString.equalsIgnoreCase("pending") && !strOptString.equalsIgnoreCase("tentative") && !strOptString.equalsIgnoreCase(AdjustSociomantic.SCMActionConfirmed)) {
            strOptString.equalsIgnoreCase("cancelled");
        }
        String strOptString2 = jSONObject.optString("transparency", null);
        if (strOptString2 != null && !strOptString2.equals("") && !strOptString2.equalsIgnoreCase("transparent")) {
            strOptString2.equalsIgnoreCase("opaque");
        }
        String strOptString3 = jSONObject.optString("recurrence", null);
        if (strOptString3 != null && !strOptString3.equals("")) {
            try {
                this.f = new CalendarRepeatRule(new JSONObject(strOptString3));
            } catch (Exception e3) {
                LogUtil.c("CalendarEventWrapper", "Failed to set calendar recurrence:" + e3.getMessage());
            }
        }
        try {
            this.g = new DateWrapper(jSONObject.optString("reminder", null));
        } catch (ParseException e4) {
            LogUtil.c("CalendarEventWrapper", "Failed to parse reminder date:" + e4.getMessage());
        }
    }
}

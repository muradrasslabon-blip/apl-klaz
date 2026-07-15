package org.prebid.mobile.rendering.models.openrtb.bidRequests;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.prebid.mobile.LogUtil;
import org.prebid.mobile.PrebidMobile;
import org.prebid.mobile.api.data.Position;
import org.prebid.mobile.configuration.PBSConfig;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class MobileSdkPassThrough {
    public Boolean a;
    public Integer b;
    public Integer c;
    public Double d;
    public Double e;
    public Position f;
    public Position g;
    public Integer h;
    public Integer i;
    public final JSONObject j;

    public MobileSdkPassThrough(JSONObject jSONObject) {
        this.h = 0;
        this.i = 0;
        try {
            if (jSONObject.has("adconfiguration")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("adconfiguration");
                this.j = jSONObject2;
                try {
                    if (jSONObject2.has("ismuted")) {
                        this.a = (Boolean) Boolean.class.cast(jSONObject2.get("ismuted"));
                    }
                } catch (JSONException unused) {
                    LogUtil.c("MobileSdkPassThrough", "Object ismuted has wrong type!");
                }
                JSONObject jSONObject3 = this.j;
                try {
                    if (jSONObject3.has("maxvideoduration")) {
                        this.b = (Integer) Integer.class.cast(jSONObject3.get("maxvideoduration"));
                    }
                } catch (JSONException unused2) {
                    LogUtil.c("MobileSdkPassThrough", "Object maxvideoduration has wrong type!");
                }
                JSONObject jSONObject4 = this.j;
                try {
                    if (jSONObject4.has("skipdelay")) {
                        this.c = (Integer) Integer.class.cast(jSONObject4.get("skipdelay"));
                    }
                } catch (JSONException unused3) {
                    LogUtil.c("MobileSdkPassThrough", "Object skipdelay has wrong type!");
                }
                JSONObject jSONObject5 = this.j;
                try {
                    if (jSONObject5.has("closebuttonarea")) {
                        this.d = (Double) Double.class.cast(jSONObject5.get("closebuttonarea"));
                    }
                } catch (JSONException unused4) {
                    LogUtil.c("MobileSdkPassThrough", "Object closebuttonarea has wrong type!");
                }
                JSONObject jSONObject6 = this.j;
                try {
                    if (jSONObject6.has("skipbuttonarea")) {
                        this.e = (Double) Double.class.cast(jSONObject6.get("skipbuttonarea"));
                    }
                } catch (JSONException unused5) {
                    LogUtil.c("MobileSdkPassThrough", "Object skipbuttonarea has wrong type!");
                }
                JSONObject jSONObject7 = this.j;
                try {
                    if (jSONObject7.has("closebuttonposition")) {
                        this.f = Position.a((String) String.class.cast(jSONObject7.get("closebuttonposition")));
                    }
                } catch (JSONException unused6) {
                    LogUtil.c("MobileSdkPassThrough", "Object closebuttonposition has wrong type!");
                }
                JSONObject jSONObject8 = this.j;
                try {
                    if (jSONObject8.has("skipbuttonposition")) {
                        this.g = Position.a((String) String.class.cast(jSONObject8.get("skipbuttonposition")));
                    }
                } catch (JSONException unused7) {
                    LogUtil.c("MobileSdkPassThrough", "Object skipbuttonposition has wrong type!");
                }
            }
        } catch (JSONException unused8) {
            LogUtil.c("MobileSdkPassThrough", "Can't parse adconfiguration");
        }
        try {
            if (jSONObject.has("sdkconfiguration")) {
                JSONObject jSONObject9 = jSONObject.getJSONObject("sdkconfiguration");
                this.j = jSONObject9;
                if (jSONObject9.has("cftbanner")) {
                    try {
                        if (jSONObject9.has("cftbanner")) {
                            this.h = (Integer) Integer.class.cast(jSONObject9.get("cftbanner"));
                        }
                    } catch (JSONException unused9) {
                        LogUtil.c("MobileSdkPassThrough", "Object cftbanner has wrong type!");
                    }
                }
                if (jSONObject9.has("cftprerender")) {
                    JSONObject jSONObject10 = this.j;
                    try {
                        if (jSONObject10.has("cftprerender")) {
                            this.i = (Integer) Integer.class.cast(jSONObject10.get("cftprerender"));
                        }
                    } catch (JSONException unused10) {
                        LogUtil.c("MobileSdkPassThrough", "Object cftprerender has wrong type!");
                    }
                }
                int iIntValue = this.h.intValue();
                int iIntValue2 = this.i.intValue();
                PBSConfig pBSConfig = new PBSConfig();
                pBSConfig.a = iIntValue;
                pBSConfig.b = iIntValue2;
                PrebidMobile.j = pBSConfig;
            }
        } catch (JSONException unused11) {
            LogUtil.c("MobileSdkPassThrough", "Can't parse sdkconfiguration");
        }
    }

    public static MobileSdkPassThrough a(MobileSdkPassThrough mobileSdkPassThrough, MobileSdkPassThrough mobileSdkPassThrough2) {
        if (mobileSdkPassThrough == null && mobileSdkPassThrough2 == null) {
            return null;
        }
        if (mobileSdkPassThrough == null) {
            return mobileSdkPassThrough2;
        }
        if (mobileSdkPassThrough2 != null) {
            if (mobileSdkPassThrough.a == null) {
                mobileSdkPassThrough.a = mobileSdkPassThrough2.a;
            }
            if (mobileSdkPassThrough.b == null) {
                mobileSdkPassThrough.b = mobileSdkPassThrough2.b;
            }
            if (mobileSdkPassThrough.c == null) {
                mobileSdkPassThrough.c = mobileSdkPassThrough2.c;
            }
            if (mobileSdkPassThrough.d == null) {
                mobileSdkPassThrough.d = mobileSdkPassThrough2.d;
            }
            if (mobileSdkPassThrough.e == null) {
                mobileSdkPassThrough.e = mobileSdkPassThrough2.e;
            }
            if (mobileSdkPassThrough.f == null) {
                mobileSdkPassThrough.f = mobileSdkPassThrough2.f;
            }
            if (mobileSdkPassThrough.g == null) {
                mobileSdkPassThrough.g = mobileSdkPassThrough2.g;
            }
        }
        return mobileSdkPassThrough;
    }

    public static MobileSdkPassThrough b(JSONObject jSONObject) {
        try {
            if (jSONObject.has("prebid")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("prebid");
                if (jSONObject2.has("passthrough")) {
                    JSONArray jSONArray = jSONObject2.getJSONArray("passthrough");
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                        if (jSONObject3.has("type") && jSONObject3.getString("type").equals("prebidmobilesdk") && (jSONObject3.has("adconfiguration") || jSONObject3.has("sdkconfiguration"))) {
                            return new MobileSdkPassThrough(jSONObject3);
                        }
                    }
                }
            }
            return null;
        } catch (JSONException unused) {
            LogUtil.c("MobileSdkPassThrough", "Can't parse json");
            return null;
        }
    }
}

package com.iab.omid.library.prebidorg.utils;

import android.content.res.Resources;
import android.graphics.Point;
import android.util.Log;
import android.view.WindowManager;
import com.amazon.device.ads.DtbConstants;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b {
    public static WindowManager a;
    public static final String[] b = {"x", "y", DtbConstants.AMZN_CREATIVE_WIDTH_KEY, DtbConstants.AMZN_CREATIVE_HEIGHT_KEY};
    public static float c = Resources.getSystem().getDisplayMetrics().density;

    public static JSONObject a(int i, int i2, int i3, int i4) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("x", i / c);
            jSONObject.put("y", i2 / c);
            jSONObject.put(DtbConstants.AMZN_CREATIVE_WIDTH_KEY, i3 / c);
            jSONObject.put(DtbConstants.AMZN_CREATIVE_HEIGHT_KEY, i4 / c);
            return jSONObject;
        } catch (JSONException e) {
            Log.e("OMIDLIB", "Error with creating viewStateObject", e);
            return jSONObject;
        }
    }

    public static void b(JSONObject jSONObject, String str, Object obj) {
        try {
            jSONObject.put(str, obj);
        } catch (NullPointerException | JSONException e) {
            Log.e("OMIDLIB", "JSONException during JSONObject.put for name [" + str + "]", e);
        }
    }

    public static void c(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childViews");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
                jSONObject.put("childViews", jSONArrayOptJSONArray);
            }
            jSONArrayOptJSONArray.put(jSONObject2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public static void d(JSONObject jSONObject) {
        float f;
        float f2;
        if (a != null) {
            Point point = new Point(0, 0);
            a.getDefaultDisplay().getRealSize(point);
            float f3 = point.x;
            float f4 = c;
            f = f3 / f4;
            f2 = point.y / f4;
        } else {
            f = BitmapDescriptorFactory.HUE_RED;
            f2 = 0.0f;
        }
        try {
            jSONObject.put(DtbConstants.AMZN_CREATIVE_WIDTH_KEY, f);
            jSONObject.put(DtbConstants.AMZN_CREATIVE_HEIGHT_KEY, f2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public static boolean e(JSONObject jSONObject, JSONObject jSONObject2) {
        boolean z;
        if (jSONObject != null || jSONObject2 != null) {
            if (jSONObject != null && jSONObject2 != null) {
                int i = 0;
                while (true) {
                    if (i < 4) {
                        String str = b[i];
                        if (jSONObject.optDouble(str) != jSONObject2.optDouble(str)) {
                            break;
                        }
                        i++;
                    } else if (jSONObject.optString("adSessionId", "").equals(jSONObject2.optString("adSessionId", "")) && Boolean.valueOf(jSONObject.optBoolean("noOutputDevice")).equals(Boolean.valueOf(jSONObject2.optBoolean("noOutputDevice"))) && Boolean.valueOf(jSONObject.optBoolean("hasWindowFocus")).equals(Boolean.valueOf(jSONObject2.optBoolean("hasWindowFocus")))) {
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("isFriendlyObstructionFor");
                        JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("isFriendlyObstructionFor");
                        if (jSONArrayOptJSONArray != null || jSONArrayOptJSONArray2 != null) {
                            if ((jSONArrayOptJSONArray == null && jSONArrayOptJSONArray2 == null) || (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray.length() == jSONArrayOptJSONArray2.length())) {
                                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                                    if (!jSONArrayOptJSONArray.optString(i2, "").equals(jSONArrayOptJSONArray2.optString(i2, ""))) {
                                        break;
                                    }
                                }
                            }
                        }
                        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("childViews");
                        JSONArray jSONArrayOptJSONArray4 = jSONObject2.optJSONArray("childViews");
                        if (jSONArrayOptJSONArray3 != null || jSONArrayOptJSONArray4 != null) {
                            if ((jSONArrayOptJSONArray3 == null && jSONArrayOptJSONArray4 == null) || (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray4 != null && jSONArrayOptJSONArray3.length() == jSONArrayOptJSONArray4.length())) {
                                for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                                    if (e(jSONArrayOptJSONArray3.optJSONObject(i3), jSONArrayOptJSONArray4.optJSONObject(i3))) {
                                    }
                                }
                            }
                            z = false;
                            if (!z) {
                            }
                        }
                        z = true;
                        if (!z) {
                            break;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }
}

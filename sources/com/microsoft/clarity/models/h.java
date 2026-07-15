package com.microsoft.clarity.models;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Build;
import com.braze.l1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.e0;
import kotlin.collections.g0;
import kotlin.collections.i0;
import kotlin.collections.t;
import kotlin.collections.x;
import kotlin.jvm.internal.k0;
import kotlin.text.w;
import kotlin.text.z;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h {
    public final List A;
    public final List B;
    public final List C;
    public final List D;
    public final Bitmap.CompressFormat E;
    public final int F;
    public final boolean G;
    public final boolean H;
    public final SharedPreferences a;
    public final k b;
    public final Set c;
    public final Set d;
    public final Set e;
    public final Set f;
    public final int g;
    public final int h;
    public final boolean i;
    public final boolean j;
    public final String k;
    public final String l;
    public final Set m;
    public final Set n;
    public final Set o;
    public final Set p;
    public final Set q;
    public final Set r;
    public final Set s;
    public final Set t;
    public final ArrayList u;
    public final ArrayList v;
    public final boolean w;
    public final Long x;
    public final boolean y;
    public final boolean z;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v47, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v48, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v51, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v52, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v55, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v56, types: [java.util.ArrayList] */
    public h(Context context) throws JSONException {
        ?? arrayList;
        ?? arrayList2;
        ?? arrayList3;
        Bitmap.CompressFormat compressFormat;
        ArrayList arrayList4;
        com.microsoft.clarity.models.project.g gVar;
        com.microsoft.clarity.models.project.g gVar2;
        context.getClass();
        int i = 0;
        SharedPreferences sharedPreferences = context.getSharedPreferences("CLARITY_SHARED_PREFERENCES", 0);
        sharedPreferences.getClass();
        this.a = sharedPreferences;
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("CLARITY_SHARED_PREFERENCES", 0);
        sharedPreferences2.getClass();
        if (!sharedPreferences2.getBoolean("CLARITY_CONFIG_FETCHED", false)) {
            l1.a("Dynamic config has not been fetched yet!");
            throw null;
        }
        String string = sharedPreferences.getString("MASKING_MODE", "Strict");
        this.b = k.valueOf(string != null ? string : "Strict");
        Set<String> set = i0.a;
        Set<String> stringSet = sharedPreferences.getStringSet("MASKED_WEB_ELEMENTS_LIST", set);
        this.c = stringSet == null ? set : stringSet;
        Set<String> stringSet2 = sharedPreferences.getStringSet("UNMASKED_WEB_ELEMENTS_LIST", set);
        this.d = stringSet2 == null ? set : stringSet2;
        Set<String> stringSet3 = sharedPreferences.getStringSet("MASKED_NATIVE_LIST", set);
        stringSet3 = stringSet3 == null ? set : stringSet3;
        this.e = stringSet3;
        Set<String> stringSet4 = sharedPreferences.getStringSet("UNMASKED_NATIVE_LIST", set);
        this.f = stringSet4 != null ? stringSet4 : set;
        this.g = sharedPreferences.getInt("IMAGE_COMPRESSION_FORMAT", com.microsoft.clarity.models.project.b.Unknown.a());
        this.h = sharedPreferences.getInt("IMAGE_COMPRESSION_QUALITY", 0);
        this.i = sharedPreferences.getBoolean("LEAN_MODE_ACTIVATED", false);
        this.j = sharedPreferences.getBoolean("CLARITY_ACTIVATED", false);
        String string2 = sharedPreferences.getString("INGEST_URL", "https://www.clarity.ms/eus2/");
        this.k = string2 != null ? string2 : "https://www.clarity.ms/eus2/";
        this.l = sharedPreferences.getString("REPORT_URL", null);
        ArrayList<String> arrayList5 = new ArrayList();
        for (Object obj : stringSet3) {
            String str = (String) obj;
            str.getClass();
            if (w.x(str, ".", false)) {
                arrayList5.add(obj);
            }
        }
        ArrayList arrayList6 = new ArrayList(x.o(arrayList5, 10));
        for (String str2 : arrayList5) {
            str2.getClass();
            arrayList6.add(z.r0(1, str2));
        }
        this.m = e0.y0(arrayList6);
        Set set2 = this.f;
        ArrayList<String> arrayList7 = new ArrayList();
        for (Object obj2 : set2) {
            String str3 = (String) obj2;
            str3.getClass();
            if (w.x(str3, ".", false)) {
                arrayList7.add(obj2);
            }
        }
        ArrayList arrayList8 = new ArrayList(x.o(arrayList7, 10));
        for (String str4 : arrayList7) {
            str4.getClass();
            arrayList8.add(z.r0(1, str4));
        }
        this.n = e0.y0(arrayList8);
        Set set3 = this.e;
        ArrayList<String> arrayList9 = new ArrayList();
        for (Object obj3 : set3) {
            String str5 = (String) obj3;
            str5.getClass();
            if (w.x(str5, "&", false)) {
                arrayList9.add(obj3);
            }
        }
        ArrayList arrayList10 = new ArrayList(x.o(arrayList9, 10));
        for (String str6 : arrayList9) {
            str6.getClass();
            arrayList10.add(z.r0(1, str6));
        }
        this.o = e0.y0(arrayList10);
        Set set4 = this.f;
        ArrayList<String> arrayList11 = new ArrayList();
        for (Object obj4 : set4) {
            String str7 = (String) obj4;
            str7.getClass();
            if (w.x(str7, "&", false)) {
                arrayList11.add(obj4);
            }
        }
        ArrayList arrayList12 = new ArrayList(x.o(arrayList11, 10));
        for (String str8 : arrayList11) {
            str8.getClass();
            arrayList12.add(z.r0(1, str8));
        }
        this.p = e0.y0(arrayList12);
        Set set5 = this.e;
        ArrayList<String> arrayList13 = new ArrayList();
        for (Object obj5 : set5) {
            String str9 = (String) obj5;
            str9.getClass();
            if (w.x(str9, "*", false)) {
                arrayList13.add(obj5);
            }
        }
        ArrayList arrayList14 = new ArrayList(x.o(arrayList13, 10));
        for (String str10 : arrayList13) {
            str10.getClass();
            arrayList14.add(z.r0(1, str10));
        }
        this.q = e0.y0(arrayList14);
        Set set6 = this.f;
        ArrayList<String> arrayList15 = new ArrayList();
        for (Object obj6 : set6) {
            String str11 = (String) obj6;
            str11.getClass();
            if (w.x(str11, "*", false)) {
                arrayList15.add(obj6);
            }
        }
        ArrayList arrayList16 = new ArrayList(x.o(arrayList15, 10));
        for (String str12 : arrayList15) {
            str12.getClass();
            arrayList16.add(z.r0(1, str12));
        }
        this.r = e0.y0(arrayList16);
        Set set7 = this.e;
        ArrayList<String> arrayList17 = new ArrayList();
        for (Object obj7 : set7) {
            String str13 = (String) obj7;
            str13.getClass();
            if (w.x(str13, "#", false)) {
                arrayList17.add(obj7);
            }
        }
        ArrayList arrayList18 = new ArrayList(x.o(arrayList17, 10));
        for (String str14 : arrayList17) {
            str14.getClass();
            arrayList18.add(z.r0(1, str14));
        }
        this.s = e0.y0(arrayList18);
        Set set8 = this.f;
        ArrayList<String> arrayList19 = new ArrayList();
        for (Object obj8 : set8) {
            String str15 = (String) obj8;
            str15.getClass();
            if (w.x(str15, "#", false)) {
                arrayList19.add(obj8);
            }
        }
        ArrayList arrayList20 = new ArrayList(x.o(arrayList19, 10));
        for (String str16 : arrayList19) {
            str16.getClass();
            arrayList20.add(z.r0(1, str16));
        }
        this.t = e0.y0(arrayList20);
        Set set9 = this.s;
        ArrayList arrayList21 = new ArrayList(x.o(set9, 10));
        Iterator it = set9.iterator();
        while (it.hasNext()) {
            arrayList21.add(Integer.valueOf(context.getResources().getIdentifier((String) it.next(), "id", context.getPackageName())));
        }
        ArrayList arrayList22 = new ArrayList();
        for (Object obj9 : arrayList21) {
            if (((Number) obj9).intValue() != 0) {
                arrayList22.add(obj9);
            }
        }
        this.u = arrayList22;
        Set set10 = this.t;
        ArrayList arrayList23 = new ArrayList(x.o(set10, 10));
        Iterator it2 = set10.iterator();
        while (it2.hasNext()) {
            arrayList23.add(Integer.valueOf(context.getResources().getIdentifier((String) it2.next(), "id", context.getPackageName())));
        }
        ArrayList arrayList24 = new ArrayList();
        for (Object obj10 : arrayList23) {
            if (((Number) obj10).intValue() != 0) {
                arrayList24.add(obj10);
            }
        }
        this.v = arrayList24;
        this.w = this.a.getBoolean("NETWORK_ALLOW_METERED", false);
        this.x = this.a.contains("NETWORK_MAX_DAILY_DATA_VOLUME_MB") ? Long.valueOf(this.a.getLong("NETWORK_MAX_DAILY_DATA_VOLUME_MB", 0L)) : null;
        this.y = this.a.getBoolean("LOW_END_DEVICES_DISABLE_RECORDINGS", false);
        this.z = this.a.getBoolean("WEBVIEW_CAPTURE_DISABLED", false);
        boolean zContains = this.a.contains("WEBVIEW_CAPTURE_ALLOWED_URLS");
        List list = g0.a;
        if (zContains) {
            String string3 = this.a.getString("WEBVIEW_CAPTURE_ALLOWED_URLS", null);
            if (string3 == null) {
                arrayList = new ArrayList();
            } else {
                JSONArray jSONArray = new JSONArray(string3);
                arrayList = new ArrayList();
                int length = jSONArray.length();
                int i2 = 0;
                while (i2 < length) {
                    String string4 = jSONArray.getJSONObject(i2).toString();
                    string4.getClass();
                    JSONObject jSONObject = new JSONObject(string4);
                    String string5 = jSONObject.getString("url");
                    string5.getClass();
                    com.microsoft.clarity.models.project.f fVar = com.microsoft.clarity.models.project.g.Companion;
                    int i3 = jSONObject.getInt("pattern");
                    fVar.getClass();
                    com.microsoft.clarity.models.project.g[] gVarArrValues = com.microsoft.clarity.models.project.g.values();
                    int length2 = gVarArrValues.length;
                    int i4 = i;
                    while (true) {
                        if (i4 >= length2) {
                            gVar2 = null;
                            break;
                        }
                        gVar2 = gVarArrValues[i4];
                        if (gVar2.a() == i3) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                    if (gVar2 == null) {
                        gVar2 = com.microsoft.clarity.models.project.g.Unknown;
                    }
                    arrayList.add(new com.microsoft.clarity.models.project.e(string5, gVar2));
                    i2++;
                    i = 0;
                }
            }
        } else {
            arrayList = list;
        }
        this.A = arrayList;
        if (this.a.contains("WEBVIEW_CAPTURE_DISALLOWED_URLS")) {
            String string6 = this.a.getString("WEBVIEW_CAPTURE_DISALLOWED_URLS", null);
            if (string6 == null) {
                arrayList2 = new ArrayList();
            } else {
                JSONArray jSONArray2 = new JSONArray(string6);
                arrayList2 = new ArrayList();
                int length3 = jSONArray2.length();
                for (int i5 = 0; i5 < length3; i5++) {
                    String string7 = jSONArray2.getJSONObject(i5).toString();
                    string7.getClass();
                    JSONObject jSONObject2 = new JSONObject(string7);
                    String string8 = jSONObject2.getString("url");
                    string8.getClass();
                    com.microsoft.clarity.models.project.f fVar2 = com.microsoft.clarity.models.project.g.Companion;
                    int i6 = jSONObject2.getInt("pattern");
                    fVar2.getClass();
                    com.microsoft.clarity.models.project.g[] gVarArrValues2 = com.microsoft.clarity.models.project.g.values();
                    int length4 = gVarArrValues2.length;
                    int i7 = 0;
                    while (true) {
                        if (i7 >= length4) {
                            gVar = null;
                            break;
                        }
                        gVar = gVarArrValues2[i7];
                        if (gVar.a() == i6) {
                            break;
                        } else {
                            i7++;
                        }
                    }
                    if (gVar == null) {
                        gVar = com.microsoft.clarity.models.project.g.Unknown;
                    }
                    arrayList2.add(new com.microsoft.clarity.models.project.e(string8, gVar));
                }
            }
        } else {
            arrayList2 = list;
        }
        this.B = arrayList2;
        if (this.a.contains("SCREEN_CAPTURE_ALLOWED_SCREENS")) {
            String string9 = this.a.getString("SCREEN_CAPTURE_ALLOWED_SCREENS", null);
            if (string9 == null) {
                arrayList3 = new ArrayList();
            } else {
                JSONArray jSONArray3 = new JSONArray(string9);
                arrayList3 = new ArrayList();
                int length5 = jSONArray3.length();
                for (int i8 = 0; i8 < length5; i8++) {
                    String string10 = jSONArray3.getJSONObject(i8).toString();
                    string10.getClass();
                    String string11 = new JSONObject(string10).getString("screenName");
                    string11.getClass();
                    arrayList3.add(new com.microsoft.clarity.models.project.c(string11));
                }
            }
        } else {
            arrayList3 = list;
        }
        this.C = arrayList3;
        if (this.a.contains("SCREEN_CAPTURE_DISALLOWED_SCREENS")) {
            String string12 = this.a.getString("SCREEN_CAPTURE_DISALLOWED_SCREENS", null);
            if (string12 == null) {
                arrayList4 = new ArrayList();
            } else {
                JSONArray jSONArray4 = new JSONArray(string12);
                arrayList4 = new ArrayList();
                int length6 = jSONArray4.length();
                for (int i9 = 0; i9 < length6; i9++) {
                    String string13 = jSONArray4.getJSONObject(i9).toString();
                    string13.getClass();
                    String string14 = new JSONObject(string13).getString("screenName");
                    string14.getClass();
                    arrayList4.add(new com.microsoft.clarity.models.project.c(string14));
                }
            }
            list = arrayList4;
        }
        this.D = list;
        int i10 = this.g;
        if (i10 == com.microsoft.clarity.models.project.b.Unknown.a() || i10 == com.microsoft.clarity.models.project.b.PNG.a()) {
            compressFormat = Bitmap.CompressFormat.PNG;
        } else {
            if (i10 != com.microsoft.clarity.models.project.b.WEBP_LOSSY.a()) {
                com.google.gson.internal.b.n("Unexpected image compression format");
                throw null;
            }
            compressFormat = Build.VERSION.SDK_INT >= 30 ? Bitmap.CompressFormat.WEBP_LOSSY : Bitmap.CompressFormat.PNG;
        }
        this.E = compressFormat;
        int i11 = this.h;
        this.F = i11 <= 0 ? 100 : i11;
        this.G = this.a.getBoolean("DEFAULT_CONSENT_ADS", false);
        this.H = this.a.getBoolean("DEFAULT_CONSENT_ANALYTICS", true);
    }

    public final boolean a(Activity activity, boolean z) {
        if (z) {
            return true;
        }
        Set setM = t.M(new String[]{activity.getClass().getName(), k0.a(activity.getClass()).f()});
        List list = this.D;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (setM.contains(((com.microsoft.clarity.models.project.c) it.next()).a)) {
                    return false;
                }
            }
        }
        List list2 = this.C;
        if (list2.isEmpty()) {
            return true;
        }
        if (list2.isEmpty()) {
            return false;
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            if (setM.contains(((com.microsoft.clarity.models.project.c) it2.next()).a)) {
                return true;
            }
        }
        return false;
    }
}

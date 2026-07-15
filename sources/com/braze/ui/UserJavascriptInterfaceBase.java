package com.braze.ui;

import android.content.Context;
import android.webkit.JavascriptInterface;
import androidx.appcompat.app.s;
import androidx.camera.camera2.impl.r1;
import androidx.camera.camera2.pipe.g1;
import androidx.compose.material3.i1;
import androidx.navigation.o;
import androidx.work.impl.model.q;
import com.braze.Braze;
import com.braze.BrazeUser;
import com.braze.enums.Gender;
import com.braze.enums.Month;
import com.braze.enums.NotificationSubscriptionType;
import com.braze.support.BrazeLogger;
import com.braze.support.y;
import com.braze.triggers.managers.j;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.c0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.u;
import kotlin.text.v;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class UserJavascriptInterfaceBase {
    public static final Companion Companion = new Companion(null);
    private final Context context;

    public UserJavascriptInterfaceBase(Context context) {
        context.getClass();
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 addAlias$lambda$28(String str, String str2, BrazeUser brazeUser) {
        brazeUser.getClass();
        brazeUser.addAlias(str, str2);
        return c0.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 addToCustomAttributeArray$lambda$21(String str, String str2, BrazeUser brazeUser) {
        brazeUser.getClass();
        brazeUser.addToCustomAttributeArray(str, str2);
        return c0.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 addToSubscriptionGroup$lambda$29(String str, BrazeUser brazeUser) {
        brazeUser.getClass();
        brazeUser.addToSubscriptionGroup(str);
        return c0.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String incrementCustomUserAttribute$lambda$23(String str) {
        return s.s("Failed to parse incrementCustomUserAttribute increment value '", str, "'");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 incrementCustomUserAttribute$lambda$24(String str, Integer num, BrazeUser brazeUser) {
        brazeUser.getClass();
        brazeUser.incrementCustomUserAttribute(str, num.intValue());
        return c0.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String parseStringArrayFromJsonString$lambda$34() {
        return "Failed to parse custom attribute array";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 removeFromCustomAttributeArray$lambda$22(String str, String str2, BrazeUser brazeUser) {
        brazeUser.getClass();
        brazeUser.removeFromCustomAttributeArray(str, str2);
        return c0.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 removeFromSubscriptionGroup$lambda$30(String str, BrazeUser brazeUser) {
        brazeUser.getClass();
        brazeUser.removeFromSubscriptionGroup(str);
        return c0.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 setCountry$lambda$9(String str, BrazeUser brazeUser) {
        brazeUser.getClass();
        brazeUser.setCountry(str);
        return c0.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setCustomAttribute$lambda$31(String str, String str2) {
        return g1.r("Failed to parse custom attribute type for key: ", str, " and json string value: ", str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setCustomAttribute$lambda$32(String str, String str2) {
        return g1.r("Failed to parse custom attribute type for key: ", str, " and json string value: ", str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setCustomLocationAttribute$lambda$25(String str) {
        return s.s("Failed to parse setCustomLocationAttribute latitude value '", str, "'");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setCustomLocationAttribute$lambda$26(String str) {
        return s.s("Failed to parse setCustomLocationAttribute longitude value '", str, "'");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 setCustomLocationAttribute$lambda$27(String str, Double d, Double d2, BrazeUser brazeUser) {
        brazeUser.getClass();
        brazeUser.setLocationCustomAttribute(str, d.doubleValue(), d2.doubleValue());
        return c0.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setCustomUserAttributeArray$lambda$19(String str) {
        return s.r("Failed to set custom attribute array for key ", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 setCustomUserAttributeArray$lambda$20(String str, String[] strArr, BrazeUser brazeUser) {
        brazeUser.getClass();
        brazeUser.setCustomAttributeArray(str, strArr);
        return c0.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 setCustomUserAttributeJSON$lambda$18(UserJavascriptInterfaceBase userJavascriptInterfaceBase, String str, String str2, boolean z, BrazeUser brazeUser) {
        brazeUser.getClass();
        userJavascriptInterfaceBase.setCustomAttribute(brazeUser, str, str2, z);
        return c0.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setDateOfBirth$lambda$5(String str) {
        return s.s("Failed to parse setDateOfBirth year value '", str, "'");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setDateOfBirth$lambda$6(String str) {
        return s.r("Failed to parse setDateOfBirth month for value ", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setDateOfBirth$lambda$7(String str) {
        return s.s("Failed to parse setDateOfBirth day value '", str, "'");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 setDateOfBirth$lambda$8(Integer num, Month month, Integer num2, BrazeUser brazeUser) {
        brazeUser.getClass();
        brazeUser.setDateOfBirth(num.intValue(), month, num2.intValue());
        return c0.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 setEmail$lambda$2(String str, BrazeUser brazeUser) {
        brazeUser.getClass();
        brazeUser.setEmail(str);
        return c0.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setEmailNotificationSubscriptionType$lambda$12(String str) {
        return s.r("Failed to parse email subscription type in Braze HTML in-app message javascript interface with subscription ", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 setEmailNotificationSubscriptionType$lambda$13(NotificationSubscriptionType notificationSubscriptionType, BrazeUser brazeUser) {
        brazeUser.getClass();
        brazeUser.setEmailNotificationSubscriptionType(notificationSubscriptionType);
        return c0.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 setFirstName$lambda$0(String str, BrazeUser brazeUser) {
        brazeUser.getClass();
        brazeUser.setFirstName(str);
        return c0.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setGender$lambda$3(String str) {
        return s.r("Failed to parse gender in Braze HTML in-app message javascript interface with gender: ", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 setGender$lambda$4(Gender gender, BrazeUser brazeUser) {
        brazeUser.getClass();
        brazeUser.setGender(gender);
        return c0.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 setHomeCity$lambda$11(String str, BrazeUser brazeUser) {
        brazeUser.getClass();
        brazeUser.setHomeCity(str);
        return c0.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 setLanguage$lambda$10(String str, BrazeUser brazeUser) {
        brazeUser.getClass();
        brazeUser.setLanguage(str);
        return c0.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 setLastName$lambda$1(String str, BrazeUser brazeUser) {
        brazeUser.getClass();
        brazeUser.setLastName(str);
        return c0.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 setLineId$lambda$17(String str, BrazeUser brazeUser) {
        brazeUser.getClass();
        brazeUser.setLineId(str);
        return c0.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 setPhoneNumber$lambda$16(String str, BrazeUser brazeUser) {
        brazeUser.getClass();
        brazeUser.setPhoneNumber(str);
        return c0.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setPushNotificationSubscriptionType$lambda$14(String str) {
        return s.r("Failed to parse push subscription type in Braze HTML in-app message javascript interface with subscription: ", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 setPushNotificationSubscriptionType$lambda$15(NotificationSubscriptionType notificationSubscriptionType, BrazeUser brazeUser) {
        brazeUser.getClass();
        brazeUser.setPushNotificationSubscriptionType(notificationSubscriptionType);
        return c0.a;
    }

    @JavascriptInterface
    public final void addAlias(String str, String str2) {
        str.getClass();
        str2.getClass();
        Companion.runOnUser(Braze.Companion.getInstance(this.context), new i1(str, str2, 3));
    }

    @JavascriptInterface
    public final void addToCustomAttributeArray(String str, String str2) {
        str.getClass();
        str2.getClass();
        Companion.runOnUser(Braze.Companion.getInstance(this.context), new i1(str, str2, 2));
    }

    @JavascriptInterface
    public final void addToSubscriptionGroup(String str) {
        str.getClass();
        Companion.runOnUser(Braze.Companion.getInstance(this.context), new q(str, 3));
    }

    @JavascriptInterface
    public final void incrementCustomUserAttribute(String str, String str2) {
        str.getClass();
        str2.getClass();
        Integer numJ = v.j(10, str2);
        if (numJ == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, (Function0) new y(str2, 24), 6, (Object) null);
        } else {
            Companion.runOnUser(Braze.Companion.getInstance(this.context), new o(14, str, numJ));
        }
    }

    public final Month monthFromInt(String str) {
        int iIntValue;
        str.getClass();
        Integer numJ = v.j(10, str);
        if (numJ == null || (iIntValue = numJ.intValue()) < 1 || iIntValue > 12) {
            return null;
        }
        return Month.Companion.getMonth(iIntValue - 1);
    }

    public final Gender parseGender(String str) {
        str.getClass();
        Locale locale = Locale.US;
        locale.getClass();
        String lowerCase = str.toLowerCase(locale);
        lowerCase.getClass();
        Gender gender = Gender.MALE;
        if (lowerCase.equals(gender.forJsonPut())) {
            return gender;
        }
        Gender gender2 = Gender.FEMALE;
        if (lowerCase.equals(gender2.forJsonPut())) {
            return gender2;
        }
        Gender gender3 = Gender.OTHER;
        if (lowerCase.equals(gender3.forJsonPut())) {
            return gender3;
        }
        Gender gender4 = Gender.UNKNOWN;
        if (lowerCase.equals(gender4.forJsonPut())) {
            return gender4;
        }
        Gender gender5 = Gender.NOT_APPLICABLE;
        if (lowerCase.equals(gender5.forJsonPut())) {
            return gender5;
        }
        Gender gender6 = Gender.PREFER_NOT_TO_SAY;
        if (lowerCase.equals(gender6.forJsonPut())) {
            return gender6;
        }
        return null;
    }

    public final String[] parseStringArrayFromJsonString(String str) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            ArrayList arrayList = new ArrayList(length);
            for (int i = 0; i < length; i++) {
                arrayList.add(jSONArray.getString(i));
            }
            return (String[]) arrayList.toArray(new String[0]);
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, (Function0) new com.braze.triggers.utils.d(8), 4, (Object) null);
            return null;
        }
    }

    @JavascriptInterface
    public final void removeFromCustomAttributeArray(String str, String str2) {
        str.getClass();
        str2.getClass();
        Companion.runOnUser(Braze.Companion.getInstance(this.context), new i1(str, str2, 1));
    }

    @JavascriptInterface
    public final void removeFromSubscriptionGroup(String str) {
        str.getClass();
        Companion.runOnUser(Braze.Companion.getInstance(this.context), new q(str, 4));
    }

    @JavascriptInterface
    public final void setCountry(String str) {
        Companion.runOnUser(Braze.Companion.getInstance(this.context), new q(str, 5));
    }

    public final void setCustomAttribute(BrazeUser brazeUser, String str, String str2, boolean z) {
        brazeUser.getClass();
        str.getClass();
        str2.getClass();
        try {
            Object obj = new JSONObject(str2).get(AppMeasurementSdk.ConditionalUserProperty.VALUE);
            if (obj instanceof String) {
                brazeUser.setCustomUserAttribute(str, (String) obj);
                return;
            }
            if (obj instanceof Boolean) {
                brazeUser.setCustomUserAttribute(str, ((Boolean) obj).booleanValue());
                return;
            }
            if (obj instanceof Integer) {
                brazeUser.setCustomUserAttribute(str, ((Number) obj).intValue());
                return;
            }
            if (obj instanceof Double) {
                brazeUser.setCustomUserAttribute(str, ((Number) obj).doubleValue());
            } else if (obj instanceof JSONObject) {
                brazeUser.setCustomUserAttribute(str, (JSONObject) obj, z);
            } else {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, (Function0) new j(str, str2, 5), 6, (Object) null);
            }
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, (Function0) new j(str, str2, 6), 4, (Object) null);
        }
    }

    @JavascriptInterface
    public final void setCustomLocationAttribute(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        Double dG = u.g(str2);
        if (dG == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, (Function0) new y(str2, 22), 6, (Object) null);
            return;
        }
        Double dG2 = u.g(str3);
        if (dG2 == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, (Function0) new y(str3, 23), 6, (Object) null);
        } else {
            Companion.runOnUser(Braze.Companion.getInstance(this.context), new b(str, dG, dG2, 1));
        }
    }

    @JavascriptInterface
    public final void setCustomUserAttributeArray(String str, String str2) {
        str.getClass();
        String[] stringArrayFromJsonString = parseStringArrayFromJsonString(str2);
        if (stringArrayFromJsonString == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, (Function0) new y(str, 26), 6, (Object) null);
        } else {
            Companion.runOnUser(Braze.Companion.getInstance(this.context), new o(15, str, stringArrayFromJsonString));
        }
    }

    @JavascriptInterface
    public final void setCustomUserAttributeJSON(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        Companion.runOnUser(Braze.Companion.getInstance(this.context), new r1(this, str, str2, z, 4));
    }

    @JavascriptInterface
    public final void setDateOfBirth(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        Integer numJ = v.j(10, str);
        if (numJ == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, (Function0) new y(str, 28), 6, (Object) null);
            return;
        }
        Month monthMonthFromInt = monthFromInt(str2);
        if (monthMonthFromInt == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, (Function0) new y(str2, 29), 6, (Object) null);
            return;
        }
        Integer numJ2 = v.j(10, str3);
        if (numJ2 == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, (Function0) new y(str3, 21), 6, (Object) null);
        } else {
            Companion.runOnUser(Braze.Companion.getInstance(this.context), new b(numJ, monthMonthFromInt, numJ2));
        }
    }

    @JavascriptInterface
    public final void setEmail(String str) {
        Companion.runOnUser(Braze.Companion.getInstance(this.context), new q(str, 9));
    }

    @JavascriptInterface
    public final void setEmailNotificationSubscriptionType(String str) {
        str.getClass();
        NotificationSubscriptionType notificationSubscriptionTypeSubscriptionTypeFromJavascriptString = subscriptionTypeFromJavascriptString(str);
        if (notificationSubscriptionTypeSubscriptionTypeFromJavascriptString == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, (Function0) new y(str, 20), 6, (Object) null);
        } else {
            Companion.runOnUser(Braze.Companion.getInstance(this.context), new c(notificationSubscriptionTypeSubscriptionTypeFromJavascriptString, 0));
        }
    }

    @JavascriptInterface
    public final void setFirstName(String str) {
        Companion.runOnUser(Braze.Companion.getInstance(this.context), new q(str, 6));
    }

    @JavascriptInterface
    public final void setGender(String str) {
        str.getClass();
        Gender gender = parseGender(str);
        if (gender == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, (Function0) new y(str, 25), 6, (Object) null);
        } else {
            Companion.runOnUser(Braze.Companion.getInstance(this.context), new d(gender, 0));
        }
    }

    @JavascriptInterface
    public final void setHomeCity(String str) {
        Companion.runOnUser(Braze.Companion.getInstance(this.context), new q(str, 7));
    }

    @JavascriptInterface
    public final void setLanguage(String str) {
        Companion.runOnUser(Braze.Companion.getInstance(this.context), new q(str, 2));
    }

    @JavascriptInterface
    public final void setLastName(String str) {
        Companion.runOnUser(Braze.Companion.getInstance(this.context), new q(str, 11));
    }

    @JavascriptInterface
    public final void setLineId(String str) {
        Companion.runOnUser(Braze.Companion.getInstance(this.context), new q(str, 10));
    }

    @JavascriptInterface
    public final void setPhoneNumber(String str) {
        Companion.runOnUser(Braze.Companion.getInstance(this.context), new q(str, 8));
    }

    @JavascriptInterface
    public final void setPushNotificationSubscriptionType(String str) {
        str.getClass();
        NotificationSubscriptionType notificationSubscriptionTypeSubscriptionTypeFromJavascriptString = subscriptionTypeFromJavascriptString(str);
        if (notificationSubscriptionTypeSubscriptionTypeFromJavascriptString == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, (Function0) new y(str, 27), 6, (Object) null);
        } else {
            Companion.runOnUser(Braze.Companion.getInstance(this.context), new c(notificationSubscriptionTypeSubscriptionTypeFromJavascriptString, 1));
        }
    }

    public final NotificationSubscriptionType subscriptionTypeFromJavascriptString(String str) {
        return NotificationSubscriptionType.Companion.fromValue(str);
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void runOnUser(Braze braze, Function1 function1) {
            braze.getCurrentUser(new com.amazon.aps.ads.activity.a(function1, 3));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void runOnUser$lambda$0(Function1 function1, BrazeUser brazeUser) {
            brazeUser.getClass();
            function1.invoke(brazeUser);
        }

        private Companion() {
        }
    }
}

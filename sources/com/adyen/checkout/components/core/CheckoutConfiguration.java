package com.adyen.checkout.components.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.checkout.core.Environment;
import com.adyen.checkout.core.exception.CheckoutException;
import java.util.IllformedLocaleException;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class CheckoutConfiguration implements com.adyen.checkout.components.core.internal.Configuration {
    public static final i CREATOR = new i();
    public final Environment a;
    public final String b;
    public final Locale c;
    public final Amount d;
    public final AnalyticsConfiguration e;
    public final Boolean f;
    public final LinkedHashMap g;

    public CheckoutConfiguration(Environment environment, String str, Locale locale, Amount amount, AnalyticsConfiguration analyticsConfiguration, Boolean bool, Function1 function1) {
        environment.getClass();
        str.getClass();
        function1.getClass();
        this.a = environment;
        this.b = str;
        this.c = locale;
        this.d = amount;
        this.e = analyticsConfiguration;
        this.f = bool;
        this.g = new LinkedHashMap();
        function1.invoke(this);
        if (locale != null) {
            try {
                new Locale.Builder().setLocale(locale).build();
            } catch (IllformedLocaleException unused) {
                throw new CheckoutException("Invalid shopper locale: " + locale + ".", null);
            }
        }
    }

    public final com.adyen.checkout.components.core.internal.Configuration a(String str) {
        str.getClass();
        Object obj = this.g.get(str);
        if (obj instanceof com.adyen.checkout.components.core.internal.Configuration) {
            return (com.adyen.checkout.components.core.internal.Configuration) obj;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 1;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeSerializable(this.c);
        parcel.writeParcelable(this.a, i);
        parcel.writeString(this.b);
        parcel.writeParcelable(this.d, i);
        parcel.writeParcelable(this.e, i);
        parcel.writeValue(this.f);
        LinkedHashMap linkedHashMap = this.g;
        parcel.writeInt(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            parcel.writeString((String) entry.getKey());
            parcel.writeSerializable(entry.getValue().getClass());
            parcel.writeParcelable((Parcelable) entry.getValue(), i);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CheckoutConfiguration(Environment environment, String str, Locale locale, Function1 function1) {
        this(environment, str, locale, null, null, null, function1);
        environment.getClass();
        str.getClass();
    }
}

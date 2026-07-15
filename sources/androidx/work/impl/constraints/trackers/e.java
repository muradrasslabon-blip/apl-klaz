package androidx.work.impl.constraints.trackers;

import android.content.Context;
import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.components.core.internal.Configuration;
import com.adyen.checkout.components.core.k;
import com.adyen.checkout.core.Environment;
import com.adyen.checkout.core.exception.CheckoutException;
import java.util.IllformedLocaleException;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.collections.e0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public Object a;
    public final Object b;
    public final Object c;
    public Object d;
    public Object e;

    public e(String str, int i, Environment environment) {
        boolean zMatches;
        environment.getClass();
        str.getClass();
        this.a = null;
        this.b = environment;
        this.c = str;
        Pattern pattern = com.adyen.checkout.components.core.internal.util.e.a;
        if (environment.equals(Environment.c)) {
            zMatches = com.adyen.checkout.components.core.internal.util.e.a.matcher(str).matches();
        } else {
            zMatches = environment.equals(Environment.h) ? true : environment.equals(Environment.f) ? true : environment.equals(Environment.d) ? true : environment.equals(Environment.g) ? true : environment.equals(Environment.i) ? true : environment.equals(Environment.e) ? com.adyen.checkout.components.core.internal.util.e.b.matcher(str).matches() : false;
        }
        if (!zMatches) {
            throw new CheckoutException("Client key is not valid.", null);
        }
    }

    public Configuration a() {
        Locale locale = (Locale) this.a;
        if (locale != null) {
            try {
                new Locale.Builder().setLocale(locale).build();
            } catch (IllformedLocaleException unused) {
                throw new CheckoutException("Invalid shopper locale: " + ((Locale) this.a) + ".", null);
            }
        }
        return b();
    }

    public abstract Configuration b();

    public abstract Object c();

    public void d(Amount amount) {
        amount.getClass();
        com.adyen.checkout.components.core.j jVar = k.Companion;
        String currency = amount.getCurrency();
        jVar.getClass();
        if (!com.adyen.checkout.components.core.j.b(currency)) {
            throw new CheckoutException("Currency code is not valid.", null);
        }
        if (amount.getValue() < 0) {
            throw new CheckoutException("Value cannot be less than 0.", null);
        }
        this.e = amount;
    }

    public void e(Object obj) {
        synchronized (this.c) {
            Object obj2 = this.d;
            if (obj2 == null || !obj2.equals(obj)) {
                this.d = obj;
                ((androidx.work.impl.utils.taskexecutor.b) this.a).d.execute(new androidx.work.impl.d(2, e0.t0((LinkedHashSet) this.e), this));
            }
        }
    }

    public abstract void f();

    public abstract void g();

    public e(Context context, androidx.work.impl.utils.taskexecutor.b bVar) {
        this.a = bVar;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        this.b = applicationContext;
        this.c = new Object();
        this.e = new LinkedHashSet();
    }
}

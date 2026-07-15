package com.adyen.checkout.card.internal.util;

import android.content.Context;
import com.adyen.checkout.card.internal.ui.model.m;
import com.adyen.checkout.card.internal.ui.model.p;
import com.adyen.checkout.card.internal.ui.view.r;
import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.components.core.j;
import com.adyen.checkout.components.core.k;
import com.ebay.kleinanzeigen.R;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Currency;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.g0;
import kotlin.collections.x;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    public static String a(Context context, r rVar) {
        String string;
        context.getClass();
        m mVar = rVar != null ? rVar.b : null;
        int i = mVar == null ? -1 : g.a[mVar.ordinal()];
        if (i == 1) {
            String string2 = context.getString(R.string.checkout_card_installments_option_one_time);
            string2.getClass();
            return string2;
        }
        if (i == 2) {
            String string3 = context.getString(R.string.checkout_card_installments_option_revolving);
            string3.getClass();
            return string3;
        }
        if (i != 3) {
            return "";
        }
        Integer num = rVar.a;
        Locale locale = rVar.d;
        int iIntValue = num != null ? num.intValue() : 1;
        Amount amount = rVar.c;
        Amount amountCopy$default = amount != null ? Amount.copy$default(amount, null, amount.getValue() / ((long) iIntValue), 1, null) : null;
        locale.getClass();
        String str = NumberFormat.getInstance(locale).format(Integer.valueOf(iIntValue));
        str.getClass();
        if (!rVar.e || amountCopy$default == null) {
            string = context.getString(R.string.checkout_card_installments_option_regular, str);
        } else {
            String currency = amountCopy$default.getCurrency();
            j jVar = k.Companion;
            String str2 = currency != null ? currency : "";
            jVar.getClass();
            k kVarA = j.a(str2);
            Currency currency2 = Currency.getInstance(currency);
            NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(locale);
            currencyInstance.setCurrency(currency2);
            currencyInstance.setMinimumFractionDigits(kVarA.b());
            currencyInstance.setMaximumFractionDigits(kVarA.b());
            String str3 = currencyInstance.format(BigDecimal.valueOf(amountCopy$default.getValue(), kVarA.b()));
            str3.getClass();
            string = context.getString(R.string.checkout_card_installments_option_regular_with_price, str, str3);
        }
        string.getClass();
        return string;
    }

    public static List b(p pVar, Amount amount, Locale locale, boolean z) {
        if (pVar == null) {
            return g0.a;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new r(null, m.ONE_TIME, amount, locale, z));
        if (pVar.a()) {
            arrayList.add(new r(1, m.REVOLVING, amount, locale, z));
        }
        List listB = pVar.b();
        ArrayList arrayList2 = new ArrayList(x.o(listB, 10));
        Iterator it = listB.iterator();
        while (it.hasNext()) {
            arrayList2.add(new r(Integer.valueOf(((Number) it.next()).intValue()), m.REGULAR, amount, locale, z));
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }
}

package ebk.ui.verification.screens.phone_number_entry;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import com.braze.models.r;
import com.ebay.kleinanzeigen.R;
import ebk.data.entities.models.verification.f;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends ArrayAdapter {
    public int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, List list) {
        super(context, R.layout.ka_drop_down_sms_verification_country_code, list.toArray(new ebk.ui.verification.entities.a[0]));
        list.getClass();
        this.a = -1;
    }

    public static String a(String str) {
        if (str.length() != 2) {
            return str;
        }
        Locale locale = Locale.getDefault();
        locale.getClass();
        String upperCase = str.toUpperCase(locale);
        upperCase.getClass();
        int iCodePointAt = Character.codePointAt(upperCase, 0) - (-127397);
        int iCodePointAt2 = Character.codePointAt(upperCase, 1) - (-127397);
        if (!Character.isLetter(upperCase.charAt(0)) || !Character.isLetter(upperCase.charAt(1))) {
            return str;
        }
        char[] chars = Character.toChars(iCodePointAt);
        chars.getClass();
        String str2 = new String(chars);
        char[] chars2 = Character.toChars(iCodePointAt2);
        chars2.getClass();
        return str2.concat(new String(chars2));
    }

    @Override // android.widget.ArrayAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public final View getDropDownView(int i, View view, ViewGroup viewGroup) {
        viewGroup.getClass();
        String str = null;
        TextView textView = view instanceof TextView ? (TextView) view : null;
        if (textView == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.ka_drop_down_sms_verification_country_code_selector, (ViewGroup) null, false);
            if (viewInflate == null) {
                r.c("rootView");
                return null;
            }
            textView = (TextView) viewInflate;
        }
        ebk.ui.verification.entities.a aVar = (ebk.ui.verification.entities.a) getItem(i);
        if (aVar != null) {
            f fVar = aVar.b;
            str = a(fVar.b) + "  " + aVar.a + "  +" + fVar.a;
        }
        if (str == null) {
            str = "";
        }
        textView.setText(str);
        textView.setBackgroundColor(textView.getContext().getColor(i == this.a ? R.color.kds_sema_color_primary_container : R.color.kds_sema_color_background));
        return textView;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        String str;
        viewGroup.getClass();
        TextView textView = view instanceof TextView ? (TextView) view : null;
        if (textView == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.ka_drop_down_sms_verification_country_code, (ViewGroup) null, false);
            if (viewInflate == null) {
                r.c("rootView");
                return null;
            }
            textView = (TextView) viewInflate;
        }
        ebk.ui.verification.entities.a aVar = (ebk.ui.verification.entities.a) getItem(i);
        if (aVar != null) {
            f fVar = aVar.b;
            str = a(fVar.b) + "  +" + fVar.a;
        } else {
            str = "";
        }
        textView.setText(str);
        return textView;
    }
}

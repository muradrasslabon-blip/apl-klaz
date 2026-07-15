package ebk.ui.custom_views.fields.listener;

import android.text.Editable;
import android.text.Spanned;
import android.text.method.DigitsKeyListener;
import android.widget.EditText;
import kotlin.jvm.internal.n;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends DigitsKeyListener {
    public final EditText a;
    public final int c;
    public final int b = 8;
    public final char[] d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '.'};

    public a(EditText editText, int i) {
        this.a = editText;
        this.c = i;
    }

    @Override // android.text.method.DigitsKeyListener, android.text.method.NumberKeyListener, android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        charSequence.getClass();
        spanned.getClass();
        Editable text = this.a.getText();
        StringBuilder sb = new StringBuilder();
        sb.append((Object) text);
        sb.append((Object) charSequence);
        String string = sb.toString();
        if (n.d(String.valueOf('.'), string)) {
            return "0.";
        }
        if ("0".equals(string)) {
            return "";
        }
        if (x.G(string, '.', 0, 6) == -1) {
            if (string.length() > this.b) {
                return "";
            }
        } else {
            if (x.z(string, ',') && x.z(charSequence, '.')) {
                return "";
            }
            String strSubstring = string.substring(x.G(string, '.', 0, 6) + 1);
            x.z(strSubstring, '.');
            if ((x.z(strSubstring, '.') && x.z(charSequence, '.')) || strSubstring.length() > this.c) {
                return "";
            }
        }
        return super.filter(charSequence, i, i2, spanned, i3, i4);
    }

    @Override // android.text.method.DigitsKeyListener, android.text.method.NumberKeyListener
    public final char[] getAcceptedChars() {
        return this.d;
    }

    @Override // android.text.method.DigitsKeyListener, android.text.method.KeyListener
    public final int getInputType() {
        return 8194;
    }
}

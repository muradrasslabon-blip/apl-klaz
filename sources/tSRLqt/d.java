package tSRLqt;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import java.util.Observable;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends Observable implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public static int b = 6170;
    public static String c = j1.a("de{jEvHLD\tAI\u000e]^D`U]{i^U\u0013|V[BM\u001d_SSOg[\u0014Drfd}");
    public final String a = d.class.getSimpleName();

    public static boolean a(View view) {
        int i;
        if (!(view instanceof EditText)) {
            return false;
        }
        EditText editText = (EditText) view;
        int inputType = editText.getInputType();
        if ((b ^ 6170) != 0) {
            while (true) {
                int i2 = b;
                int i3 = i2 + 26;
                if (i3 != 54) {
                    if (i3 == 148) {
                        b = (i2 * 58) ^ 4509;
                        break;
                    }
                } else {
                    break;
                }
            }
            while (true) {
                b = (b ^ 2230) >> 12;
            }
        } else {
            if ((inputType & 129) == 129) {
                return false;
            }
            int inputType2 = editText.getInputType() & 18;
            if ((b ^ 6170) == 0) {
                return (inputType2 == 18 || (editText.getInputType() & 145) == 145 || (editText.getInputType() & 225) == 225) ? false : true;
            }
            do {
                i = b;
            } while (i + 39 != 33);
            while (true) {
                b = (b >> 28) + i;
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        try {
            if (a(view)) {
                EditText editText = (EditText) view;
                if (editText.getText() == null) {
                    return;
                }
                String strTrim = editText.getText().toString().trim();
                if (!strTrim.isEmpty()) {
                    int i = 0;
                    int i2 = 0;
                    int i3 = 0;
                    for (char c2 : strTrim.toCharArray()) {
                        if (Character.isLetter(c2)) {
                            i2++;
                        } else if (Character.isDigit(c2)) {
                            i3++;
                        } else if (!Character.isWhitespace(c2)) {
                            i++;
                        }
                    }
                    setChanged();
                    int id = editText.getId();
                    String str = f.a;
                    notifyObservers(new w0(f.d(String.valueOf(id)), strTrim.length(), i, i2, i3, f.b(editText)));
                }
            }
            if (view2 instanceof EditText) {
                setChanged();
                long jUptimeMillis = SystemClock.uptimeMillis();
                int id2 = view2.getId();
                String str2 = f.a;
                notifyObservers(new g(jUptimeMillis, "1", f.d(String.valueOf(id2)), -1, f.b((EditText) view2)));
            }
            if (view instanceof EditText) {
                setChanged();
                long jUptimeMillis2 = SystemClock.uptimeMillis();
                int id3 = view.getId();
                String str3 = f.a;
                notifyObservers(new g(jUptimeMillis2, "3", f.d(String.valueOf(id3)), -1, f.b((EditText) view)));
            }
        } catch (Exception e) {
            IeltIF.a.e(this.a, c, e);
        }
    }
}

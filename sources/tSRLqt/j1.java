package tSRLqt;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;
import java.util.Observable;

/* JADX INFO: loaded from: classes4.dex */
public final class j1 extends Observable implements TextWatcher {
    public static char[] g;
    public final int a;
    public final Context b;
    public final boolean c;
    public boolean d = false;
    public boolean e = false;
    public final String f;

    public j1(Context context, int i, String str, boolean z) {
        this.b = context;
        this.a = i;
        this.f = str;
        this.c = z;
    }

    public static /* synthetic */ String a(String str) {
        if (g == null) {
            g = new char[32767];
            int iA = 3;
            for (int i = 0; i < 32767; i++) {
                iA = androidx.camera.camera2.adapter.b0.A(iA, iA ^ i, 90, 63);
                g[i] = (char) iA;
            }
        }
        char[] cArr = new char[str.length()];
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < str.length(); i2++) {
            cArr[i2] = (char) (cArr[i2] + ((char) (charArray[i2] ^ g[i2])));
        }
        return new String(cArr);
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        int i4;
        ClipData primaryClip;
        try {
            this.d = false;
            this.e = false;
            String string = "";
            if (i3 > 0 && i >= 0) {
                try {
                    if (i < charSequence.length()) {
                        string = charSequence.subSequence(i, Math.min(i + i3, charSequence.length())).toString();
                    }
                } catch (Exception unused) {
                }
            }
            int i5 = 1;
            if (i3 > 1) {
                ClipboardManager clipboardManager = (ClipboardManager) this.b.getSystemService(a("Bqq\u007fWm@QN"));
                CharSequence text = (clipboardManager == null || !clipboardManager.hasPrimaryClip() || (primaryClip = clipboardManager.getPrimaryClip()) == null || primaryClip.getItemCount() <= 0) ? null : primaryClip.getItemAt(0).getText();
                if (text == null || !string.equals(text.toString())) {
                    this.e = true;
                } else {
                    this.d = true;
                }
                i4 = -1;
            } else {
                i4 = (i3 == 1 && " ".equals(string)) ? 3 : i2 >= 1 ? 4 : (i3 == 1 && string.length() > 0 && Character.isUpperCase(string.charAt(0))) ? 5 : 0;
            }
            if (!this.d) {
                i5 = i4;
            }
            if (this.e) {
                i5 = 2;
            }
            int i6 = this.c ? 0 : i5;
            setChanged();
            notifyObservers(new g(SystemClock.uptimeMillis(), "2", this.a, i6, this.f));
            charSequence.length();
        } catch (Exception unused2) {
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}

package ebk.ui.auth.authentication;

import android.text.InputFilter;
import android.text.Spanned;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements InputFilter {
    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        charSequence.getClass();
        spanned.getClass();
        CharSequence charSequenceSubSequence = charSequence.subSequence(i, i2);
        StringBuilder sb = new StringBuilder();
        int length = charSequenceSubSequence.length();
        for (int i5 = 0; i5 < length; i5++) {
            char cCharAt = charSequenceSubSequence.charAt(i5);
            if (!io.ktor.utils.io.core.a.g(cCharAt) && cCharAt >= 0 && cCharAt < 128 && !Character.isISOControl(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        if (sb.toString().equals(charSequence.subSequence(i, i2).toString())) {
            return null;
        }
        return sb;
    }
}

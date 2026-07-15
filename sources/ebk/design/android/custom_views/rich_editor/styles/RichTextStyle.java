package ebk.design.android.custom_views.rich_editor.styles;

import android.text.Editable;
import android.text.TextWatcher;
import ebk.design.android.custom_views.rich_editor.RichStyleStatus;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public interface RichTextStyle extends TextWatcher {

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class DefaultImpls {
        @Deprecated
        public static void afterSetText(RichTextStyle richTextStyle) {
            RichTextStyle.super.afterSetText();
        }

        @Deprecated
        public static void afterTextChanged(RichTextStyle richTextStyle, Editable editable) {
            RichTextStyle.super.afterTextChanged(editable);
        }

        @Deprecated
        public static void beforeTextChanged(RichTextStyle richTextStyle, CharSequence charSequence, int i, int i2, int i3) {
            RichTextStyle.super.beforeTextChanged(charSequence, i, i2, i3);
        }

        @Deprecated
        public static void onTextChanged(RichTextStyle richTextStyle, CharSequence charSequence, int i, int i2, int i3) {
            RichTextStyle.super.onTextChanged(charSequence, i, i2, i3);
        }

        @Deprecated
        public static void onTextPasted(RichTextStyle richTextStyle) {
            RichTextStyle.super.onTextPasted();
        }

        @Deprecated
        public static void toggleState(RichTextStyle richTextStyle) {
            RichTextStyle.super.toggleState();
        }

        @Deprecated
        public static void updateActivationState(RichTextStyle richTextStyle, int i) {
            RichTextStyle.super.updateActivationState(i);
        }
    }

    RichStyleStatus getStatus();

    default void afterSetText() {
    }

    default void onTextPasted() {
    }

    default void toggleState() {
    }

    @Override // android.text.TextWatcher
    default void afterTextChanged(Editable editable) {
    }

    default void updateActivationState(int i) {
    }

    @Override // android.text.TextWatcher
    default void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    default void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}

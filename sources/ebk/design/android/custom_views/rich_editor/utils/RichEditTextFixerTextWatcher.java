package ebk.design.android.custom_views.rich_editor.utils;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class RichEditTextFixerTextWatcher implements TextWatcher {
    private int addingEnterPos;
    private int changeCount;
    private int changeEnd;
    private int changeStart;
    private int countCharsRemovedAfterEnter;
    private final EditText editText;
    private boolean isAddingEnter;
    private boolean isProcessGoingOn;
    private final TextWatcher textWatcher;

    public RichEditTextFixerTextWatcher(EditText editText, TextWatcher textWatcher) {
        editText.getClass();
        textWatcher.getClass();
        this.editText = editText;
        this.textWatcher = textWatcher;
        this.changeStart = -1;
        this.changeEnd = -1;
        this.changeCount = -1;
    }

    private final int getSelectionEnd() {
        return this.editText.getSelectionEnd();
    }

    private final int getSelectionStart() {
        return this.editText.getSelectionStart();
    }

    private final void preventRecursive(Function0 function0) {
        if (this.isProcessGoingOn) {
            return;
        }
        this.isProcessGoingOn = true;
        function0.invoke();
        this.isProcessGoingOn = false;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (this.isProcessGoingOn) {
            return;
        }
        this.isProcessGoingOn = true;
        if (!this.isAddingEnter) {
            this.textWatcher.afterTextChanged(editable);
        } else if (this.changeCount == this.countCharsRemovedAfterEnter && this.changeStart == this.addingEnterPos + 1) {
            this.isAddingEnter = false;
            this.textWatcher.afterTextChanged(editable);
        }
        this.isProcessGoingOn = false;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (this.isProcessGoingOn) {
            return;
        }
        this.isProcessGoingOn = true;
        this.changeStart = Math.min(i2, i3) + i;
        this.changeEnd = Math.max(i2, i3) + i;
        int i4 = i3 - i2;
        this.changeCount = i4;
        if (!this.isAddingEnter) {
            boolean z = i4 < 0 && getSelectionStart() == getSelectionEnd() && getSelectionStart() == this.changeStart;
            this.isAddingEnter = z;
            if (z) {
                this.countCharsRemovedAfterEnter = -this.changeCount;
                int i5 = this.changeStart;
                this.addingEnterPos = i5;
                this.textWatcher.beforeTextChanged(charSequence, i5, 0, 1);
            } else {
                this.textWatcher.beforeTextChanged(charSequence, i, i2, i3);
            }
        }
        this.isProcessGoingOn = false;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (this.isProcessGoingOn) {
            return;
        }
        this.isProcessGoingOn = true;
        this.textWatcher.onTextChanged(charSequence, i, i2, i3);
        this.isProcessGoingOn = false;
    }
}

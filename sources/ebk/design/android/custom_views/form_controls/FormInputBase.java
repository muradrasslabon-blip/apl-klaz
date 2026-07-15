package ebk.design.android.custom_views.form_controls;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.compose.ui.platform.coreshims.b;
import com.braze.ui.d;
import com.ebay.kleinanzeigen.R;
import com.google.android.gms.common.api.Api;
import com.google.android.material.textfield.TextInputLayout;
import com.google.maps.android.compose.e1;
import ebk.design.android.custom_views.form_controls.textwatchers.c;
import ebk.design.android.custom_views.form_controls.textwatchers.e;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import kotlin.collections.e0;
import kotlin.collections.l;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class FormInputBase extends TextInputLayout {
    public static final /* synthetic */ int W1 = 0;
    public final ColorStateList K1;
    public final ColorStateList L1;
    public final ColorStateList M1;
    public final ColorStateList N1;
    public final ColorStateList O1;
    public ebk.design.android.custom_views.form_controls.textwatchers.a P1;
    public boolean Q1;
    public Function2 R1;
    public TypedArray S1;
    public int T1;
    public boolean U1;
    public boolean V1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormInputBase(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.K1 = b.q(getContext(), R.color.kds_sema_color_critical);
        this.L1 = b.q(getContext(), R.color.input_layout_hint_text_color);
        this.M1 = b.q(getContext(), R.color.kds_opacity_content_disabled);
        this.N1 = b.q(getContext(), R.color.kds_sema_color_on_surface_subdued);
        this.O1 = b.q(getContext(), R.color.kds_sema_color_on_surface_nonessential);
        this.R1 = new e1(24);
        this.T1 = -1;
        this.U1 = true;
        A(attributeSet);
    }

    public final void A(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, ebk.design.android.a.b, 0, 0);
        this.S1 = typedArrayObtainStyledAttributes;
        if (typedArrayObtainStyledAttributes != null) {
            setTextFormat(typedArrayObtainStyledAttributes.getInteger(7, 0));
            setHasError(typedArrayObtainStyledAttributes.getBoolean(4, false));
            setMaxLength(typedArrayObtainStyledAttributes.getInteger(6, Api.BaseClientBuilder.API_PRIORITY_OTHER));
            this.U1 = typedArrayObtainStyledAttributes.getBoolean(5, true);
            try {
                androidx.core.content.res.a.b(typedArrayObtainStyledAttributes, 1);
                setImeOptions(typedArrayObtainStyledAttributes.getInt(1, 0));
            } catch (Exception unused) {
            }
            try {
                androidx.core.content.res.a.b(typedArrayObtainStyledAttributes, 0);
                setInputType(typedArrayObtainStyledAttributes.getInt(0, 0));
            } catch (Exception unused2) {
            }
        }
    }

    public void B() {
        if (!this.Q1) {
            this.Q1 = true;
            ebk.design.android.custom_views.form_controls.textwatchers.a aVar = this.P1;
            if (aVar != null) {
                if (!aVar.b) {
                    aVar.a();
                    aVar.b = true;
                }
                aVar.d = new d(this, 21);
                EditText editText = getEditText();
                if (editText != null) {
                    editText.addTextChangedListener(aVar);
                }
                TypedArray typedArray = this.S1;
                if (typedArray != null) {
                    typedArray.recycle();
                }
                this.S1 = null;
            }
        }
        C();
        boolean z = this.V1;
        ColorStateList colorStateList = this.K1;
        setHelperTextColor(z ? colorStateList : this.N1);
        EditText editText2 = getEditText();
        if (editText2 != null) {
            editText2.setBackgroundResource(this.V1 ? R.drawable.vs_input_layout_background_error : R.drawable.vs_input_layout_background);
        }
        if (!this.V1) {
            colorStateList = this.O1;
        }
        setStartIconTintList(colorStateList);
        setEndIconTintList(colorStateList);
        CharSequence text = getSuffixTextView().getText();
        if (text == null || text.length() == 0) {
            return;
        }
        TextView suffixTextView = getSuffixTextView();
        suffixTextView.getClass();
        if (suffixTextView.getVisibility() == 0) {
            return;
        }
        setEndIconMode(0);
        EditText editText3 = getEditText();
        if (editText3 != null) {
            editText3.setCompoundDrawablePadding(0);
        }
        TextView suffixTextView2 = getSuffixTextView();
        suffixTextView2.getClass();
        suffixTextView2.setVisibility(0);
        suffixTextView2.setTranslationY((-(suffixTextView2.getPaddingTop() - suffixTextView2.getPaddingBottom())) / 2.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void C() {
        /*
            r2 = this;
            boolean r0 = r2.isEnabled()
            if (r0 != 0) goto L1c
            android.widget.EditText r0 = r2.getEditText()
            if (r0 == 0) goto L11
            android.text.Editable r0 = r0.getText()
            goto L12
        L11:
            r0 = 0
        L12:
            if (r0 == 0) goto L1a
            int r0 = r0.length()
            if (r0 != 0) goto L1c
        L1a:
            r0 = 0
            goto L1d
        L1c:
            r0 = 1
        L1d:
            boolean r1 = r2.V1
            if (r1 == 0) goto L24
            android.content.res.ColorStateList r0 = r2.K1
            goto L2b
        L24:
            if (r0 == 0) goto L29
            android.content.res.ColorStateList r0 = r2.L1
            goto L2b
        L29:
            android.content.res.ColorStateList r0 = r2.M1
        L2b:
            r2.setDefaultHintTextColor(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ebk.design.android.custom_views.form_controls.FormInputBase.C():void");
    }

    public final boolean getHasError() {
        return this.V1;
    }

    public final int getImeOptions() {
        EditText editText = getEditText();
        if (editText != null) {
            return editText.getImeOptions();
        }
        return 1;
    }

    public final int getInputType() {
        EditText editText = getEditText();
        if (editText != null) {
            return editText.getInputType();
        }
        return 0;
    }

    public final int getMaxLength() {
        InputFilter.LengthFilter lengthFilter;
        InputFilter[] filters;
        EditText editText = getEditText();
        if (editText == null || (filters = editText.getFilters()) == null) {
            lengthFilter = null;
        } else {
            ArrayList arrayList = new ArrayList();
            for (InputFilter inputFilter : filters) {
                if (inputFilter instanceof InputFilter.LengthFilter) {
                    arrayList.add(inputFilter);
                }
            }
            lengthFilter = (InputFilter.LengthFilter) e0.M(arrayList);
        }
        if (lengthFilter != null) {
            return lengthFilter.getMax();
        }
        return -1;
    }

    public final String getText() {
        EditText editText = getEditText();
        return String.valueOf(editText != null ? editText.getText() : null);
    }

    public final int getTextFormat() {
        return this.T1;
    }

    @Override // com.google.android.material.textfield.TextInputLayout, android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            B();
        }
    }

    @Override // com.google.android.material.textfield.TextInputLayout, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        FormInputBaseState formInputBaseState = parcelable instanceof FormInputBaseState ? (FormInputBaseState) parcelable : null;
        if (formInputBaseState != null) {
            super.onRestoreInstanceState(formInputBaseState.a);
            EditText editText = getEditText();
            if (editText != null) {
                editText.onRestoreInstanceState(formInputBaseState.b);
            }
            setHasError(formInputBaseState.c);
        }
    }

    @Override // com.google.android.material.textfield.TextInputLayout, android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        EditText editText = getEditText();
        return new FormInputBaseState(parcelableOnSaveInstanceState, editText != null ? editText.onSaveInstanceState() : null, this.V1);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setEndIconTintList(ColorStateList colorStateList) {
        if (colorStateList != null) {
            super.setEndIconTintList(null);
        }
        super.setEndIconTintList(colorStateList);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setEndIconVisible(boolean z) {
        super.setEndIconVisible(z && isEnabled());
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setError(CharSequence charSequence) {
        super.setError(charSequence);
        setHasError(!(charSequence == null || charSequence.length() == 0));
        C();
        boolean z = this.V1;
        ColorStateList colorStateList = this.K1;
        setHelperTextColor(z ? colorStateList : this.N1);
        EditText editText = getEditText();
        if (editText != null) {
            editText.setBackgroundResource(this.V1 ? R.drawable.vs_input_layout_background_error : R.drawable.vs_input_layout_background);
        }
        if (!this.V1) {
            colorStateList = this.O1;
        }
        setStartIconTintList(colorStateList);
        setEndIconTintList(colorStateList);
    }

    public final void setErrorWithEmptyHelperText() {
        super.setError("");
        setHasError(true);
        C();
        boolean z = this.V1;
        ColorStateList colorStateList = this.K1;
        setHelperTextColor(z ? colorStateList : this.N1);
        EditText editText = getEditText();
        if (editText != null) {
            editText.setBackgroundResource(this.V1 ? R.drawable.vs_input_layout_background_error : R.drawable.vs_input_layout_background);
        }
        if (!this.V1) {
            colorStateList = this.O1;
        }
        setStartIconTintList(colorStateList);
        setEndIconTintList(colorStateList);
    }

    public final void setHasError(boolean z) {
        this.V1 = z;
        if (!this.U1) {
            z = false;
        }
        setErrorEnabled(z);
        C();
        boolean z2 = this.V1;
        ColorStateList colorStateList = this.K1;
        setHelperTextColor(z2 ? colorStateList : this.N1);
        EditText editText = getEditText();
        if (editText != null) {
            editText.setBackgroundResource(this.V1 ? R.drawable.vs_input_layout_background_error : R.drawable.vs_input_layout_background);
        }
        if (!this.V1) {
            colorStateList = this.O1;
        }
        setStartIconTintList(colorStateList);
        setEndIconTintList(colorStateList);
    }

    public final void setHelperTextVisible(boolean z) {
        this.U1 = z;
    }

    public final void setImeOptions(int i) {
        EditText editText = getEditText();
        if (editText != null) {
            editText.setImeOptions(i);
        }
    }

    public final void setInputType(int i) {
        EditText editText = getEditText();
        if (editText != null) {
            editText.setInputType(i);
        }
    }

    public final void setMaxLength(int i) {
        EditText editText;
        InputFilter[] filters;
        if (i <= 0 || (editText = getEditText()) == null || (filters = editText.getFilters()) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(new l(filters, false));
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (((InputFilter) it.next()) instanceof InputFilter.LengthFilter) {
                it.remove();
                break;
            }
        }
        arrayList.add(new InputFilter.LengthFilter(i));
        EditText editText2 = getEditText();
        if (editText2 != null) {
            editText2.setFilters((InputFilter[]) arrayList.toArray(new InputFilter[0]));
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        EditText editText = getEditText();
        if (editText != null) {
            editText.setOnClickListener(onClickListener);
        }
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setPlaceholderText(CharSequence charSequence) {
        super.setPlaceholderText(charSequence);
        setExpandedHintEnabled(charSequence == null || charSequence.length() == 0);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setStartIconTintList(ColorStateList colorStateList) {
        if (colorStateList != null) {
            super.setStartIconTintList(null);
        }
        super.setStartIconTintList(colorStateList);
    }

    public final void setText(String str) {
        str.getClass();
        EditText editText = getEditText();
        if (editText != null) {
            editText.setText(str);
        }
    }

    public final void setTextChangedListener(Function2 function2) {
        function2.getClass();
        this.R1 = function2;
    }

    public final void setTextFormat(int i) {
        ebk.design.android.custom_views.form_controls.textwatchers.a eVar;
        EditText editText;
        this.T1 = i;
        ebk.design.android.custom_views.form_controls.textwatchers.a aVar = this.P1;
        if (aVar != null && (editText = getEditText()) != null) {
            editText.removeTextChangedListener(aVar);
        }
        int i2 = this.T1;
        TypedArray typedArray = this.S1;
        int i3 = 0;
        switch (i2) {
            case 1:
                eVar = new e(this, 2);
                break;
            case 2:
                NumberFormat numberFormat = NumberFormat.getInstance(Locale.GERMANY);
                numberFormat.getClass();
                eVar = new c(this, typedArray, (DecimalFormat) numberFormat);
                break;
            case 3:
                NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(Locale.GERMANY);
                currencyInstance.getClass();
                eVar = new ebk.design.android.custom_views.form_controls.textwatchers.b(this, typedArray, (DecimalFormat) currencyInstance);
                break;
            case 4:
                eVar = new e(this, 3);
                break;
            case 5:
                ebk.design.android.custom_views.form_controls.textwatchers.d dVar = new ebk.design.android.custom_views.form_controls.textwatchers.d(this);
                dVar.e = "";
                eVar = dVar;
                break;
            case 6:
                eVar = new e(this, 1);
                break;
            default:
                eVar = new e(this, i3);
                break;
        }
        this.P1 = eVar;
        this.Q1 = false;
    }

    public FormInputBase(ContextThemeWrapper contextThemeWrapper) {
        super(contextThemeWrapper);
        this.K1 = b.q(getContext(), R.color.kds_sema_color_critical);
        this.L1 = b.q(getContext(), R.color.input_layout_hint_text_color);
        this.M1 = b.q(getContext(), R.color.kds_opacity_content_disabled);
        this.N1 = b.q(getContext(), R.color.kds_sema_color_on_surface_subdued);
        this.O1 = b.q(getContext(), R.color.kds_sema_color_on_surface_nonessential);
        this.R1 = new e1(24);
        this.T1 = -1;
        this.U1 = true;
        A(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormInputBase(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.K1 = b.q(getContext(), R.color.kds_sema_color_critical);
        this.L1 = b.q(getContext(), R.color.input_layout_hint_text_color);
        this.M1 = b.q(getContext(), R.color.kds_opacity_content_disabled);
        this.N1 = b.q(getContext(), R.color.kds_sema_color_on_surface_subdued);
        this.O1 = b.q(getContext(), R.color.kds_sema_color_on_surface_nonessential);
        this.R1 = new e1(24);
        this.T1 = -1;
        this.U1 = true;
        A(attributeSet);
    }
}

package ebk.ui.custom_views.fields.base_interface;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.widget.n2;
import androidx.appcompat.widget.t2;
import androidx.viewbinding.a;
import com.ebay.kleinanzeigen.R;
import com.kameleoon.network.j;
import ebk.Main;
import ebk.f;
import ebk.ui.custom_views.fields.listener.c;
import ebk.util.platform.g;
import kotlin.jvm.internal.n;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseStringField<METADATA_BINDING_TYPE extends androidx.viewbinding.a> extends BaseField<METADATA_BINDING_TYPE> {
    public static final Handler n = new Handler(Looper.getMainLooper());
    public static final Handler o = new Handler(Looper.getMainLooper());
    public final g k;
    public final b l;
    public final b m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseStringField(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        int i = 1;
        this.l = new b(this, i);
        this.m = new b(this, 0);
        if (!isInEditMode()) {
            j jVar = Main.e;
            this.k = (g) f.b(g.class);
        }
        setValue(getValue());
        EditText text2 = getText2();
        if (text2 != null) {
            text2.addTextChangedListener(new n2(this, 2));
        }
        EditText text22 = getText2();
        if (text22 != null) {
            text22.setOnEditorActionListener(new t2(this, i));
        }
    }

    private final EditText getText2() {
        return (EditText) findViewById(R.id.text2);
    }

    @Override // ebk.ui.custom_views.fields.base_interface.BaseField
    public final void b() {
        if (this.a instanceof c) {
            return;
        }
        b bVar = this.l;
        bVar.getClass();
        Handler handler = n;
        handler.removeCallbacks(bVar);
        handler.postDelayed(bVar, 300L);
        b bVar2 = this.m;
        bVar2.getClass();
        Handler handler2 = o;
        handler2.removeCallbacks(bVar2);
        handler2.postDelayed(bVar2, 2000L);
    }

    @Override // ebk.ui.custom_views.fields.base_interface.BaseField
    public final void c(Bundle bundle) {
        bundle.putString("key_hint", getEditTextHint());
        EditText text2 = getText2();
        bundle.putParcelable("state", text2 != null ? text2.onSaveInstanceState() : null);
    }

    @Override // ebk.ui.custom_views.fields.base_interface.BaseField
    public View getContentView() {
        return getText2();
    }

    public String getEditTextHint() {
        EditText text2 = getText2();
        CharSequence hint = text2 != null ? text2.getHint() : null;
        return hint == null || hint.length() == 0 ? "" : x.o0(String.valueOf(hint)).toString();
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (z) {
            return;
        }
        b bVar = this.l;
        bVar.getClass();
        Handler handler = n;
        handler.removeCallbacks(bVar);
        handler.post(bVar);
        b bVar2 = this.m;
        bVar2.getClass();
        Handler handler2 = o;
        handler2.removeCallbacks(bVar2);
        handler2.post(bVar2);
    }

    @Override // ebk.ui.custom_views.fields.base_interface.BaseField
    public void setContentFromStateBundle(Bundle bundle) {
        getText2();
        setHint(bundle != null ? bundle.getString("key_hint") : null);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        if (n.d(Boolean.valueOf(!z), Boolean.TRUE)) {
            setValue("");
        }
        EditText text2 = getText2();
        if (text2 != null) {
            text2.setEnabled(z);
        }
    }

    @Override // ebk.ui.custom_views.fields.base_interface.BaseField
    public void setHint(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        str.getClass();
        EditText text2 = getText2();
        if (text2 != null) {
            text2.setHint(str);
        }
    }

    public final void setInputType(int i) {
        EditText text2 = getText2();
        if (text2 != null) {
            text2.setInputType(i);
        }
    }

    @Override // ebk.ui.custom_views.fields.base_interface.BaseField
    public void setValue(String str) {
        str.getClass();
        EditText text2 = getText2();
        if (text2 != null) {
            text2.setText(str);
        }
        super.setValue(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseStringField(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.l = new b(this, 1);
        this.m = new b(this, 0);
    }
}

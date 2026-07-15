package ebk.design.examples.xml;

import android.os.Bundle;
import android.view.View;
import com.ebay.kleinanzeigen.R;
import ebk.design.examples.contract.KdsBaseActivity;
import kotlin.r;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class OtherActivity extends KdsBaseActivity {
    public static final /* synthetic */ int f = 0;
    public final r e = new r(new ebk.design.android.custom_views.rich_editor.styles.a(this, 12));

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        r rVar = this.e;
        setContentView(((ebk.design.examples.databinding.e) rVar.getValue()).a);
        j();
        i(R.string.dev_options_design_system_other);
        ebk.design.examples.databinding.e eVar = (ebk.design.examples.databinding.e) rVar.getValue();
        final int i = 0;
        eVar.c.setOnClickListener(new View.OnClickListener(this) { // from class: ebk.design.examples.xml.a
            public final /* synthetic */ OtherActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = i;
                OtherActivity otherActivity = this.b;
                switch (i2) {
                    case 0:
                        int i3 = OtherActivity.f;
                        com.google.android.material.snackbar.h.g(((ebk.design.examples.databinding.e) otherActivity.e.getValue()).a, "Show Date Picker", 0).h();
                        break;
                    default:
                        int i4 = OtherActivity.f;
                        com.google.android.material.dialog.b bVar = new com.google.android.material.dialog.b(otherActivity, 0);
                        bVar.l(R.string.dev_options_design_alert_title);
                        androidx.appcompat.app.f fVar = bVar.a;
                        fVar.g = fVar.a.getText(R.string.dev_options_design_alert_message);
                        bVar.j(android.R.string.ok, new com.adyen.checkout.ui.core.internal.ui.view.k(1)).i(android.R.string.cancel, new com.adyen.checkout.ui.core.internal.ui.view.k(2)).create().show();
                        break;
                }
            }
        });
        final int i2 = 1;
        eVar.b.setOnClickListener(new View.OnClickListener(this) { // from class: ebk.design.examples.xml.a
            public final /* synthetic */ OtherActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i22 = i2;
                OtherActivity otherActivity = this.b;
                switch (i22) {
                    case 0:
                        int i3 = OtherActivity.f;
                        com.google.android.material.snackbar.h.g(((ebk.design.examples.databinding.e) otherActivity.e.getValue()).a, "Show Date Picker", 0).h();
                        break;
                    default:
                        int i4 = OtherActivity.f;
                        com.google.android.material.dialog.b bVar = new com.google.android.material.dialog.b(otherActivity, 0);
                        bVar.l(R.string.dev_options_design_alert_title);
                        androidx.appcompat.app.f fVar = bVar.a;
                        fVar.g = fVar.a.getText(R.string.dev_options_design_alert_message);
                        bVar.j(android.R.string.ok, new com.adyen.checkout.ui.core.internal.ui.view.k(1)).i(android.R.string.cancel, new com.adyen.checkout.ui.core.internal.ui.view.k(2)).create().show();
                        break;
                }
            }
        });
    }
}

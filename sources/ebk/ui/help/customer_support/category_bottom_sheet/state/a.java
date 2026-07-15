package ebk.ui.help.customer_support.category_bottom_sheet.state;

import ebk.ui.help.customer_support.category_bottom_sheet.CustomerSupportBottomSheetAction;
import java.util.List;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final CustomerSupportBottomSheetAction a;
    public final List b;

    public a(CustomerSupportBottomSheetAction customerSupportBottomSheetAction, List list) {
        list.getClass();
        this.a = customerSupportBottomSheetAction;
        this.b = list;
    }

    public static a a(a aVar, CustomerSupportBottomSheetAction customerSupportBottomSheetAction, List list, int i) {
        if ((i & 1) != 0) {
            customerSupportBottomSheetAction = aVar.a;
        }
        if ((i & 2) != 0) {
            list = aVar.b;
        }
        aVar.getClass();
        list.getClass();
        return new a(customerSupportBottomSheetAction, list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return n.d(this.a, aVar.a) && n.d(this.b, aVar.b);
    }

    public final int hashCode() {
        CustomerSupportBottomSheetAction customerSupportBottomSheetAction = this.a;
        return this.b.hashCode() + ((customerSupportBottomSheetAction == null ? 0 : customerSupportBottomSheetAction.hashCode()) * 31);
    }

    public final String toString() {
        return "CustomerSupportBottomSheetModelState(currentAction=" + this.a + ", options=" + this.b + ")";
    }
}

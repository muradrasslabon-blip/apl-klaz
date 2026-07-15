package ebk.ui.post_ad.entities;

import android.os.Parcel;
import android.os.Parcelable;
import ebk.data.entities.models.Category;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.e0;
import kotlin.collections.g0;
import kotlinx.serialization.internal.z0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g
public final class CategoryPath implements Parcelable {
    public final Category a;
    public final Category b;
    public final List c;
    public static final b Companion = new b();
    public static final Parcelable.Creator<CategoryPath> CREATOR = new ebk.ui.post_ad.a(19);
    public static final kotlin.h[] d = {null, null, kotlin.j.e(kotlin.k.PUBLICATION, new ebk.ui.post_ad.d(17))};
    public static final CategoryPath e = new CategoryPath(null, null, g0.a);

    public /* synthetic */ CategoryPath(int i, Category category, Category category2, List list) {
        if (7 != (i & 7)) {
            z0.j(i, 7, a.a.getDescriptor());
            throw null;
        }
        this.a = category;
        this.b = category2;
        this.c = list;
    }

    public static CategoryPath a(CategoryPath categoryPath, Category category, Category category2, List list, int i) {
        if ((i & 1) != 0) {
            category = categoryPath.a;
        }
        if ((i & 2) != 0) {
            category2 = categoryPath.b;
        }
        if ((i & 4) != 0) {
            list = categoryPath.c;
        }
        categoryPath.getClass();
        list.getClass();
        return new CategoryPath(category, category2, list);
    }

    public final String b() {
        String str;
        SelectedAttribute selectedAttribute = (SelectedAttribute) e0.W(this.c);
        if (selectedAttribute != null && (str = selectedAttribute.c) != null) {
            return str;
        }
        Category category = this.b;
        if (category != null) {
            return category.b;
        }
        Category category2 = this.a;
        String str2 = category2 != null ? category2.b : null;
        return str2 == null ? "" : str2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CategoryPath)) {
            return false;
        }
        CategoryPath categoryPath = (CategoryPath) obj;
        return kotlin.jvm.internal.n.d(this.a, categoryPath.a) && kotlin.jvm.internal.n.d(this.b, categoryPath.b) && kotlin.jvm.internal.n.d(this.c, categoryPath.c);
    }

    public final int hashCode() {
        Category category = this.a;
        int iHashCode = (category == null ? 0 : category.hashCode()) * 31;
        Category category2 = this.b;
        return this.c.hashCode() + ((iHashCode + (category2 != null ? category2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CategoryPath(categoryL1=");
        sb.append(this.a);
        sb.append(", categoryL2=");
        sb.append(this.b);
        sb.append(", attributes=");
        return androidx.appcompat.app.s.w(sb, this.c, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        Category category = this.a;
        if (category == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            category.writeToParcel(parcel, i);
        }
        Category category2 = this.b;
        if (category2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            category2.writeToParcel(parcel, i);
        }
        Iterator itP = com.adyen.checkout.components.core.internal.data.model.i.p(this.c, parcel);
        while (itP.hasNext()) {
            ((SelectedAttribute) itP.next()).writeToParcel(parcel, i);
        }
    }

    public CategoryPath(Category category, Category category2, List list) {
        this.a = category;
        this.b = category2;
        this.c = list;
    }
}

package ebk.ui.user_profile.profile_gallery;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.braze.models.r;
import com.ebay.kleinanzeigen.R;
import ebk.ui.base.compose.e;
import ebk.util.recycler.d;
import kotlin.c0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class ProfileGalleryView extends FrameLayout {
    public static final /* synthetic */ int d = 0;
    public Function1 a;
    public Function1 b;
    public final ebk.ui.user_profile.profile_gallery.adapter.a c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [ebk.ui.user_profile.profile_gallery.b] */
    /* JADX WARN: Type inference failed for: r3v0, types: [ebk.ui.user_profile.profile_gallery.b] */
    public ProfileGalleryView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        final int i = 0;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.ka_user_profile_gallery_view_item, (ViewGroup) this, false);
        addView(viewInflate);
        int i2 = R.id.gallery_title;
        if (((TextView) e.v(R.id.gallery_title, viewInflate)) != null) {
            i2 = R.id.gallery_view;
            RecyclerView recyclerView = (RecyclerView) e.v(R.id.gallery_view, viewInflate);
            if (recyclerView != null) {
                final int i3 = 1;
                ebk.ui.user_profile.profile_gallery.adapter.a aVar = new ebk.ui.user_profile.profile_gallery.adapter.a(new Function1(this) { // from class: ebk.ui.user_profile.profile_gallery.b
                    public final /* synthetic */ ProfileGalleryView b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i4 = i;
                        c0 c0Var = c0.a;
                        ProfileGalleryView profileGalleryView = this.b;
                        String str = (String) obj;
                        switch (i4) {
                            case 0:
                                int i5 = ProfileGalleryView.d;
                                str.getClass();
                                Function1 function1 = profileGalleryView.a;
                                if (function1 != null) {
                                    function1.invoke(str);
                                }
                                break;
                            default:
                                int i6 = ProfileGalleryView.d;
                                str.getClass();
                                Function1 function12 = profileGalleryView.b;
                                if (function12 != null) {
                                    function12.invoke(str);
                                }
                                break;
                        }
                        return c0Var;
                    }
                }, new Function1(this) { // from class: ebk.ui.user_profile.profile_gallery.b
                    public final /* synthetic */ ProfileGalleryView b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i4 = i3;
                        c0 c0Var = c0.a;
                        ProfileGalleryView profileGalleryView = this.b;
                        String str = (String) obj;
                        switch (i4) {
                            case 0:
                                int i5 = ProfileGalleryView.d;
                                str.getClass();
                                Function1 function1 = profileGalleryView.a;
                                if (function1 != null) {
                                    function1.invoke(str);
                                }
                                break;
                            default:
                                int i6 = ProfileGalleryView.d;
                                str.getClass();
                                Function1 function12 = profileGalleryView.b;
                                if (function12 != null) {
                                    function12.invoke(str);
                                }
                                break;
                        }
                        return c0Var;
                    }
                });
                this.c = aVar;
                recyclerView.i(new d(context.getResources().getDimensionPixelSize(R.dimen.spacing_2x), 0, 0, context.getResources().getDimensionPixelSize(R.dimen.spacing_2x), 6));
                recyclerView.setAdapter(aVar);
                recyclerView.getContext();
                recyclerView.setLayoutManager(new LinearLayoutManager(0));
                recyclerView.setNestedScrollingEnabled(false);
                recyclerView.q.add(new ebk.util.recycler.c(recyclerView));
                return;
            }
        }
        r.c("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
        throw null;
    }

    public final Function1 getOnAdClicked() {
        return this.b;
    }

    public final Function1 getOnUserEventWatchlistClicked() {
        return this.a;
    }

    public final void setOnAdClicked(Function1 function1) {
        this.b = function1;
    }

    public final void setOnUserEventWatchlistClicked(Function1 function1) {
        this.a = function1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProfileGalleryView(Context context) {
        this(context, null);
        context.getClass();
    }
}

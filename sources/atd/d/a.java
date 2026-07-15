package atd.d;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.braze.images.f;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ Bitmap b;
    public final /* synthetic */ ImageView c;

    public /* synthetic */ a(Bitmap bitmap, ImageView imageView) {
        this.b = bitmap;
        this.c = imageView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        ImageView imageView = this.c;
        Bitmap bitmap = this.b;
        switch (i) {
            case 0:
                BuildConfig.AuthenticationRequestParameters(imageView, bitmap);
                break;
            default:
                f.a(bitmap, imageView);
                break;
        }
    }

    public /* synthetic */ a(ImageView imageView, Bitmap bitmap) {
        this.c = imageView;
        this.b = bitmap;
    }
}

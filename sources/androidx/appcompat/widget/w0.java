package androidx.appcompat.widget;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class w0 extends androidx.appcompat.app.u {
    public final /* synthetic */ AppCompatTextView c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(AppCompatTextView appCompatTextView) {
        super(appCompatTextView, 1);
        this.c = appCompatTextView;
    }

    @Override // androidx.appcompat.app.u, androidx.appcompat.widget.v0
    public final void a(int i) {
        super/*android.widget.TextView*/.setLastBaselineToBottomHeight(i);
    }

    @Override // androidx.appcompat.app.u, androidx.appcompat.widget.v0
    public final void e(int i) {
        super/*android.widget.TextView*/.setFirstBaselineToTopHeight(i);
    }
}

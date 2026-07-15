package androidx.appcompat.widget;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class v1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ListPopupWindow b;

    public /* synthetic */ v1(ListPopupWindow listPopupWindow, int i) {
        this.a = i;
        this.b = listPopupWindow;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        ListPopupWindow listPopupWindow = this.b;
        switch (i) {
            case 0:
                o1 o1Var = listPopupWindow.c;
                if (o1Var != null) {
                    o1Var.setListSelectionHidden(true);
                    o1Var.requestLayout();
                }
                break;
            default:
                o1 o1Var2 = listPopupWindow.c;
                if (o1Var2 != null && o1Var2.isAttachedToWindow() && listPopupWindow.c.getCount() > listPopupWindow.c.getChildCount() && listPopupWindow.c.getChildCount() <= listPopupWindow.m) {
                    listPopupWindow.z.setInputMethodMode(2);
                    listPopupWindow.show();
                    break;
                }
                break;
        }
    }
}

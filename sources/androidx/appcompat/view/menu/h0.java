package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class h0 extends p implements SubMenu {
    public final r A;
    public final p z;

    public h0(Context context, p pVar, r rVar) {
        super(context);
        this.z = pVar;
        this.A = rVar;
    }

    @Override // androidx.appcompat.view.menu.p
    public final boolean d(r rVar) {
        return this.z.d(rVar);
    }

    @Override // androidx.appcompat.view.menu.p
    public final boolean e(p pVar, MenuItem menuItem) {
        return super.e(pVar, menuItem) || this.z.e(pVar, menuItem);
    }

    @Override // androidx.appcompat.view.menu.p
    public final boolean f(r rVar) {
        return this.z.f(rVar);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // androidx.appcompat.view.menu.p
    public final String j() {
        r rVar = this.A;
        int i = rVar != null ? rVar.a : 0;
        if (i == 0) {
            return null;
        }
        return androidx.appcompat.app.s.l(i, "android:menu:actionviewstates:");
    }

    @Override // androidx.appcompat.view.menu.p
    public final p k() {
        return this.z.k();
    }

    @Override // androidx.appcompat.view.menu.p
    public final boolean m() {
        return this.z.m();
    }

    @Override // androidx.appcompat.view.menu.p
    public final boolean n() {
        return this.z.n();
    }

    @Override // androidx.appcompat.view.menu.p
    public final boolean o() {
        return this.z.o();
    }

    @Override // androidx.appcompat.view.menu.p, android.view.Menu
    public final void setGroupDividerEnabled(boolean z) {
        this.z.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        w(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        w(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        w(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.A.setIcon(drawable);
        return this;
    }

    @Override // androidx.appcompat.view.menu.p, android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.z.setQwertyMode(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i) {
        this.A.setIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i) {
        w(0, null, i, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i) {
        w(i, null, 0, null, null);
        return this;
    }
}

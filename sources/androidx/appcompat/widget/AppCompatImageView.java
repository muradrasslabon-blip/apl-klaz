package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class AppCompatImageView extends ImageView {
    public final u a;
    public final a0 b;
    public boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        h3.a(context);
        this.c = false;
        g3.a(getContext(), this);
        u uVar = new u(this);
        this.a = uVar;
        uVar.d(attributeSet, i);
        a0 a0Var = new a0(this);
        this.b = a0Var;
        a0Var.s(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        u uVar = this.a;
        if (uVar != null) {
            uVar.a();
        }
        a0 a0Var = this.b;
        if (a0Var != null) {
            a0Var.g();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        u uVar = this.a;
        if (uVar != null) {
            return uVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        u uVar = this.a;
        if (uVar != null) {
            return uVar.c();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        i3 i3Var;
        a0 a0Var = this.b;
        if (a0Var == null || (i3Var = (i3) a0Var.d) == null) {
            return null;
        }
        return (ColorStateList) i3Var.d;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        i3 i3Var;
        a0 a0Var = this.b;
        if (a0Var == null || (i3Var = (i3) a0Var.d) == null) {
            return null;
        }
        return (PorterDuff.Mode) i3Var.e;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.b.c).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        u uVar = this.a;
        if (uVar != null) {
            uVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        u uVar = this.a;
        if (uVar != null) {
            uVar.f(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        a0 a0Var = this.b;
        if (a0Var != null) {
            a0Var.g();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        a0 a0Var = this.b;
        if (a0Var != null && drawable != null && !this.c) {
            a0Var.b = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (a0Var != null) {
            a0Var.g();
            if (this.c) {
                return;
            }
            ImageView imageView = (ImageView) a0Var.c;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(a0Var.b);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.c = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        a0 a0Var = this.b;
        if (a0Var != null) {
            a0Var.x(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        a0 a0Var = this.b;
        if (a0Var != null) {
            a0Var.g();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        u uVar = this.a;
        if (uVar != null) {
            uVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        u uVar = this.a;
        if (uVar != null) {
            uVar.i(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        a0 a0Var = this.b;
        if (a0Var != null) {
            if (((i3) a0Var.d) == null) {
                a0Var.d = new i3(0);
            }
            i3 i3Var = (i3) a0Var.d;
            i3Var.d = colorStateList;
            i3Var.c = true;
            a0Var.g();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        a0 a0Var = this.b;
        if (a0Var != null) {
            if (((i3) a0Var.d) == null) {
                a0Var.d = new i3(0);
            }
            i3 i3Var = (i3) a0Var.d;
            i3Var.e = mode;
            i3Var.b = true;
            a0Var.g();
        }
    }

    public AppCompatImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AppCompatImageView(Context context) {
        this(context, null);
    }
}

package tSRLqt;

import android.os.HandlerThread;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import java.util.Observable;

/* JADX INFO: loaded from: classes5.dex */
public final class h extends Observable implements Window.Callback {
    public static int b = 7577;
    public static int c = 8509;
    public final Window.Callback a;

    static {
        new HandlerThread(j1.a("bD^[ZwBKgHFFIH^"));
    }

    public h(Window.Callback callback) {
        this.a = callback;
    }

    public final void a(MotionEvent motionEvent, int i) {
        int i2;
        int i3;
        int i4 = 1;
        n1.c = 1;
        n1.d = 1;
        setChanged();
        if (i != 1) {
            i4 = 0;
        } else if ((c ^ 8509) != 0) {
            if (b <= 7576) {
                do {
                    i3 = b;
                } while (i3 + 39 != 30);
                b = androidx.camera.camera2.adapter.b0.B(i3, i3, 97, 83);
            }
            while (true) {
                i2 = c;
                int i5 = i2 + 26;
                if (i5 == 39) {
                    break;
                }
                if (i5 == 175) {
                    c = (i2 + i2) * 80;
                    if ((b ^ 7577) != 0) {
                        while (true) {
                            int i6 = b;
                            int i7 = i6 + 52;
                            if (i7 == 6) {
                                while (true) {
                                    b = (b + i6) ^ 6515;
                                }
                            } else if (i7 != 49) {
                                if (i7 != 68) {
                                    if (i7 == 187) {
                                        b = (i6 * 19) % 56;
                                    }
                                }
                                b = ((b * 75) >> 5) ^ 1659;
                            } else {
                                while (true) {
                                    b = androidx.camera.camera2.adapter.b0.v(b, 46, 63, 4);
                                }
                            }
                        }
                    }
                } else if (i5 == 245) {
                    c = (c + i2) % 91;
                    break;
                }
            }
            while (true) {
                c = (c % 26) + i2;
                c = (c + i2) % 91;
            }
        }
        notifyObservers(new t0(motionEvent, i4, i));
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.a.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.a.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        return this.a.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.a.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        Window.Callback callback = this.a;
        if (action == 0) {
            try {
                a(motionEventObtain, 2);
            } catch (Exception e) {
                s0.a(e);
            }
            return callback.dispatchTouchEvent(motionEvent);
        }
        if (action == 1) {
            try {
                a(motionEventObtain, 3);
            } catch (Exception e2) {
                s0.a(e2);
            }
            return callback.dispatchTouchEvent(motionEvent);
        }
        if (action == 2) {
            try {
                a(motionEventObtain, 1);
            } catch (Exception e3) {
                s0.a(e3);
            }
            return callback.dispatchTouchEvent(motionEvent);
        }
        if (action == 5) {
            try {
                a(motionEventObtain, 2);
            } catch (Exception e4) {
                s0.a(e4);
            }
            return callback.dispatchTouchEvent(motionEvent);
        }
        if (action != 6) {
            return callback.dispatchTouchEvent(motionEvent);
        }
        try {
            a(motionEventObtain, 3);
        } catch (Exception e5) {
            s0.a(e5);
        }
        return callback.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.a.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        this.a.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        this.a.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.a.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        this.a.onContentChanged();
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        return this.a.onCreatePanelMenu(i, menu);
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i) {
        return this.a.onCreatePanelView(i);
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.a.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        return this.a.onMenuItemSelected(i, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i, Menu menu) {
        return this.a.onMenuOpened(i, menu);
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        this.a.onPanelClosed(i, menu);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        return this.a.onPreparePanel(i, view, menu);
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.a.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.a.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        this.a.onWindowFocusChanged(z);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return this.a.onWindowStartingActionMode(callback);
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return this.a.onSearchRequested(searchEvent);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
        return this.a.onWindowStartingActionMode(callback, i);
    }
}

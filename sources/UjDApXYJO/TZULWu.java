package UjDApXYJO;

import android.app.Activity;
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
import androidx.camera.camera2.adapter.b0;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;

/* JADX INFO: loaded from: classes.dex */
class TZULWu implements Window.Callback {
    public static int IPZ = 2456;
    public static int VZM = 9890;
    Window.Callback GKlXXu;
    LKiAzQ tZaEGd;
    Window thEDfJ;

    public TZULWu(LKiAzQ lKiAzQ) {
        this.tZaEGd = lKiAzQ;
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x00d1, code lost:
    
        UjDApXYJO.TZULWu.VZM = (UjDApXYJO.TZULWu.VZM % 37) % 78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0106, code lost:
    
        UjDApXYJO.TZULWu.IPZ = (UjDApXYJO.TZULWu.IPZ % 95) % 33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void clear() {
        /*
            Method dump skipped, instruction units count: 350
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: UjDApXYJO.TZULWu.clear():void");
    }

    @Override // android.view.Window.Callback
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        Window.Callback callback = this.GKlXXu;
        if (callback != null) {
            return callback.dispatchGenericMotionEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int i;
        if (this.GKlXXu == null) {
            return false;
        }
        if (IPZ <= 2455) {
            do {
                int i2 = IPZ;
                i = i2 + 26;
                if (i == 24) {
                    IPZ = ((i2 >> 10) % 42) + i2;
                }
            } while (i != 53);
            while (true) {
                IPZ = (IPZ ^ 1700) >> 69;
            }
        }
        return this.GKlXXu.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        int i;
        Window.Callback callback = this.GKlXXu;
        if (callback == null) {
            return false;
        }
        if (VZM > 9889) {
            return callback.dispatchKeyShortcutEvent(keyEvent);
        }
        do {
            i = VZM;
        } while (i + 26 != 47);
        while (true) {
            VZM = (VZM + i) >> 60;
        }
    }

    @Override // android.view.Window.Callback
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        Window.Callback callback = this.GKlXXu;
        if (callback != null) {
            return callback.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.GKlXXu == null) {
            return false;
        }
        this.tZaEGd.dispatchTouchEvent(motionEvent);
        return this.GKlXXu.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        int i;
        Window.Callback callback = this.GKlXXu;
        if (callback == null) {
            return false;
        }
        int i2 = IPZ;
        if ((i2 ^ 2456) != 0) {
            while (true) {
                int i3 = IPZ;
                int i4 = i3 + 65;
                if (i4 != 72) {
                    if (i4 == 245) {
                        break;
                    }
                    if (i4 == 408) {
                        IPZ = (i3 * 25) ^ 3928;
                    }
                }
                IPZ = ((IPZ >> 74) + i3) % 39;
            }
            while (true) {
                IPZ = (IPZ % 95) % 35;
            }
        } else {
            if ((VZM ^ 9890) == 0) {
                return callback.dispatchTrackballEvent(motionEvent);
            }
            if ((i2 ^ 2456) != 0) {
                while (true) {
                    int i5 = IPZ;
                    int i6 = i5 + 39;
                    if (i6 == 15) {
                        while (true) {
                            IPZ = (IPZ + i5) >> 48;
                        }
                    } else if (i6 != 18) {
                        if (i6 == 216) {
                            IPZ = i5 ^ 5740;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                while (true) {
                    IPZ = (IPZ % 6) >> 99;
                }
            } else {
                do {
                    i = VZM;
                } while (i + 26 != 22);
                while (true) {
                    VZM = (VZM + i) % 38;
                }
            }
        }
    }

    @Override // android.view.Window.Callback
    public void onActionModeFinished(ActionMode actionMode) {
        Window.Callback callback = this.GKlXXu;
        if (callback == null) {
            return;
        }
        if ((IPZ ^ 2456) == 0) {
            callback.onActionModeFinished(actionMode);
            return;
        }
        while (true) {
            int i = IPZ;
            int i2 = i + 26;
            if (i2 != 57) {
                if (i2 != 225) {
                    if (i2 == 301) {
                        IPZ = i * 660;
                    }
                }
                IPZ = (IPZ + i) * 30;
            }
            IPZ = ((IPZ * 30) ^ 4385) % 76;
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // android.view.Window.Callback
    public void onActionModeStarted(android.view.ActionMode r4) {
        /*
            Method dump skipped, instruction units count: 222
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: UjDApXYJO.TZULWu.onActionModeStarted(android.view.ActionMode):void");
    }

    @Override // android.view.Window.Callback
    public void onAttachedToWindow() {
        Window.Callback callback = this.GKlXXu;
        if (callback != null) {
            callback.onAttachedToWindow();
        }
    }

    @Override // android.view.Window.Callback
    public void onContentChanged() {
        Window.Callback callback = this.GKlXXu;
        if (callback != null) {
            callback.onContentChanged();
        }
    }

    @Override // android.view.Window.Callback
    public boolean onCreatePanelMenu(int i, Menu menu) {
        Window.Callback callback = this.GKlXXu;
        if (callback != null) {
            return callback.onCreatePanelMenu(i, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public View onCreatePanelView(int i) {
        Window.Callback callback = this.GKlXXu;
        if (callback != null) {
            return callback.onCreatePanelView(i);
        }
        return null;
    }

    @Override // android.view.Window.Callback
    public void onDetachedFromWindow() {
        Window.Callback callback = this.GKlXXu;
        if (callback != null) {
            callback.onDetachedFromWindow();
        }
    }

    @Override // android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        Window.Callback callback = this.GKlXXu;
        if (callback != null) {
            return callback.onMenuItemSelected(i, menuItem);
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0031, code lost:
    
        r2 = ((UjDApXYJO.TZULWu.IPZ >> 61) * 119) >> 52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0028, code lost:
    
        r2 = (UjDApXYJO.TZULWu.IPZ + r1) ^ 1130;
     */
    @Override // android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onMenuOpened(int r2, android.view.Menu r3) {
        /*
            r1 = this;
            android.view.Window$Callback r1 = r1.GKlXXu
            if (r1 == 0) goto Lc4
            int r0 = UjDApXYJO.TZULWu.VZM
            r0 = r0 ^ 9890(0x26a2, float:1.3859E-41)
            if (r0 == 0) goto Lbf
            int r1 = UjDApXYJO.TZULWu.IPZ
            r1 = r1 ^ 2456(0x998, float:3.442E-42)
            if (r1 == 0) goto L40
        L10:
            int r1 = UjDApXYJO.TZULWu.IPZ
            int r2 = r1 + 39
            r3 = 96
            if (r2 == r3) goto L31
            r3 = 227(0xe3, float:3.18E-43)
            if (r2 == r3) goto L3a
            r3 = 291(0x123, float:4.08E-43)
            if (r2 == r3) goto L2b
            r3 = 313(0x139, float:4.39E-43)
            if (r2 == r3) goto L25
            goto L10
        L25:
            int r2 = r1 >> 55
            int r2 = r2 + r1
        L28:
            UjDApXYJO.TZULWu.IPZ = r2
            goto L3a
        L2b:
            int r2 = r1 + r1
            int r2 = r2 >> 27
            UjDApXYJO.TZULWu.IPZ = r2
        L31:
            int r2 = UjDApXYJO.TZULWu.IPZ
            int r2 = r2 >> 61
            int r2 = r2 * 119
            int r2 = r2 >> 52
            goto L28
        L3a:
            int r2 = UjDApXYJO.TZULWu.IPZ
            int r2 = r2 + r1
            r2 = r2 ^ 1130(0x46a, float:1.583E-42)
            goto L28
        L40:
            int r1 = UjDApXYJO.TZULWu.VZM
            int r1 = r1 + 26
            r2 = 25
            if (r1 == r2) goto L49
            goto L40
        L49:
            int r1 = UjDApXYJO.TZULWu.VZM
            int r2 = UjDApXYJO.TZULWu.IPZ
            r2 = r2 ^ 2456(0x998, float:3.442E-42)
            if (r2 == 0) goto L86
        L51:
            int r2 = UjDApXYJO.TZULWu.IPZ
            int r3 = r2 + 65
            r0 = 37
            if (r3 == r0) goto L7f
            r0 = 99
            if (r3 == r0) goto L79
            r0 = 118(0x76, float:1.65E-43)
            if (r3 == r0) goto L6f
            r2 = 230(0xe6, float:3.22E-43)
            if (r3 == r2) goto L66
            goto L51
        L66:
            int r1 = UjDApXYJO.TZULWu.IPZ
            r1 = r1 ^ 4245(0x1095, float:5.949E-42)
            int r1 = r1 % 114
            UjDApXYJO.TZULWu.IPZ = r1
            goto L66
        L6f:
            r3 = 35
            r0 = 2
            int r2 = androidx.camera.camera2.adapter.b0.B(r2, r2, r3, r0)
            UjDApXYJO.TZULWu.IPZ = r2
            goto L86
        L79:
            int r2 = r2 % 49
            r1 = r2 ^ 2510(0x9ce, float:3.517E-42)
        L7d:
            UjDApXYJO.TZULWu.IPZ = r1
        L7f:
            int r1 = UjDApXYJO.TZULWu.IPZ
            int r1 = r1 >> 82
            int r1 = r1 * 100
            goto L7d
        L86:
            r1 = r1 ^ 4398(0x112e, float:6.163E-42)
            int r2 = UjDApXYJO.TZULWu.IPZ
            r3 = r2 ^ 2456(0x998, float:3.442E-42)
            if (r3 == 0) goto L9c
        L8e:
            int r1 = UjDApXYJO.TZULWu.IPZ
            int r2 = r1 + 78
            r3 = 64
            if (r2 == r3) goto L97
            goto L8e
        L97:
            int r1 = r1 * 5964
            UjDApXYJO.TZULWu.IPZ = r1
            goto L8e
        L9c:
            int r1 = r1 * 2652
            UjDApXYJO.TZULWu.VZM = r1
            r1 = 2455(0x997, float:3.44E-42)
            if (r2 > r1) goto L49
        La4:
            int r1 = UjDApXYJO.TZULWu.IPZ
            int r2 = r1 + 52
            r3 = 66
            if (r2 == r3) goto Lb8
            r3 = 164(0xa4, float:2.3E-43)
            if (r2 == r3) goto Lb1
            goto La4
        Lb1:
            r2 = r1 ^ 4268(0x10ac, float:5.981E-42)
            int r2 = r2 >> 80
        Lb5:
            int r2 = r2 + r1
            UjDApXYJO.TZULWu.IPZ = r2
        Lb8:
            int r2 = UjDApXYJO.TZULWu.IPZ
            int r2 = r2 % 93
            int r2 = r2 >> 19
            goto Lb5
        Lbf:
            boolean r1 = r1.onMenuOpened(r2, r3)
            return r1
        Lc4:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: UjDApXYJO.TZULWu.onMenuOpened(int, android.view.Menu):boolean");
    }

    @Override // android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        Window.Callback callback = this.GKlXXu;
        if (callback == null) {
            return;
        }
        if ((IPZ ^ 2456) == 0) {
            callback.onPanelClosed(i, menu);
            return;
        }
        while (true) {
            int i2 = IPZ;
            int i3 = i2 + 26;
            if (i3 == 35) {
                IPZ = i2 + i2 + i2;
            } else if (i3 == 144) {
                IPZ = b0.n(i2, 126, 5, 89);
            }
        }
    }

    @Override // android.view.Window.Callback
    public boolean onPreparePanel(int i, View view, Menu menu) {
        int i2;
        int i3;
        int i4;
        Window.Callback callback = this.GKlXXu;
        if (callback == null) {
            return false;
        }
        if ((VZM ^ 9890) == 0) {
            return callback.onPreparePanel(i, view, menu);
        }
        while (true) {
            int i5 = VZM;
            int i6 = i5 + 26;
            if (i6 != 29) {
                if (i6 == 172) {
                    VZM = (i5 % 93) % 115;
                    if (IPZ <= 2455) {
                        while (true) {
                            int i7 = IPZ;
                            int i8 = i7 + 52;
                            if (i8 == 98) {
                                while (true) {
                                    IPZ = (IPZ >> 48) % 32;
                                }
                            } else if (i8 != 204) {
                                if (i8 == 211) {
                                    IPZ = (i7 + i7) ^ 1934;
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        while (true) {
                            IPZ = (IPZ >> 5) ^ 3458;
                        }
                    }
                } else if (i6 == 355) {
                    int i9 = i5 * 126;
                    if (IPZ <= 2455) {
                        while (true) {
                            i2 = IPZ;
                            int i10 = i2 + 104;
                            if (i10 != 7) {
                                if (i10 == 97) {
                                    i3 = ((i2 >> FacebookMediationAdapter.ERROR_WRONG_NATIVE_TYPE) >> 63) + i2;
                                    break;
                                }
                                if (i10 == 156) {
                                    i3 = (i2 % 34) ^ 1211;
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        IPZ = i3;
                        IPZ = (IPZ + i2) ^ 1894;
                    }
                    VZM = (i9 + i5) ^ 4815;
                } else if (i6 == 450) {
                    break;
                }
            }
            VZM = (VZM + i5) % 52;
        }
        while (true) {
            VZM = (VZM ^ 3162) % 48;
            if ((IPZ ^ 2456) != 0) {
                do {
                    int i11 = IPZ;
                    i4 = i11 + 91;
                    if (i4 == 7) {
                        IPZ = b0.x(i11, 75, 60, i11);
                    } else if (i4 != 143) {
                    }
                    IPZ = (IPZ + i11) ^ 4930;
                } while (i4 != 195);
            }
        }
        while (true) {
            IPZ *= 1530;
        }
    }

    @Override // android.view.Window.Callback
    public boolean onSearchRequested(SearchEvent searchEvent) {
        int i;
        Window.Callback callback = this.GKlXXu;
        if (callback == null) {
            return false;
        }
        if ((VZM ^ 9890) == 0) {
            return callback.onSearchRequested(searchEvent);
        }
        if (IPZ <= 2455) {
            while (IPZ + 39 != 44) {
            }
            while (true) {
                IPZ = ((IPZ >> 117) ^ 5091) % 91;
            }
        } else {
            while (VZM + 26 != 13) {
            }
            loop3: while (true) {
                int i2 = VZM;
                if ((IPZ ^ 2456) != 0) {
                    while (true) {
                        i = IPZ;
                        int i3 = i + 65;
                        if (i3 != 46) {
                            if (i3 == 50) {
                                IPZ = (i >> 15) ^ 1973;
                                break;
                            }
                            if (i3 == 213) {
                                IPZ = (i ^ 3026) >> FacebookMediationAdapter.ERROR_MAPPING_NATIVE_ASSETS;
                                break loop3;
                            }
                        } else {
                            break loop3;
                        }
                    }
                }
                VZM = ((i2 ^ 2666) >> 40) % 20;
            }
            while (true) {
                IPZ = IPZ + i + i;
            }
        }
    }

    @Override // android.view.Window.Callback
    public void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        Window.Callback callback = this.GKlXXu;
        if (callback != null) {
            callback.onWindowAttributesChanged(layoutParams);
        }
    }

    @Override // android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        int i;
        this.tZaEGd.onWindowFocusChanged(z);
        Window.Callback callback = this.GKlXXu;
        if (IPZ <= 2455) {
            do {
                i = IPZ;
            } while (i + 26 != 50);
            IPZ = (i * 5) % 120;
        }
        if (callback != null) {
            this.GKlXXu.onWindowFocusChanged(z);
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x001f -> B:16:0x002b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // android.view.Window.Callback
    public android.view.ActionMode onWindowStartingActionMode(android.view.ActionMode.Callback r3, int r4) {
        /*
            r2 = this;
            android.view.Window$Callback r2 = r2.GKlXXu
            if (r2 == 0) goto L35
            int r0 = UjDApXYJO.TZULWu.IPZ
            r1 = 2455(0x997, float:3.44E-42)
            if (r0 > r1) goto L30
        La:
            int r0 = UjDApXYJO.TZULWu.IPZ
            int r2 = r0 + 26
            r3 = 46
            if (r2 == r3) goto L22
            r3 = 230(0xe6, float:3.22E-43)
            if (r2 == r3) goto L1b
            r3 = 267(0x10b, float:3.74E-43)
            if (r2 == r3) goto L2b
            goto La
        L1b:
            int r2 = r0 >> 23
            r2 = r2 ^ 2248(0x8c8, float:3.15E-42)
        L1f:
            UjDApXYJO.TZULWu.IPZ = r2
            goto L2b
        L22:
            r2 = 25
            r3 = 8
            int r2 = androidx.camera.camera2.adapter.b0.x(r0, r2, r3, r0)
            goto L1f
        L2b:
            int r2 = UjDApXYJO.TZULWu.IPZ
            int r2 = r2 + r0
            int r2 = r2 + r0
            goto L1f
        L30:
            android.view.ActionMode r2 = r2.onWindowStartingActionMode(r3, r4)
            return r2
        L35:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: UjDApXYJO.TZULWu.onWindowStartingActionMode(android.view.ActionMode$Callback, int):android.view.ActionMode");
    }

    public synchronized void set(Activity activity) {
        int i;
        int i2;
        try {
            Window window = activity.getWindow();
            if (this.thEDfJ == window) {
                return;
            }
            clear();
            this.thEDfJ = window;
            if ((VZM ^ 9890) == 0) {
                this.GKlXXu = window.getCallback();
                window.setCallback(this);
                return;
            }
            if ((IPZ ^ 2456) == 0) {
                while (true) {
                    int i3 = VZM;
                    int i4 = i3 + 26;
                    if (i4 == 78) {
                        while (true) {
                            int i5 = VZM;
                            if (IPZ <= 2455) {
                                do {
                                    i = IPZ;
                                    i2 = i + 78;
                                    if (i2 == 61) {
                                        while (true) {
                                            IPZ = ((IPZ % 97) + i) ^ 3072;
                                        }
                                    }
                                } while (i2 != 164);
                                IPZ = (i + i) >> 52;
                            }
                            int i6 = i5 ^ 842;
                            if ((IPZ ^ 2456) != 0) {
                                while (true) {
                                    int i7 = IPZ;
                                    int i8 = i7 + 117;
                                    if (i8 == 67) {
                                        break;
                                    } else if (i8 == 79) {
                                        IPZ = ((i7 + i7) % 88) ^ 1210;
                                    }
                                }
                                while (true) {
                                    IPZ = ((IPZ ^ 2542) % 104) ^ 4237;
                                }
                            } else {
                                VZM = i6 % 38;
                            }
                        }
                    } else if (i4 == 270) {
                        VZM = (i3 + i3) ^ 4563;
                        if (IPZ > 2455) {
                        }
                    }
                }
            }
            while (true) {
                int i9 = IPZ;
                int i10 = i9 + 39;
                if (i10 == 84) {
                    IPZ = ((i9 ^ 3895) + i9) ^ 3268;
                } else if (i10 != 277) {
                }
                IPZ = (IPZ + i9) ^ 2297;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.view.Window.Callback
    public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        Window.Callback callback2 = this.GKlXXu;
        if (callback2 != null) {
            return callback2.onWindowStartingActionMode(callback);
        }
        return null;
    }

    @Override // android.view.Window.Callback
    public boolean onSearchRequested() {
        Window.Callback callback = this.GKlXXu;
        if (callback != null) {
            return callback.onSearchRequested();
        }
        return false;
    }
}

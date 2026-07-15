package com.braze.lrucache;

import androidx.transition.l0;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    public final g a;
    public final boolean[] b;
    public boolean c;
    public final /* synthetic */ f d;

    public d(f fVar, g gVar) {
        this.d = fVar;
        this.a = gVar;
        this.b = gVar.c ? null : new boolean[fVar.g];
    }

    public final OutputStream a() {
        FileOutputStream fileOutputStream;
        c cVar;
        f fVar = this.d;
        if (fVar.g <= 0) {
            l0.f(this.d.g, "Expected index 0 to be greater than 0 and less than the maximum value count of ");
            return null;
        }
        synchronized (fVar) {
            try {
                g gVar = this.a;
                if (gVar.d != this) {
                    throw new IllegalStateException();
                }
                if (!gVar.c) {
                    this.b[0] = true;
                }
                File fileA = gVar.a(0);
                try {
                    fileOutputStream = new FileOutputStream(fileA);
                } catch (FileNotFoundException unused) {
                    this.d.a.mkdirs();
                    try {
                        fileOutputStream = new FileOutputStream(fileA);
                    } catch (FileNotFoundException unused2) {
                        return f.q;
                    }
                }
                cVar = new c(this, fileOutputStream);
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }
}

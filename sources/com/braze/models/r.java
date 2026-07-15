package com.braze.models;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.SystemClock;
import android.util.Base64;
import androidx.camera.camera2.pipe.g1;
import com.adjust.sdk.network.ErrorCodes;
import com.caverock.androidsvg.SVGParseException;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.ExoTimeoutException;
import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.t0;
import j$.time.Clock;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r implements com.google.android.datatransport.g, com.google.android.datatransport.runtime.scheduling.persistence.d, com.google.android.exoplayer2.util.h, com.google.android.exoplayer2.util.g {
    public final /* synthetic */ int a;

    public static /* synthetic */ Clock b() {
        return Clock.VivifiedWrapper.convert(SystemClock.currentNetworkTimeClock());
    }

    public static /* synthetic */ void c(String str) {
        throw new NullPointerException(str);
    }

    public static /* synthetic */ void d(String str, float f) {
        throw new IllegalArgumentException(str + f);
    }

    public static /* synthetic */ void e(String str) throws SVGParseException {
        throw new SVGParseException(str);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.d
    /* JADX INFO: renamed from: apply */
    public Object mo0apply(Object obj) {
        switch (this.a) {
            case 6:
                Cursor cursorRawQuery = ((SQLiteDatabase) obj).rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
                try {
                    ArrayList arrayList = new ArrayList();
                    while (cursorRawQuery.moveToNext()) {
                        io.ktor.client.plugins.api.c cVarA = com.google.android.datatransport.runtime.i.a();
                        cVarA.L(cursorRawQuery.getString(1));
                        cVarA.c = com.google.android.datatransport.runtime.util.a.b(cursorRawQuery.getInt(2));
                        String string = cursorRawQuery.getString(3);
                        cVarA.b = string == null ? null : Base64.decode(string, 0);
                        arrayList.add(cVarA.n());
                        break;
                    }
                    return arrayList;
                } finally {
                    cursorRawQuery.close();
                }
            default:
                return Boolean.valueOf(((Cursor) obj).getCount() > 0);
        }
    }

    @Override // com.google.android.exoplayer2.util.h
    public void f(Object obj, com.google.android.exoplayer2.util.e eVar) {
        ((s0) obj).h(new t0(eVar));
    }

    @Override // com.google.android.exoplayer2.util.g
    public void invoke(Object obj) {
        switch (this.a) {
            case 9:
                ((s0) obj).n(new ExoPlaybackException(2, new ExoTimeoutException("Player release timed out."), ErrorCodes.MALFORMED_URL_EXCEPTION));
                return;
            case 10:
                ((s0) obj).A();
                return;
            case 11:
                throw g1.j(obj);
            case 12:
                throw g1.j(obj);
            case 13:
                throw g1.j(obj);
            case 14:
                throw g1.j(obj);
            case 15:
                throw g1.j(obj);
            case 16:
                throw g1.j(obj);
            case 17:
                throw g1.j(obj);
            case 18:
                throw g1.j(obj);
            case 19:
                throw g1.j(obj);
            case 20:
                throw g1.j(obj);
            case 21:
                throw g1.j(obj);
            case 22:
                throw g1.j(obj);
            case 23:
                throw g1.j(obj);
            case 24:
                throw g1.j(obj);
            case 25:
                throw g1.j(obj);
            case 26:
                throw g1.j(obj);
            case 27:
                throw g1.j(obj);
            case 28:
                throw g1.j(obj);
            default:
                throw g1.j(obj);
        }
    }

    public /* synthetic */ r(int i) {
        this.a = i;
    }

    @Override // com.google.android.datatransport.g
    public void a(Exception exc) {
    }
}

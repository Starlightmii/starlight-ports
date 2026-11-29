package nd;

import a0.r;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.text.TextUtils;
import android.util.Log;
import android.view.Choreographer;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.j;
import androidx.appcompat.widget.u3;
import androidx.core.view.h;
import androidx.view.e;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.oplus.drs.base.util.Supplier;
import com.oplus.drs.core.net.request.ConfigQueryRequest;
import com.oplus.drs.core.net.util.SerializationMode$Mode;
import com.oplus.drs.core.upload.AppServerDirectiveStore$DirectiveType;
import com.oplus.drs.core.upload.gate.n;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.oplus.ota.R;
import com.oplus.otaui.enterprise.ui.EnterpriseDownloadActivity;
import com.oppo.obus.common.configmetadata.core.entity.AreaConfig;
import com.oppo.obus.common.configmetadata.core.entity.common.MinCommonConfig;
import com.oppo.obus.common.configmetadata.core.enums.Area;
import com.platform.usercenter.network.header.HeaderConstant;
import hg.k;
import ic.f;
import io.protostuff.p;
import io.protostuff.q;
import io.protostuff.runtime.b1;
import io.protostuff.runtime.m0;
import io.protostuff.runtime.n0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.reflect.w;
import n8.g;
import okhttp3.MediaType;
import okhttp3.f0;
import okhttp3.i0;
import re.c;
import v8.d;
import v8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements u3, com.coui.animatekit.core.handler.a, r, q, Supplier {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile b f11911b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f11912a;

    public /* synthetic */ b(Object obj) {
        this.f11912a = obj;
    }

    public static String j() {
        Area areaR = k.r(k.w());
        MinCommonConfig minCommonConfig = x8.b.c.f2627g;
        if (minCommonConfig != null) {
            minCommonConfig.getDefaultHost();
        }
        d.e("DrsNetwork", "Using local fallback domain");
        return c.k0((String) c9.b.f2882a.get(areaR.toString().toUpperCase()));
    }

    public static b k() {
        if (f11911b == null) {
            synchronized (b.class) {
                try {
                    if (f11911b == null) {
                        f11911b = new b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f11911b;
    }

    public static String l(String str) {
        return e.D("last_seen_", str);
    }

    public static h9.b n(Cursor cursor) {
        h9.b bVar = new h9.b();
        bVar.c = -1L;
        bVar.d = -1L;
        bVar.f9570a = cursor.getLong(cursor.getColumnIndexOrThrow("day_start_ms"));
        bVar.f9571b = cursor.getString(cursor.getColumnIndexOrThrow(ClientDataEntity.COL_APP_ID));
        bVar.c = cursor.getLong(cursor.getColumnIndexOrThrow("cache_count"));
        bVar.d = cursor.getLong(cursor.getColumnIndexOrThrow("upload_count"));
        bVar.f9572e = cursor.getInt(cursor.getColumnIndexOrThrow("channel"));
        int columnIndex = cursor.getColumnIndex("app_version");
        if (columnIndex >= 0) {
            bVar.f9573f = cursor.getString(columnIndex);
        }
        bVar.f9574g = cursor.getLong(cursor.getColumnIndexOrThrow(ClientDataEntity.COL_CREATE_TIME));
        bVar.f9575h = cursor.getLong(cursor.getColumnIndexOrThrow(ClientDataEntity.COL_UPDATE_TIME));
        return bVar;
    }

    @Override // io.protostuff.q
    public void a(Object obj) {
    }

    @Override // io.protostuff.q
    public Class b() {
        return Object.class;
    }

    public synchronized void c(String str) {
        if (str != null) {
            if (!str.isEmpty()) {
                ((w8.b) this.f11912a).g("until_".concat(str));
                ((w8.b) this.f11912a).g("reason_".concat(str));
                ((w8.b) this.f11912a).g("type_".concat(str));
                ((w8.b) this.f11912a).g("retry_count_".concat(str));
                ((w8.b) this.f11912a).g(l(str));
            }
        }
    }

    @Override // io.protostuff.q
    public void d(io.protostuff.b bVar, Object obj) {
        ((m0) obj).f10090a = b1.i(bVar, this, (n0) this.f11912a);
    }

    public AreaConfig e(ConfigQueryRequest configQueryRequest) throws Exception {
        String strJ;
        String str;
        if (!n.d(q8.a.f12647a).b()) {
            d.e("DrsNetwork", "Get-config: gate blocked, shouldn't get config");
            return null;
        }
        if (l.c("drs.test.domain.enable")) {
            HashMap map = c9.b.f2882a;
            strJ = c.k0("`||x{2''|m{|%|zikc&\u007fifqgd&kge");
        } else {
            strJ = j();
        }
        SerializationMode$Mode serializationMode$ModeB = c.B();
        d.j("DrsNetwork", "Get-config using serialization mode: " + serializationMode$ModeB);
        try {
            String strJ2 = ((com.google.gson.b) this.f11912a).j(configQueryRequest);
            d.j("DrsNetwork", "Get-config request: " + configQueryRequest);
            String str2 = "Get-config body(json): " + strJ2;
            if (d.c()) {
                d.d(2, "DrsNetwork", str2, null);
            }
            i0 i0VarI = w.i(strJ2, MediaType.parse(HeaderConstant.HEAD_V_APPLICATION_JSON));
            if (serializationMode$ModeB == SerializationMode$Mode.JSON) {
                str = "json-gzip";
                d.j("DrsNetwork", "Get-config: Content-Type=application/json, Accept-Format=json-gzip");
            } else {
                str = "pb-gzip";
                d.j("DrsNetwork", "Get-config: Content-Type=application/json, Accept-Format=pb-gzip");
            }
            String strConcat = strJ.concat("/v3/config/union/query");
            d.f("DrsNetwork", "Get-config URL: " + strConcat);
            com.oplus.ota.enterprise.download.b bVar = new com.oplus.ota.enterprise.download.b();
            bVar.j(strConcat);
            bVar.e(i0VarI);
            bVar.c("X-Accept-Format", str);
            f0 f0VarB = bVar.b();
            long jCurrentTimeMillis = System.currentTimeMillis();
            x9.a aVarA = v9.c.a(f0VarB);
            d.e("DrsNetwork", "Get-config network took " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms, code=" + Integer.valueOf(aVarA.f13595a) + ", httpCode=" + Integer.valueOf(aVarA.c));
            StringBuilder sb2 = new StringBuilder("Get-config result detail: ");
            sb2.append(aVarA);
            d.f("DrsNetwork", sb2.toString());
            Exception exc = aVarA.f13597e;
            if (exc != null) {
                d.k("DrsNetwork", "Get-config exception: " + v8.c.a(exc));
            }
            return aVarA.f13596b;
        } catch (Exception e3) {
            d.i("DrsNetwork", "Get-config FAILED: " + v8.c.a(e3));
            d.g("DrsNetwork", "Get-config FAILED stack", e3);
            throw e3;
        }
    }

    @Override // io.protostuff.q
    public void f(p pVar, Object obj) {
        b1.o(pVar, obj, (n0) this.f11912a);
    }

    @Override // com.coui.animatekit.core.handler.a
    public void g(final com.coui.animatekit.core.handler.c cVar) {
        ((Choreographer) this.f11912a).postFrameCallback(new Choreographer.FrameCallback() { // from class: com.coui.animatekit.core.handler.d
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j2) {
                c cVar2 = cVar;
                int i9 = 0;
                cVar2.f3169e = false;
                long j3 = cVar2.f3168b;
                ArrayList arrayList = cVar2.c;
                if (j2 <= j3) {
                    if (Log.isLoggable("AnimateKit", 5) || Log.isLoggable("AnimationHandler", 5)) {
                        long j4 = cVar2.f3168b;
                        boolean z10 = cVar2.f3169e;
                        int size = arrayList.size();
                        int iIdentityHashCode = System.identityHashCode(cVar2);
                        StringBuilder sbK = dc.a.k("onFrame: stale timestamp -> reschedule frameTimeNs=", j2, " lastFrameTimeNs=");
                        sbK.append(j4);
                        sbK.append(" scheduled=");
                        sbK.append(z10);
                        sbK.append(" callbackCount=");
                        sbK.append(size);
                        sbK.append(" handlerId=");
                        sbK.append(iIdentityHashCode);
                        Log.w("AnimationHandler", sbK.toString());
                    }
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    cVar2.b();
                    return;
                }
                cVar2.f3168b = j2;
                ArrayList<b> arrayList2 = new ArrayList(arrayList);
                if (Log.isLoggable("AnimateKit", 3) || Log.isLoggable("AnimationHandler", 3)) {
                    Log.d("AnimationHandler", "onFrame: begin handlerId=" + System.identityHashCode(cVar2) + " frameTimeNs=" + j2 + " callbackCount=" + arrayList2.size());
                }
                for (b bVar : arrayList2) {
                    if (bVar.doAnimationFrame(j2)) {
                        arrayList.remove(bVar);
                        i9++;
                    }
                }
                Iterator it = new ArrayList(cVar2.d).iterator();
                if (it.hasNext()) {
                    throw e.e(it);
                }
                if (!arrayList.isEmpty()) {
                    if (Log.isLoggable("AnimateKit", 3) || Log.isLoggable("AnimationHandler", 3)) {
                        StringBuilder sbT = e.t("onFrame: end -> schedule next handlerId=", System.identityHashCode(cVar2), " remaining=", arrayList.size(), " finished=");
                        sbT.append(i9);
                        Log.d("AnimationHandler", sbT.toString());
                    }
                    cVar2.b();
                    return;
                }
                if (Log.isLoggable("AnimateKit", 3) || Log.isLoggable("AnimationHandler", 3)) {
                    Log.d("AnimationHandler", "onFrame: end -> idle handlerId=" + System.identityHashCode(cVar2) + " finished=" + i9);
                }
            }
        });
    }

    @Override // com.oplus.drs.base.util.Supplier, lf.a
    public Object get() {
        return (h) ((n9.b) this.f11912a).f11895b;
    }

    public x9.a h(ConfigQueryRequest configQueryRequest) {
        String strJ;
        String str;
        if (!n.d(q8.a.f12647a).b()) {
            d.e("DrsNetwork", "Get-config-raw: gate blocked, shouldn't get config");
            return x9.a.a(5);
        }
        if (l.c("drs.test.domain.enable")) {
            HashMap map = c9.b.f2882a;
            strJ = c.k0("`||x{2''|m{|%|zikc&\u007fifqgd&kge");
        } else {
            strJ = j();
        }
        SerializationMode$Mode serializationMode$ModeB = c.B();
        d.j("DrsNetwork", "Get-config-raw using serialization mode: " + serializationMode$ModeB);
        try {
            String strJ2 = ((com.google.gson.b) this.f11912a).j(configQueryRequest);
            d.j("DrsNetwork", "Get-config-raw request: " + configQueryRequest);
            String str2 = "Get-config-raw body(json): " + strJ2;
            if (d.c()) {
                d.d(2, "DrsNetwork", str2, null);
            }
            i0 i0VarI = w.i(strJ2, MediaType.parse(HeaderConstant.HEAD_V_APPLICATION_JSON));
            if (serializationMode$ModeB == SerializationMode$Mode.JSON) {
                str = "json-gzip";
                d.j("DrsNetwork", "Get-config-raw: Content-Type=application/json, Accept-Format=json-gzip");
            } else {
                str = "pb-gzip";
                d.j("DrsNetwork", "Get-config-raw: Content-Type=application/json, Accept-Format=pb-gzip");
            }
            String strConcat = strJ.concat("/v3/config/union/query");
            d.f("DrsNetwork", "Get-config-raw URL: " + strConcat);
            com.oplus.ota.enterprise.download.b bVar = new com.oplus.ota.enterprise.download.b();
            bVar.j(strConcat);
            bVar.e(i0VarI);
            bVar.c("X-Accept-Format", str);
            f0 f0VarB = bVar.b();
            long jCurrentTimeMillis = System.currentTimeMillis();
            x9.a aVarA = v9.c.a(f0VarB);
            d.e("DrsNetwork", "Get-config-raw network took " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms, code=" + Integer.valueOf(aVarA.f13595a) + ", httpCode=" + Integer.valueOf(aVarA.c));
            StringBuilder sb2 = new StringBuilder("Get-config-raw result detail: ");
            sb2.append(aVarA);
            d.f("DrsNetwork", sb2.toString());
            return aVarA;
        } catch (Exception e3) {
            d.i("DrsNetwork", "Get-config-raw FAILED: " + v8.c.a(e3));
            d.g("DrsNetwork", "Get-config-raw FAILED stack", e3);
            return new x9.a(4, null, 0, e3, false, 0L);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0043  */
    public synchronized com.oplus.drs.core.upload.a i(String str) {
        AppServerDirectiveStore$DirectiveType appServerDirectiveStore$DirectiveType;
        if (str != null) {
            if (!str.isEmpty()) {
                long jB = ((w8.b) this.f11912a).b("until_".concat(str), 0L);
                if (jB <= 0) {
                    return com.oplus.drs.core.upload.a.f7544e;
                }
                int i9 = ((w8.b) this.f11912a).f13530a.getInt("type_".concat(str), -1);
                AppServerDirectiveStore$DirectiveType appServerDirectiveStore$DirectiveType2 = AppServerDirectiveStore$DirectiveType.REJECTED;
                if (i9 == appServerDirectiveStore$DirectiveType2.ordinal()) {
                    appServerDirectiveStore$DirectiveType = appServerDirectiveStore$DirectiveType2;
                } else {
                    AppServerDirectiveStore$DirectiveType appServerDirectiveStore$DirectiveType3 = AppServerDirectiveStore$DirectiveType.BACKOFF;
                    if (i9 == appServerDirectiveStore$DirectiveType3.ordinal()) {
                        appServerDirectiveStore$DirectiveType = appServerDirectiveStore$DirectiveType3;
                    } else {
                        appServerDirectiveStore$DirectiveType = appServerDirectiveStore$DirectiveType2;
                    }
                }
                if (appServerDirectiveStore$DirectiveType == appServerDirectiveStore$DirectiveType2) {
                    d.k("AppServerDirectiveStore", "Stale REJECTED directive cleared (feature disabled): appId=" + str + ", until=" + jB);
                    c(str);
                    return com.oplus.drs.core.upload.a.f7544e;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis < jB) {
                    if (appServerDirectiveStore$DirectiveType == AppServerDirectiveStore$DirectiveType.BACKOFF) {
                        String strL = l(str);
                        w8.b bVar = (w8.b) this.f11912a;
                        long jB2 = bVar.b(strL, 0L);
                        if (jB2 <= 0) {
                            bVar.e(l(str), jCurrentTimeMillis);
                        } else {
                            bVar.e(l(str), jCurrentTimeMillis);
                            if (jCurrentTimeMillis - jB2 > 7200000) {
                            }
                        }
                    }
                    return new com.oplus.drs.core.upload.a(appServerDirectiveStore$DirectiveType, jB, jB - jCurrentTimeMillis, ((w8.b) this.f11912a).f13530a.getInt("retry_count_".concat(str), 0));
                }
                c(str);
                return com.oplus.drs.core.upload.a.f7544e;
            }
        }
        return com.oplus.drs.core.upload.a.f7544e;
    }

    public void m(float f3) {
        int i9 = (int) f3;
        COUISwitch cOUISwitch = (COUISwitch) this.f11912a;
        cOUISwitch.setCircleTranslation(i9);
        int i10 = cOUISwitch.C0;
        if (i10 > 0) {
            float fMax = Math.max(0, Math.min(i10, i9));
            float f10 = cOUISwitch.k() ? 1.0f - (fMax / cOUISwitch.C0) : fMax / cOUISwitch.C0;
            cOUISwitch.setInnerCircleAlpha(1.0f - f10);
            cOUISwitch.setBarColor(u.a.b(cOUISwitch.R0, cOUISwitch.Q0, f10));
        }
    }

    @Override // io.protostuff.q
    public Object newMessage() {
        throw new UnsupportedOperationException();
    }

    public void o(String str, AppServerDirectiveStore$DirectiveType appServerDirectiveStore$DirectiveType, int i9, long j2, int i10) {
        if (str == null || str.isEmpty()) {
            return;
        }
        if (j2 <= 0) {
            j2 = 86400000;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() + j2;
        String strConcat = "until_".concat(str);
        w8.b bVar = (w8.b) this.f11912a;
        bVar.e(strConcat, jCurrentTimeMillis);
        bVar.putInt("reason_".concat(str), i9);
        bVar.putInt("type_".concat(str), appServerDirectiveStore$DirectiveType.ordinal());
        bVar.putInt("retry_count_".concat(str), Math.max(0, i10));
        bVar.e(l(str), System.currentTimeMillis());
        d.k("AppServerDirectiveStore", "recordDirective: appId=" + str + ", directiveType=" + appServerDirectiveStore$DirectiveType + ", reasonCode=" + i9 + ", retryCount=" + i10 + ", untilMs=" + jCurrentTimeMillis);
    }

    public void p(int i9, EnterpriseDownloadActivity enterpriseDownloadActivity) {
        j jVarA;
        j jVar = (j) this.f11912a;
        if (jVar != null && jVar.isShowing()) {
            n8.l.c("EnterpriseOTADialogHelper", "isShowing, dismiss firstly");
            ((j) this.f11912a).dismiss();
        }
        j jVarA2 = null;
        w1.e eVar = enterpriseDownloadActivity != null ? new w1.e(enterpriseDownloadActivity, R.style.DarkDialogStyle, 2131820878) : null;
        if (eVar == null) {
            n8.l.c("EnterpriseOTADialogHelper", "builder is null, so return null!");
        } else if (i9 == 1) {
            String str = String.format(enterpriseDownloadActivity.getResources().getString(R.string.notify_at_low_storage_one), g.Y(enterpriseDownloadActivity, new f(enterpriseDownloadActivity).g("ab_update_need_size", 0L)));
            if (g.t1(enterpriseDownloadActivity)) {
                eVar.C(str);
                eVar.A(R.string.button_at_low_storage, new a(enterpriseDownloadActivity, i9, 0));
                eVar.v(R.string.OK, new a(enterpriseDownloadActivity, i9, 0));
                jVarA = eVar.a();
            } else {
                eVar.C(str);
                eVar.v(R.string.OK, new a(enterpriseDownloadActivity, i9, 0));
                jVarA = eVar.a();
            }
            jVarA2 = jVarA;
        } else if (i9 != 2) {
            n8.l.c("EnterpriseOTADialogHelper", "Id does not belong to AlertDialog !!");
        } else {
            eVar.B(R.string.local_update_wait_install);
            eVar.v(R.string.OK, new a(enterpriseDownloadActivity, i9, 0));
            jVarA2 = eVar.a();
        }
        this.f11912a = jVarA2;
        if (jVarA2 == null) {
            n8.l.c("EnterpriseOTADialogHelper", "Alert Dialog is null");
            return;
        }
        jVarA2.show();
        TextView textView = (TextView) ((j) this.f11912a).findViewById(android.R.id.message);
        if (textView != null) {
            textView.setGravity(17);
        }
    }

    @Override // a0.r
    public boolean perform(View view, a0.j jVar) {
        int currentItem = ((COUIViewPager2) view).getCurrentItem() + 1;
        COUIViewPager2 cOUIViewPager2 = (COUIViewPager2) ((ta.b) this.f11912a).f13183e;
        if (cOUIViewPager2.f4834y) {
            cOUIViewPager2.c(currentItem);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x00c3 A[DONT_GENERATE, EXC_TOP_SPLITTER, PHI: r9
      0x00c3: PHI (r9v2 android.database.sqlite.SQLiteStatement) = (r9v1 android.database.sqlite.SQLiteStatement), (r9v4 android.database.sqlite.SQLiteStatement) binds: [B:44:0x00f9, B:32:0x00c1] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00f6 A[DONT_GENERATE, EXC_TOP_SPLITTER, SYNTHETIC] */
    public void q(String str, long j2, int i9, HashMap map, Map map2) {
        SQLiteStatement sQLiteStatement;
        SQLiteStatement sQLiteStatementCompileStatement;
        Map map3 = map2;
        if (map.isEmpty()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        SQLiteDatabase writableDatabase = ((com.oplus.nearx.track.internal.db.c) this.f11912a).getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            SQLiteStatement sQLiteStatementCompileStatement2 = writableDatabase.compileStatement("INSERT OR IGNORE INTO biz_track_daily_stats (day_start_ms, app_id, cache_count, upload_count,  channel, app_version, create_time, update_time) VALUES (?, ?, -1, -1, ?, NULL, ?, ?)");
            try {
                sQLiteStatementCompileStatement = writableDatabase.compileStatement(str);
                try {
                    for (Map.Entry entry : map.entrySet()) {
                        String str2 = (String) entry.getKey();
                        Long l4 = (Long) entry.getValue();
                        if (!TextUtils.isEmpty(str2) && l4 != null) {
                            if (l4.longValue() > 0) {
                                String str3 = map3 != null ? (String) map3.get(str2) : null;
                                sQLiteStatementCompileStatement2.clearBindings();
                                sQLiteStatementCompileStatement2.bindLong(1, j2);
                                sQLiteStatementCompileStatement2.bindString(2, str2);
                                long j3 = i9;
                                sQLiteStatementCompileStatement2.bindLong(3, j3);
                                sQLiteStatementCompileStatement2.bindLong(4, jCurrentTimeMillis);
                                sQLiteStatementCompileStatement2.bindLong(5, jCurrentTimeMillis);
                                sQLiteStatementCompileStatement2.executeInsert();
                                sQLiteStatementCompileStatement.clearBindings();
                                sQLiteStatementCompileStatement.bindLong(1, l4.longValue());
                                sQLiteStatementCompileStatement.bindLong(2, l4.longValue());
                                sQLiteStatementCompileStatement.bindLong(3, j3);
                                if (str3 == null) {
                                    str3 = "";
                                }
                                sQLiteStatementCompileStatement.bindString(4, str3);
                                sQLiteStatementCompileStatement.bindLong(5, jCurrentTimeMillis);
                                sQLiteStatementCompileStatement.bindLong(6, j2);
                                sQLiteStatementCompileStatement.bindString(7, str2);
                                sQLiteStatementCompileStatement.executeUpdateDelete();
                            }
                        }
                        map3 = map2;
                    }
                    writableDatabase.setTransactionSuccessful();
                    if (sQLiteStatementCompileStatement2 != null) {
                        try {
                            sQLiteStatementCompileStatement2.close();
                        } catch (Throwable unused) {
                        }
                    }
                    if (sQLiteStatementCompileStatement != null) {
                    }
                } catch (Throwable th) {
                    th = th;
                    sQLiteStatement = sQLiteStatementCompileStatement2;
                    try {
                        d.d(5, "BizTrackDailyStatsDao", "upsertBatch failed: dayStartMs=" + j2 + ", size=" + map.size(), th);
                    } finally {
                        if (sQLiteStatement != null) {
                            try {
                                sQLiteStatement.close();
                            } catch (Throwable unused2) {
                            }
                        }
                        if (sQLiteStatementCompileStatement != null) {
                            try {
                                sQLiteStatementCompileStatement.close();
                            } catch (Throwable unused3) {
                            }
                        }
                        try {
                            writableDatabase.endTransaction();
                        } catch (Throwable unused4) {
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                sQLiteStatement = sQLiteStatementCompileStatement2;
                sQLiteStatementCompileStatement = null;
                d.d(5, "BizTrackDailyStatsDao", "upsertBatch failed: dayStartMs=" + j2 + ", size=" + map.size(), th);
            }
        } catch (Throwable th3) {
            th = th3;
            sQLiteStatement = null;
        }
    }

    public b(int i9, boolean z10) {
        switch (i9) {
            case 12:
                this.f11912a = new com.google.gson.b();
                break;
            default:
                Choreographer choreographer = Choreographer.getInstance();
                kotlin.jvm.internal.j.f(choreographer, "getInstance()");
                this.f11912a = choreographer;
                break;
        }
    }

    public b(Context context) {
        this.f11912a = w8.b.a(context == null ? q8.a.f12648b : context, "upload_app_blocklist");
    }

    public b(int i9) {
        this.f11912a = new HashMap(hd.q.f(i9));
    }
}

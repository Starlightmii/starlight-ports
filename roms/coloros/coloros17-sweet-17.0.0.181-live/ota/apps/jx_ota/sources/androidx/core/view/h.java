package androidx.core.view;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.gson.JsonIOException;
import com.heytap.msp.okipc.Constants;
import com.oplus.drs.core.provider.DcsCompatEventConverter;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.oplus.otaui.activity.AppointmentActivity;
import io.protostuff.ProtostuffException;
import io.protostuff.runtime.q1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Result;

/* JADX INFO: loaded from: classes.dex */
public final class h implements a5.a, com.google.gson.internal.i, io.protostuff.q, sd.c, w, retrofit2.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f1387a;

    public /* synthetic */ h(Object obj) {
        this.f1387a = obj;
    }

    public static HashMap j(SQLiteDatabase sQLiteDatabase, Set set) {
        HashMap map = new HashMap();
        if (set.isEmpty()) {
            return map;
        }
        ArrayList arrayList = new ArrayList(set);
        int i9 = 0;
        while (i9 < arrayList.size()) {
            int i10 = i9 + Constants.STATUS_INTER_ERROR;
            List listSubList = arrayList.subList(i9, Math.min(i10, arrayList.size()));
            StringBuilder sb2 = new StringBuilder("SELECT * FROM event_rules WHERE appId IN (");
            int i11 = 0;
            while (i11 < listSubList.size()) {
                sb2.append(i11 == 0 ? "?" : ",?");
                i11++;
            }
            sb2.append(")");
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery(sb2.toString(), (String[]) listSubList.toArray(new String[0]));
            while (cursorRawQuery.moveToNext()) {
                try {
                    h9.d dVar = new h9.d();
                    dVar.f9597a = cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("appId"));
                    dVar.f9598b = cursorRawQuery.getLong(cursorRawQuery.getColumnIndexOrThrow("event_key_long"));
                    dVar.c = cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("eventGroup"));
                    dVar.d = cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow(DcsCompatEventConverter.EVT_EVENT_ID));
                    dVar.f9599e = cursorRawQuery.getInt(cursorRawQuery.getColumnIndexOrThrow("acceptNetType"));
                    dVar.f9600f = cursorRawQuery.getInt(cursorRawQuery.getColumnIndexOrThrow("headSwitch"));
                    dVar.f9601g = cursorRawQuery.getInt(cursorRawQuery.getColumnIndexOrThrow("eventLevel"));
                    dVar.f9602h = cursorRawQuery.getInt(cursorRawQuery.getColumnIndexOrThrow("uploadType"));
                    dVar.f9603i = cursorRawQuery.getInt(cursorRawQuery.getColumnIndexOrThrow(ClientDataEntity.COL_STATUS));
                    dVar.f9605k = cursorRawQuery.getInt(cursorRawQuery.getColumnIndexOrThrow("v"));
                    dVar.f9606l = cursorRawQuery.getLong(cursorRawQuery.getColumnIndexOrThrow("updated_at"));
                    dVar.f9604j = cursorRawQuery.getInt(cursorRawQuery.getColumnIndexOrThrow("sample_rate"));
                    map.put(dVar.f9597a + "#" + dVar.c + "#" + dVar.d, dVar);
                } catch (Throwable th) {
                    cursorRawQuery.close();
                    throw th;
                }
            }
            cursorRawQuery.close();
            i9 = i10;
        }
        return map;
    }

    @Override // io.protostuff.q
    public /* bridge */ /* synthetic */ void a(Object obj) {
    }

    @Override // io.protostuff.q
    public Class b() {
        return Map.Entry.class;
    }

    @Override // a5.a
    public void c(a5.b bVar) {
        Exception excA = bVar.a();
        kotlinx.coroutines.i iVar = (kotlinx.coroutines.i) this.f1387a;
        if (excA == null) {
            iVar.resumeWith(Result.m48constructorimpl(bVar.b()));
        } else {
            iVar.resumeWith(Result.m48constructorimpl(kotlin.d.a(excA)));
        }
    }

    @Override // retrofit2.j
    public Object convert(Object obj) {
        return Optional.ofNullable(((retrofit2.j) this.f1387a).convert((okhttp3.m0) obj));
    }

    @Override // io.protostuff.q
    public void d(io.protostuff.b bVar, Object obj) throws ProtostuffException {
        io.protostuff.k kVar = (io.protostuff.k) ((Map.Entry) obj);
        int i9 = bVar.i();
        boolean z10 = false;
        Object objG = null;
        while (i9 != 0) {
            io.protostuff.m mVar = (io.protostuff.m) this.f1387a;
            if (i9 != 1) {
                if (i9 != 2) {
                    throw new ProtostuffException("The map was incorrectly serialized.");
                }
                if (z10) {
                    throw new ProtostuffException("The map was incorrectly serialized.");
                }
                ((q1) mVar).d.i(bVar, kVar, objG);
                z10 = true;
            } else {
                if (objG != null) {
                    throw new ProtostuffException("The map was incorrectly serialized.");
                }
                objG = ((q1) mVar).d.g(bVar, kVar);
            }
            i9 = bVar.i();
        }
        if (objG == null) {
            kVar.f10000a.put(null, z10 ? kVar.f10001b : null);
        } else {
            if (z10) {
                return;
            }
            kVar.f10000a.put(objG, null);
        }
    }

    public HashMap e() {
        HashMap map = new HashMap();
        Cursor cursorRawQuery = ((com.oplus.nearx.track.internal.db.c) this.f1387a).getReadableDatabase().rawQuery("SELECT appId, MIN(v) AS min_v, COUNT(DISTINCT v) AS version_count FROM event_rules GROUP BY appId", null);
        while (cursorRawQuery.moveToNext()) {
            try {
                String string = cursorRawQuery.getString(0);
                int i9 = cursorRawQuery.getInt(1);
                int i10 = cursorRawQuery.getInt(2);
                if (string != null) {
                    if (i10 > 1) {
                        v8.d.k("EventRulesDao", "Detected multi-version event rules for appId=" + string + ", versionCount=" + i10 + ", using MIN(v)=" + i9);
                    }
                    map.put(string, Integer.valueOf(i9));
                }
            } catch (Throwable th) {
                cursorRawQuery.close();
                throw th;
            }
        }
        cursorRawQuery.close();
        return map;
    }

    @Override // io.protostuff.q
    public void f(io.protostuff.p pVar, Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        io.protostuff.m mVar = (io.protostuff.m) this.f1387a;
        if (key != null) {
            ((q1) mVar).d.h(pVar, entry.getKey());
        }
        if (entry.getValue() != null) {
            ((q1) mVar).d.j(pVar, entry.getValue());
        }
    }

    public h9.d g(String str, String str2, String str3) {
        h9.d dVar;
        Cursor cursorQuery = ((com.oplus.nearx.track.internal.db.c) this.f1387a).getReadableDatabase().query("event_rules", new String[]{"appId", "event_key_long", "eventGroup", DcsCompatEventConverter.EVT_EVENT_ID, "acceptNetType", "headSwitch", "eventLevel", "uploadType", ClientDataEntity.COL_STATUS, "v", "updated_at", "sample_rate"}, "appId=? AND eventGroup=? AND eventId=?", new String[]{str, str2, str3}, null, null, null);
        try {
            if (cursorQuery.moveToFirst()) {
                dVar = new h9.d();
                dVar.f9597a = cursorQuery.getString(0);
                dVar.f9598b = cursorQuery.getLong(1);
                dVar.c = cursorQuery.getString(2);
                dVar.d = cursorQuery.getString(3);
                dVar.f9599e = cursorQuery.getInt(4);
                dVar.f9600f = cursorQuery.getInt(5);
                dVar.f9601g = cursorQuery.getInt(6);
                dVar.f9602h = cursorQuery.getInt(7);
                dVar.f9603i = cursorQuery.getInt(8);
                dVar.f9605k = cursorQuery.getInt(9);
                dVar.f9606l = cursorQuery.getLong(10);
                dVar.f9604j = cursorQuery.getInt(11);
                cursorQuery.close();
            } else {
                cursorQuery.close();
                dVar = null;
            }
            if (dVar != null) {
                return dVar;
            }
            return null;
        } catch (Throwable th) {
            cursorQuery.close();
            throw th;
        }
    }

    @Override // sd.c
    public void h() {
        AppointmentActivity appointmentActivity = (AppointmentActivity) this.f1387a;
        o9.e eVarK0 = appointmentActivity.k0();
        if (eVarK0 != null) {
            eVarK0.i0();
        }
        appointmentActivity.v0();
    }

    @Override // sd.c
    public void i() {
    }

    public void k(int i9) {
        com.oplus.drs.core.upload.upload.l lVar = (com.oplus.drs.core.upload.upload.l) this.f1387a;
        if (i9 == 2) {
            lVar.h();
            return;
        }
        lVar.getClass();
        if (i9 == 1) {
            v8.d.j("UploadPipelineV2", "onDataIngested: PSEUDO ignored (periodic scheduler only)");
        }
    }

    @Override // com.google.gson.internal.i
    public Object l() {
        throw new JsonIOException((String) this.f1387a);
    }

    @Override // sd.c
    public void m() {
        AppointmentActivity appointmentActivity = (AppointmentActivity) this.f1387a;
        o9.e eVarK0 = appointmentActivity.k0();
        if (eVarK0 != null) {
            eVarK0.i0();
        }
        appointmentActivity.v0();
    }

    @Override // io.protostuff.q
    public Object newMessage() {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.core.view.w
    public n1 onApplyWindowInsets(View view, n1 n1Var) {
        p.b bVar;
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f1387a;
        if (!androidx.core.util.b.a(coordinatorLayout.f1340u, n1Var)) {
            coordinatorLayout.f1340u = n1Var;
            boolean z10 = n1Var.d() > 0;
            coordinatorLayout.f1341v = z10;
            coordinatorLayout.setWillNotDraw(!z10 && coordinatorLayout.getBackground() == null);
            if (!n1Var.f1401a.k()) {
                int childCount = coordinatorLayout.getChildCount();
                for (int i9 = 0; i9 < childCount; i9++) {
                    View childAt = coordinatorLayout.getChildAt(i9);
                    WeakHashMap weakHashMap = t0.f1408a;
                    if (e0.b(childAt) && (bVar = ((p.e) childAt.getLayoutParams()).f12474a) != null) {
                        n1Var = bVar.onApplyWindowInsets(coordinatorLayout, childAt, n1Var);
                        if (n1Var.f1401a.k()) {
                            break;
                        }
                    }
                }
            }
            coordinatorLayout.requestLayout();
        }
        return n1Var;
    }
}

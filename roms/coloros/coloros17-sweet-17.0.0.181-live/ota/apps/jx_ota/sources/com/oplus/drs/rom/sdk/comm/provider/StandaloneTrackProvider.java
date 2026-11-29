package com.oplus.drs.rom.sdk.comm.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import com.heytap.msp.okipc.Constants;
import com.oplus.drs.core.model.OTrackEvent;
import com.oplus.drs.rom.sdk.comm.log.c;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
import sb.a;
import xa.d;

/* JADX INFO: loaded from: classes.dex */
public class StandaloneTrackProvider extends ContentProvider {
    public static ArrayList a(byte[] bArr) {
        OTrackEvent oTrackEventFromJson;
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(new String(bArr, StandardCharsets.UTF_8));
            for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i9);
                if (jSONObjectOptJSONObject != null && (oTrackEventFromJson = OTrackEvent.fromJson(jSONObjectOptJSONObject.toString())) != null) {
                    arrayList.add(oTrackEventFromJson);
                }
            }
        } catch (Throwable th) {
            c.c("DRS_SDK_COMM_StandaloneTrackProvider", "parseEvents failed", th, new Object[0]);
        }
        return arrayList;
    }

    @Override // android.content.ContentProvider
    public final Bundle call(String str, String str2, Bundle bundle) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!"support".equals(str)) {
            c.g("DRS_SDK_COMM_StandaloneTrackProvider", "call: unsupported method=%s", null, str);
            return null;
        }
        boolean z10 = d.f13611a.get() != null;
        c.b("DRS_SDK_COMM_StandaloneTrackProvider", "call(support): consumerReady=%s", Boolean.valueOf(z10));
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("support", z10);
        return bundle2;
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        String lastPathSegment = uri.getLastPathSegment();
        if (!"track".equals(lastPathSegment)) {
            c.g("DRS_SDK_COMM_StandaloneTrackProvider", "unsupported path=%s", null, lastPathSegment);
            return null;
        }
        if (contentValues == null) {
            return null;
        }
        byte[] asByteArray = contentValues.getAsByteArray(Constants.BODY);
        String asString = contentValues.getAsString("requestId");
        boolean zA = false;
        if (asByteArray == null || asByteArray.length == 0) {
            c.g("DRS_SDK_COMM_StandaloneTrackProvider", "empty body, reject", null, new Object[0]);
            return null;
        }
        if (((a) d.f13611a.get()) == null) {
            c.c("DRS_SDK_COMM_StandaloneTrackProvider", "StandaloneEventConsumer NOT ready, reject insert, len=%s (caller should fallback to DB)", null, Integer.valueOf(asByteArray.length));
            return null;
        }
        try {
            ArrayList arrayListA = a(asByteArray);
            if (arrayListA.isEmpty()) {
                c.g("DRS_SDK_COMM_StandaloneTrackProvider", "parseEvents got empty list, reject, requestId=%s", null, asString);
                return null;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                zA = a.a(arrayListA);
            } catch (Throwable th) {
                c.c("DRS_SDK_COMM_StandaloneTrackProvider", "consumer.consume threw, events=%s, reqId=%s, costMs=%s", th, Integer.valueOf(arrayListA.size()), asString, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            }
            if (zA) {
                c.b("DRS_SDK_COMM_StandaloneTrackProvider", "insert ok: events=%s, reqId=%s, costMs=%s", Integer.valueOf(arrayListA.size()), asString, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                return uri;
            }
            c.g("DRS_SDK_COMM_StandaloneTrackProvider", "consumer rejected events (count=%s, requestId=%s, costMs=%s)", null, Integer.valueOf(arrayListA.size()), asString, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            return null;
        } catch (Throwable th2) {
            c.c("DRS_SDK_COMM_StandaloneTrackProvider", "parseEvents failed, reject", th2, new Object[0]);
            return null;
        }
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        c.e("DRS_SDK_COMM_StandaloneTrackProvider", "onCreate: pid=%s, uid=%s", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myUid()));
        return true;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}

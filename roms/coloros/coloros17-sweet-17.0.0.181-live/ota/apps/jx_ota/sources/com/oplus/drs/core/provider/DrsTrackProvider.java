package com.oplus.drs.core.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import com.oplus.drs.core.model.OTrackEvent;
import hg.k;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import t8.a;
import v8.d;

/* JADX INFO: loaded from: classes.dex */
public class DrsTrackProvider extends ContentProvider {
    public static final String ARG_APP_ID = "appId";
    public static final String ARG_DUID = "duid";
    public static final String ARG_EVENT_VERSION = "eventVersion";
    public static final String ARG_FORCE_FULL = "forceFull";
    public static final String ARG_SAMPLE_VERSION = "sampleVersion";
    public static final String AUTHORITY = "com.oplus.framework.network.drs.track";
    public static final String BUNDLE_KEY_RESPONSE = "response";
    public static final String BUNDLE_KEY_SUPPORT = "support";
    public static final String METHOD_GET_EVENT_RULES = "getEventRules";
    public static final String METHOD_SUPPORT = "support";
    public static final String PATH_SUPPORT = "support";
    public static final String PATH_TRACK_EVENT = "track_event";
    private static final String TAG = "DrsTrackProvider";
    public static final Uri URI_TRACK_EVENT = Uri.parse("content://com.oplus.framework.network.drs.track/track_event");
    public static final Uri URI_SUPPORT = Uri.parse("content://com.oplus.framework.network.drs.track/support");
    private static final AtomicLong sTraceSeq = new AtomicLong(0);

    private Bundle handleGetEventRules(long j2, String str, Bundle bundle) {
        String string;
        boolean z10;
        int i9;
        int i10;
        String string2 = "";
        if (bundle != null) {
            string = bundle.getString("appId");
            i9 = bundle.getInt(ARG_EVENT_VERSION, 0);
            i10 = bundle.getInt(ARG_SAMPLE_VERSION, 0);
            string2 = bundle.getString("duid", "");
            z10 = bundle.getBoolean(ARG_FORCE_FULL, false);
        } else {
            string = null;
            z10 = false;
            i9 = 0;
            i10 = 0;
        }
        if (!TextUtils.isEmpty(string)) {
            str = string;
        }
        if (TextUtils.isEmpty(str)) {
            d.k(TAG, "[#" + j2 + "] getEventRules: appId is empty, delegate will return default response.");
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strB = k.b(str, i9, i10, string2, z10);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        d.e(TAG, "[#" + j2 + "] getEventRules: appId=" + str + ", eventVer=" + i9 + ", sampleVer=" + i10 + ", forceFull=" + z10 + ", responseLen=" + (strB != null ? strB.length() : 0) + ", costMs=" + jCurrentTimeMillis2);
        Bundle bundle2 = new Bundle();
        bundle2.putString(BUNDLE_KEY_RESPONSE, strB);
        return bundle2;
    }

    private String resolveCallingPackage() {
        try {
            String callingPackage = getCallingPackage();
            if (!TextUtils.isEmpty(callingPackage)) {
                return callingPackage;
            }
        } catch (Throwable unused) {
        }
        if (Binder.getCallingUid() == 1000) {
            return "android";
        }
        return null;
    }

    private Bundle supportBundle() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("support", true);
        return bundle;
    }

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        long jIncrementAndGet = sTraceSeq.incrementAndGet();
        if (TextUtils.isEmpty(str)) {
            d.k(TAG, "[#" + jIncrementAndGet + "] call: empty method, drop.");
            return null;
        }
        str.getClass();
        if (str.equals("support")) {
            return supportBundle();
        }
        if (str.equals(METHOD_GET_EVENT_RULES)) {
            return handleGetEventRules(jIncrementAndGet, str2, bundle);
        }
        d.k(TAG, "[#" + jIncrementAndGet + "] call: unsupported method=" + str);
        return null;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        long jIncrementAndGet = sTraceSeq.incrementAndGet();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (uri == null) {
            d.k(TAG, "[#" + jIncrementAndGet + "] insert: null uri, drop.");
            return null;
        }
        int callingPid = Binder.getCallingPid();
        String strResolveCallingPackage = resolveCallingPackage();
        String lastPathSegment = uri.getLastPathSegment();
        if ("support".equals(lastPathSegment)) {
            return URI_SUPPORT;
        }
        if (!PATH_TRACK_EVENT.equals(lastPathSegment)) {
            d.k(TAG, "[#" + jIncrementAndGet + "] insert: unsupported path=" + lastPathSegment + ", uri=" + uri + ", drop.");
            return null;
        }
        if (contentValues == null) {
            d.k(TAG, "[#" + jIncrementAndGet + "] insert: null ContentValues, drop.");
            return URI_TRACK_EVENT;
        }
        try {
            List<OTrackEvent> listConvert = DcsCompatEventConverter.convert(contentValues, strResolveCallingPackage);
            int size = listConvert == null ? 0 : listConvert.size();
            if (size == 0) {
                d.k(TAG, "[#" + jIncrementAndGet + "] insert: empty events after convert, check dataType/dataList; caller=" + strResolveCallingPackage);
                return URI_TRACK_EVENT;
            }
            a.e(getContext(), listConvert.get(0) != null ? listConvert.get(0).app_id : null);
            k9.a.k().getClass();
            k9.a.p(listConvert, null);
            d.e(TAG, "[#" + jIncrementAndGet + "] insert done: dispatched=" + size + ", caller=" + strResolveCallingPackage + ", callingPid=" + callingPid + ", costMs=" + (System.currentTimeMillis() - jCurrentTimeMillis));
            return URI_TRACK_EVENT;
        } catch (Throwable th) {
            d.d(5, TAG, "[#" + jIncrementAndGet + "] insert exception, swallowed to keep DRS path available. err=" + th, th);
        }
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        d.j(TAG, "onCreate: pid=" + Process.myPid() + ", uid=" + Process.myUid() + ", authority=com.oplus.framework.network.drs.track, trackUri=" + URI_TRACK_EVENT + ", supportUri=" + URI_SUPPORT);
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}

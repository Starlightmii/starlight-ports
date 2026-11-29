package ba;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.DeadObjectException;
import android.text.TextUtils;
import com.oplus.drs.core.model.OTrackEvent;
import com.oplus.drs.core.provider.DcsCompatEventConverter;
import com.oplus.drs.statistics.DataTypeConstants;
import hg.k;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import v8.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Uri f2644a = Uri.parse("content://com.oplus.statistics.provider/track_event");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile ContentProviderClient f2645b;

    public static boolean a(Context context, ContentValues contentValues) {
        ContentResolver contentResolver = context.getContentResolver();
        if (contentResolver == null) {
            return false;
        }
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = f2645b;
        if (contentProviderClientAcquireUnstableContentProviderClient == null) {
            try {
                contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(f2644a);
                if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                    f2645b = contentProviderClientAcquireUnstableContentProviderClient;
                }
            } catch (DeadObjectException unused) {
                f2645b = null;
                d.k("DcsEventForwarder", "insertToDcs: DeadObjectException, retry once");
                try {
                    Uri uri = f2644a;
                    ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient2 = contentResolver.acquireUnstableContentProviderClient(uri);
                    if (contentProviderClientAcquireUnstableContentProviderClient2 == null) {
                        return false;
                    }
                    f2645b = contentProviderClientAcquireUnstableContentProviderClient2;
                    contentProviderClientAcquireUnstableContentProviderClient2.insert(uri, contentValues);
                    d.j("DcsEventForwarder", "insertToDcs: retry ok");
                    return true;
                } catch (Throwable th) {
                    f2645b = null;
                    d.d(5, "DcsEventForwarder", "insertToDcs: retry failed", th);
                    return false;
                }
            } catch (Throwable th2) {
                f2645b = null;
                d.d(5, "DcsEventForwarder", "insertToDcs: exception", th2);
                return false;
            }
        }
        if (contentProviderClientAcquireUnstableContentProviderClient == null) {
            d.k("DcsEventForwarder", "insertToDcs: provider client null");
            return false;
        }
        contentProviderClientAcquireUnstableContentProviderClient.insert(f2644a, contentValues);
        return true;
    }

    public static ContentValues b(OTrackEvent oTrackEvent) {
        int iIntValue;
        String strValueOf;
        String string;
        int iIntValue2;
        ContentValues contentValues = new ContentValues();
        Map<String, Object> eventInfo = oTrackEvent.getEventInfo();
        if (eventInfo == null) {
            eventInfo = Collections.emptyMap();
        }
        Object obj = eventInfo.get(DcsCompatEventConverter.KEY_DATA_TYPE);
        if (obj instanceof Number) {
            iIntValue = ((Number) obj).intValue();
        } else if (obj != null) {
            try {
                iIntValue = Integer.parseInt(String.valueOf(obj));
            } catch (NumberFormatException unused) {
                iIntValue = DataTypeConstants.COMMON;
            }
        } else {
            iIntValue = DataTypeConstants.COMMON;
        }
        contentValues.put(DcsCompatEventConverter.KEY_DATA_TYPE, Integer.valueOf(iIntValue));
        if (TextUtils.isEmpty(oTrackEvent.app_id)) {
            Object obj2 = eventInfo.get("appIdStr");
            strValueOf = obj2 == null ? "" : String.valueOf(obj2);
        } else {
            strValueOf = oTrackEvent.app_id;
        }
        if (TextUtils.isEmpty(strValueOf)) {
            Object obj3 = eventInfo.get("appId");
            strValueOf = obj3 != null ? String.valueOf(obj3) : "";
        }
        if (!TextUtils.isEmpty(strValueOf)) {
            contentValues.put("appIdStr", strValueOf);
            if (TextUtils.isDigitsOnly(strValueOf)) {
                try {
                    contentValues.put("appId", Integer.valueOf(Integer.parseInt(strValueOf)));
                } catch (NumberFormatException unused2) {
                }
            }
        }
        Object obj4 = eventInfo.get(DcsCompatEventConverter.EVT_LOG_TAG);
        String strValueOf2 = obj4 == null ? null : String.valueOf(obj4);
        String eventGroup = oTrackEvent.getEventGroup();
        if (TextUtils.isEmpty(strValueOf2)) {
            strValueOf2 = eventGroup;
        }
        Object obj5 = eventInfo.get("eventID");
        String strValueOf3 = obj5 == null ? null : String.valueOf(obj5);
        String eventId = oTrackEvent.getEventId();
        if (TextUtils.isEmpty(strValueOf3)) {
            strValueOf3 = eventId;
        }
        if (!TextUtils.isEmpty(strValueOf2)) {
            contentValues.put(DcsCompatEventConverter.EVT_LOG_TAG, strValueOf2);
        }
        if (!TextUtils.isEmpty(strValueOf3)) {
            contentValues.put("eventID", strValueOf3);
        }
        Object obj6 = eventInfo.get(DcsCompatEventConverter.EVT_LOG_MAP);
        if (obj6 == null) {
            HashMap map = new HashMap(eventInfo);
            map.remove(DcsCompatEventConverter.KEY_DATA_TYPE);
            map.remove("appId");
            map.remove("appIdStr");
            map.remove(DcsCompatEventConverter.EVT_LOG_TAG);
            map.remove("eventID");
            map.remove("appPackage");
            map.remove(DcsCompatEventConverter.KEY_APP_NAME);
            map.remove(DcsCompatEventConverter.KEY_APP_VERSION);
            map.remove("ssoid");
            map.remove("statSId");
            map.remove("headerFlag");
            string = map.isEmpty() ? "{}" : k.E(map).toString();
        } else if (obj6 instanceof String) {
            string = (String) obj6;
        } else if (obj6 instanceof Map) {
            string = k.E((Map) obj6).toString();
        } else {
            string = obj6 instanceof JSONObject ? obj6.toString() : String.valueOf(obj6);
        }
        if (!TextUtils.isEmpty(string)) {
            contentValues.put(DcsCompatEventConverter.EVT_LOG_MAP, string);
        }
        Object obj7 = eventInfo.get("appPackage");
        String strValueOf4 = obj7 == null ? null : String.valueOf(obj7);
        String str = oTrackEvent.pkgName;
        if (TextUtils.isEmpty(strValueOf4)) {
            strValueOf4 = str;
        }
        if (!TextUtils.isEmpty(strValueOf4)) {
            contentValues.put("appPackage", strValueOf4);
        }
        Object obj8 = eventInfo.get(DcsCompatEventConverter.KEY_APP_NAME);
        String strValueOf5 = obj8 == null ? null : String.valueOf(obj8);
        if (!TextUtils.isEmpty(strValueOf5)) {
            contentValues.put(DcsCompatEventConverter.KEY_APP_NAME, strValueOf5);
        }
        Object obj9 = eventInfo.get(DcsCompatEventConverter.KEY_APP_VERSION);
        String strValueOf6 = obj9 == null ? null : String.valueOf(obj9);
        String str2 = oTrackEvent.pkgVersionName;
        if (TextUtils.isEmpty(strValueOf6)) {
            strValueOf6 = str2;
        }
        if (!TextUtils.isEmpty(strValueOf6)) {
            contentValues.put(DcsCompatEventConverter.KEY_APP_VERSION, strValueOf6);
        }
        Object obj10 = eventInfo.get("ssoid");
        String strValueOf7 = obj10 == null ? null : String.valueOf(obj10);
        String str3 = oTrackEvent.user_id;
        if (TextUtils.isEmpty(strValueOf7)) {
            strValueOf7 = str3;
        }
        if (!TextUtils.isEmpty(strValueOf7)) {
            contentValues.put("ssoid", strValueOf7);
        }
        Object obj11 = eventInfo.get("statSId");
        String strValueOf8 = obj11 == null ? null : String.valueOf(obj11);
        if (!TextUtils.isEmpty(strValueOf8)) {
            contentValues.put("statSId", strValueOf8);
        }
        Object obj12 = eventInfo.get("headerFlag");
        if (obj12 instanceof Number) {
            iIntValue2 = ((Number) obj12).intValue();
        } else if (obj12 != null) {
            try {
                iIntValue2 = Integer.parseInt(String.valueOf(obj12));
            } catch (NumberFormatException unused3) {
                iIntValue2 = -1;
            }
        } else {
            iIntValue2 = -1;
        }
        if (iIntValue2 >= 0) {
            contentValues.put("headerFlag", Integer.valueOf(iIntValue2));
        }
        return contentValues;
    }
}

package com.oplus.pantanal.track;

import android.content.ContentProviderClient;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.RemoteException;
import android.util.Log;
import com.heytap.log.a;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class TrackUtil {
    private static final String AUTHORITIES = "content://com.oplus.pantanal.ums.track";
    private static final int CACHE_LEN = 30;
    private static final long CACHE_TIME = 60000;
    private static final String DATA_KEY = "data";
    private static final String EVENT_ID_KEY = "eventId";
    private static final long GET_MATA_TIME = 300000;
    private static final String LOG_TAG_KEY = "logTag";
    private static final String META_DATA_BATCH_SUBMIT_SUPPORT = "isSupportTrackBatchSubmit";
    private static final String PACKAGE_NAME_UMS = "com.oplus.pantanal.ums";
    private static final String UPLOAD_BUSINESS = "content://com.oplus.pantanal.ums.track/business";
    private static final String UPLOAD_TECHNOLOGY = "content://com.oplus.pantanal.ums.track/technology";
    private static final String URI_KEY = "uri";
    private static volatile Boolean isSupportBatchSubmit;
    private static long lastGetMataTime;
    private static long lastUploadTime;
    public static final TrackUtil INSTANCE = new TrackUtil();
    private static final List<ContentValues> trackList = new ArrayList();

    private TrackUtil() {
    }

    public static /* synthetic */ boolean getBooleanMetaValue$default(TrackUtil trackUtil, Context context, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        return trackUtil.getBooleanMetaValue(context, str, str2, z);
    }

    private final Boolean isSupportBatchSubmit(Context context) {
        long jCurrentTimeMillis = System.currentTimeMillis() - lastGetMataTime;
        if (isSupportBatchSubmit == null || jCurrentTimeMillis > 300000) {
            isSupportBatchSubmit = Boolean.valueOf(getBooleanMetaValue(context, "com.oplus.pantanal.ums", META_DATA_BATCH_SUBMIT_SUPPORT, false));
            lastGetMataTime = System.currentTimeMillis();
            Log.i("TrackUtil", Intrinsics.stringPlus("isSupportBatchSubmit: ", isSupportBatchSubmit));
        }
        return isSupportBatchSubmit;
    }

    private final void upload(String str, Context context, String str2, String str3, Map<String, String> map) {
        if (Intrinsics.areEqual(isSupportBatchSubmit(context), Boolean.TRUE)) {
            uploadCache(str, context, str2, str3, map);
            return;
        }
        try {
            ContentValues contentValues = new ContentValues();
            if (str2 != null) {
                contentValues.put(LOG_TAG_KEY, str2);
            }
            contentValues.put(EVENT_ID_KEY, str3);
            contentValues.put(DATA_KEY, String.valueOf(map));
            Uri uri = Uri.parse(str);
            ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uri);
            try {
                if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                    return;
                }
                try {
                    contentProviderClientAcquireUnstableContentProviderClient.insert(uri, contentValues);
                    contentProviderClientAcquireUnstableContentProviderClient.close();
                } catch (RemoteException e) {
                    throw e;
                }
            } catch (Throwable th) {
                contentProviderClientAcquireUnstableContentProviderClient.close();
                throw th;
            }
        } catch (Exception e2) {
            Log.e("TrackUtil", Intrinsics.stringPlus("insert error: ", e2.getMessage()));
        }
    }

    @JvmStatic
    public static final void uploadBusinessTrack(Context context, String eventId, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        INSTANCE.upload(UPLOAD_BUSINESS, context, null, eventId, map);
    }

    private final void uploadCache(String str, Context context, String str2, String str3, Map<String, String> map) {
        synchronized (this) {
            List<ContentValues> list = trackList;
            ContentValues contentValues = new ContentValues();
            if (str2 != null) {
                contentValues.put(LOG_TAG_KEY, str2);
            }
            contentValues.put(EVENT_ID_KEY, str3);
            contentValues.put(DATA_KEY, String.valueOf(map));
            contentValues.put(URI_KEY, str);
            list.add(contentValues);
            long jCurrentTimeMillis = System.currentTimeMillis() - lastUploadTime;
            if (list.size() >= 30 || jCurrentTimeMillis >= 60000) {
                Log.i("TrackUtil", Intrinsics.stringPlus("submit track cache, size: ", Integer.valueOf(list.size())));
                try {
                    ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(Uri.parse(AUTHORITIES));
                    if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                        try {
                            try {
                                Uri uri = Uri.parse(str);
                                Object[] array = list.toArray(new ContentValues[0]);
                                Intrinsics.checkNotNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                                contentProviderClientAcquireUnstableContentProviderClient.bulkInsert(uri, (ContentValues[]) array);
                                contentProviderClientAcquireUnstableContentProviderClient.close();
                            } catch (RemoteException e) {
                                throw e;
                            }
                        } catch (Throwable th) {
                            contentProviderClientAcquireUnstableContentProviderClient.close();
                            throw th;
                        }
                    }
                } catch (Exception e2) {
                    Log.e("TrackUtil", Intrinsics.stringPlus("insert error: ", e2.getMessage()));
                }
                trackList.clear();
                lastUploadTime = System.currentTimeMillis();
                Unit unit = Unit.a;
            }
        }
    }

    @JvmStatic
    public static final void uploadTrack(Context context, String logTag, String eventId, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        INSTANCE.upload(UPLOAD_TECHNOLOGY, context, logTag, eventId, map);
    }

    public final boolean getBooleanMetaValue(Context context, String packageName, String key, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(key, "key");
        Log.i("TrackUtil", Intrinsics.stringPlus("get MetaValue key: ", key));
        try {
            return context.getPackageManager().getApplicationInfo(packageName, 128).metaData.getBoolean(key);
        } catch (Exception e) {
            StringBuilder sbO = a.o("getBooleanMetaValue:", key, ", error: ");
            sbO.append((Object) e.getMessage());
            Log.i("TrackUtil", sbO.toString());
            return z;
        }
    }

    @JvmStatic
    public static final void uploadBusinessTrack(Context context, String logTag, String eventId, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        INSTANCE.upload(UPLOAD_BUSINESS, context, logTag, eventId, map);
    }

    @JvmStatic
    public static final void uploadTrack(Context context, String eventId, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        INSTANCE.upload(UPLOAD_TECHNOLOGY, context, null, eventId, map);
    }
}

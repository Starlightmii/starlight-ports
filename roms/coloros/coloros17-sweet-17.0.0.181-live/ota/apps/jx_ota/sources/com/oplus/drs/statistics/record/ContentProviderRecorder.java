package com.oplus.drs.statistics.record;

import a.a;
import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.DeadObjectException;
import android.text.TextUtils;
import com.oplus.drs.statistics.data.TrackEvent;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ContentProviderRecorder implements IRecorder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static ContentProviderClient f7765a;

    public static boolean a(Context context, String str, ContentValues contentValues) {
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient;
        Uri uri = Uri.parse(str);
        ContentResolver contentResolver = context.getContentResolver();
        if (contentResolver == null) {
            a.o("ContentProviderRecorder", "get resolver failed.");
            return false;
        }
        boolean zEquals = TextUtils.equals(str, "content://com.oplus.statistics.provider/track_event");
        if (!zEquals || f7765a == null) {
            contentProviderClientAcquireUnstableContentProviderClient = null;
        } else {
            a.o("ContentProviderRecorder", str.concat(" use ContentProviderClient from cache"));
            contentProviderClientAcquireUnstableContentProviderClient = f7765a;
        }
        try {
            if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                try {
                    try {
                        contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
                        if (zEquals && contentProviderClientAcquireUnstableContentProviderClient != null) {
                            f7765a = contentProviderClientAcquireUnstableContentProviderClient;
                        }
                    } catch (DeadObjectException e3) {
                        if (f7765a == null || !zEquals) {
                            a.r("ContentProviderRecorder", "insert DeadObjectException:" + e3);
                            if (!zEquals && contentProviderClientAcquireUnstableContentProviderClient != null) {
                                a.o("ContentProviderRecorder", "cpc close: ".concat(str));
                                contentProviderClientAcquireUnstableContentProviderClient.close();
                            }
                            return false;
                        }
                        a.T("ContentProviderRecorder", "insert DeadObjectException:" + e3);
                        try {
                            contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
                            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                                f7765a = contentProviderClientAcquireUnstableContentProviderClient;
                            }
                            if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                                a.o("ContentProviderRecorder", "get provider client failed.");
                                if (!zEquals && contentProviderClientAcquireUnstableContentProviderClient != null) {
                                    a.o("ContentProviderRecorder", "cpc close: ".concat(str));
                                    contentProviderClientAcquireUnstableContentProviderClient.close();
                                }
                                return false;
                            }
                            contentProviderClientAcquireUnstableContentProviderClient.insert(uri, contentValues);
                            if (zEquals) {
                                return true;
                            }
                        } catch (Exception unused) {
                            a.r("ContentProviderRecorder", "insert exception:" + e3);
                            f7765a = null;
                            if (!zEquals && contentProviderClientAcquireUnstableContentProviderClient != null) {
                                a.o("ContentProviderRecorder", "cpc close: ".concat(str));
                                contentProviderClientAcquireUnstableContentProviderClient.close();
                            }
                            return false;
                        }
                    }
                } catch (Exception e10) {
                    if (zEquals) {
                        f7765a = null;
                    }
                    a.r("ContentProviderRecorder", "insert exception:" + e10);
                    if (!zEquals && contentProviderClientAcquireUnstableContentProviderClient != null) {
                        a.o("ContentProviderRecorder", "cpc close: ".concat(str));
                        contentProviderClientAcquireUnstableContentProviderClient.close();
                    }
                    return false;
                }
            }
            if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                a.o("ContentProviderRecorder", "get provider client failed.");
                if (!zEquals && contentProviderClientAcquireUnstableContentProviderClient != null) {
                    a.o("ContentProviderRecorder", "cpc close: ".concat(str));
                    contentProviderClientAcquireUnstableContentProviderClient.close();
                }
                return false;
            }
            contentProviderClientAcquireUnstableContentProviderClient.insert(uri, contentValues);
            if (zEquals) {
                return true;
            }
            a.o("ContentProviderRecorder", "cpc close: ".concat(str));
            contentProviderClientAcquireUnstableContentProviderClient.close();
            return true;
        } catch (Throwable th) {
            if (!zEquals && contentProviderClientAcquireUnstableContentProviderClient != null) {
                a.o("ContentProviderRecorder", "cpc close: ".concat(str));
                contentProviderClientAcquireUnstableContentProviderClient.close();
            }
            throw th;
        }
    }

    public static boolean isSupport(Context context) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("", "");
        boolean zA = a(context, "content://com.oplus.statistics.provider/support", contentValues);
        if (!zA) {
            a.T("ContentProviderRecorder", "not support content provider");
        }
        return zA;
    }

    @Override // com.oplus.drs.statistics.record.IRecorder
    public void addTrackEvent(Context context, String str, TrackEvent trackEvent) {
        ContentValues contentValues = new ContentValues();
        for (Map.Entry<String, Object> entry : trackEvent.getTrackInfo().entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                contentValues.put(key, (String) value);
            } else if (value instanceof Integer) {
                contentValues.put(key, (Integer) value);
            } else if (value instanceof Long) {
                contentValues.put(key, (Long) value);
            } else if (value instanceof Boolean) {
                contentValues.put(key, (Boolean) value);
            }
        }
        a(context, "content://com.oplus.statistics.provider/track_event", contentValues);
    }
}

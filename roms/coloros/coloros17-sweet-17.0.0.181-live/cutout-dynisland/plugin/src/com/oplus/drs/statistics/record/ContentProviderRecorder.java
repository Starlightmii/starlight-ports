package com.oplus.drs.statistics.record;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.DeadObjectException;
import android.text.TextUtils;
import com.oplus.drs.statistics.data.TrackEvent;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ContentProviderRecorder implements IRecorder {
    public static ContentProviderClient a;

    /* JADX WARN: Code duplicated, block: B:25:0x0049 A[Catch: all -> 0x0040, Exception -> 0x0043, DeadObjectException -> 0x0045, TRY_LEAVE, TryCatch #2 {DeadObjectException -> 0x0045, blocks: (B:14:0x0035, B:17:0x003d, B:25:0x0049, B:30:0x005b), top: B:72:0x0035, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x005b A[Catch: all -> 0x0040, Exception -> 0x0043, DeadObjectException -> 0x0045, TRY_ENTER, TRY_LEAVE, TryCatch #2 {DeadObjectException -> 0x0045, blocks: (B:14:0x0035, B:17:0x003d, B:25:0x0049, B:30:0x005b), top: B:72:0x0035, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0082 A[PHI: r5
      0x0082: PHI (r5v2 android.content.ContentProviderClient) = 
      (r5v1 android.content.ContentProviderClient)
      (r5v1 android.content.ContentProviderClient)
      (r5v1 android.content.ContentProviderClient)
      (r5v3 android.content.ContentProviderClient)
     binds: [B:37:0x0080, B:63:0x00e5, B:60:0x00d3, B:51:0x00b5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:55:0x00bc A[ORIG_RETURN, RETURN] */
    public static boolean a(Context context, String str, ContentValues contentValues) {
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient;
        Uri uri = Uri.parse(str);
        ContentResolver contentResolver = context.getContentResolver();
        if (contentResolver == null) {
            AbstractC0594uc.f("ContentProviderRecorder", "get resolver failed.");
            return false;
        }
        boolean zEquals = TextUtils.equals(str, "content://com.oplus.statistics.provider/track_event");
        if (!zEquals || a == null) {
            contentProviderClientAcquireUnstableContentProviderClient = null;
        } else {
            AbstractC0594uc.f("ContentProviderRecorder", str.concat(" use ContentProviderClient from cache"));
            contentProviderClientAcquireUnstableContentProviderClient = a;
        }
        try {
            if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                try {
                    try {
                        contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
                        if (zEquals && contentProviderClientAcquireUnstableContentProviderClient != null) {
                            a = contentProviderClientAcquireUnstableContentProviderClient;
                        }
                        if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                            contentProviderClientAcquireUnstableContentProviderClient.insert(uri, contentValues);
                            if (zEquals) {
                                return true;
                            }
                            AbstractC0594uc.f("ContentProviderRecorder", "cpc close: ".concat(str));
                            contentProviderClientAcquireUnstableContentProviderClient.close();
                            return true;
                        }
                        AbstractC0594uc.f("ContentProviderRecorder", "get provider client failed.");
                        if (!zEquals && contentProviderClientAcquireUnstableContentProviderClient != null) {
                            AbstractC0594uc.f("ContentProviderRecorder", "cpc close: ".concat(str));
                            contentProviderClientAcquireUnstableContentProviderClient.close();
                            return false;
                        }
                    } catch (DeadObjectException e) {
                        if (a == null || !zEquals) {
                            AbstractC0594uc.h("ContentProviderRecorder", "insert DeadObjectException:" + e);
                            if (!zEquals && contentProviderClientAcquireUnstableContentProviderClient != null) {
                                AbstractC0594uc.f("ContentProviderRecorder", "cpc close: ".concat(str));
                                contentProviderClientAcquireUnstableContentProviderClient.close();
                            }
                        } else {
                            AbstractC0594uc.K("ContentProviderRecorder", "insert DeadObjectException:" + e);
                            try {
                                contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
                                if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                                    a = contentProviderClientAcquireUnstableContentProviderClient;
                                }
                                if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                                    contentProviderClientAcquireUnstableContentProviderClient.insert(uri, contentValues);
                                    if (zEquals) {
                                        return true;
                                    }
                                    AbstractC0594uc.f("ContentProviderRecorder", "cpc close: ".concat(str));
                                    contentProviderClientAcquireUnstableContentProviderClient.close();
                                    return true;
                                }
                                AbstractC0594uc.f("ContentProviderRecorder", "get provider client failed.");
                                if (!zEquals && contentProviderClientAcquireUnstableContentProviderClient != null) {
                                    AbstractC0594uc.f("ContentProviderRecorder", "cpc close: ".concat(str));
                                    contentProviderClientAcquireUnstableContentProviderClient.close();
                                }
                            } catch (Exception unused) {
                                AbstractC0594uc.h("ContentProviderRecorder", "insert exception:" + e);
                                a = null;
                                if (!zEquals && contentProviderClientAcquireUnstableContentProviderClient != null) {
                                    AbstractC0594uc.f("ContentProviderRecorder", "cpc close: ".concat(str));
                                    contentProviderClientAcquireUnstableContentProviderClient.close();
                                }
                            }
                        }
                    }
                } catch (Exception e2) {
                    if (zEquals) {
                        a = null;
                    }
                    AbstractC0594uc.h("ContentProviderRecorder", "insert exception:" + e2);
                    if (!zEquals && contentProviderClientAcquireUnstableContentProviderClient != null) {
                        AbstractC0594uc.f("ContentProviderRecorder", "cpc close: ".concat(str));
                        contentProviderClientAcquireUnstableContentProviderClient.close();
                    }
                }
            } else {
                if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                    contentProviderClientAcquireUnstableContentProviderClient.insert(uri, contentValues);
                    if (zEquals) {
                        return true;
                    }
                    AbstractC0594uc.f("ContentProviderRecorder", "cpc close: ".concat(str));
                    contentProviderClientAcquireUnstableContentProviderClient.close();
                    return true;
                }
                AbstractC0594uc.f("ContentProviderRecorder", "get provider client failed.");
                if (!zEquals) {
                    AbstractC0594uc.f("ContentProviderRecorder", "cpc close: ".concat(str));
                    contentProviderClientAcquireUnstableContentProviderClient.close();
                    return false;
                }
            }
            return false;
        } catch (Throwable th) {
            if (!zEquals && contentProviderClientAcquireUnstableContentProviderClient != null) {
                AbstractC0594uc.f("ContentProviderRecorder", "cpc close: ".concat(str));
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
            AbstractC0594uc.K("ContentProviderRecorder", "not support content provider");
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

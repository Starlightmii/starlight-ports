package com.heytap.mspsdk.util;

import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.heytap.mspsdk.log.MspLog;

/* JADX INFO: loaded from: classes.dex */
public class ContentProviderHelper {
    public static Cursor unstableQuery(Context context, Uri uri) {
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient;
        Cursor cursorQuery = null;
        try {
            contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uri);
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                try {
                    cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uri, null, null, null, null);
                } catch (Throwable th) {
                    th = th;
                    try {
                        MspLog.e("provider", "query error", th);
                        return null;
                    } finally {
                        if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                            contentProviderClientAcquireUnstableContentProviderClient.close();
                        }
                    }
                }
            }
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                contentProviderClientAcquireUnstableContentProviderClient.close();
            }
            return cursorQuery;
        } catch (Throwable th2) {
            th = th2;
            contentProviderClientAcquireUnstableContentProviderClient = null;
        }
    }
}

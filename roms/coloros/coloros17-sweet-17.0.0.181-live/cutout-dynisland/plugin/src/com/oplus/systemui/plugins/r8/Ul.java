package com.oplus.systemui.plugins.r8;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import com.oplus.seedling.sdk.statistics.StatisticsTrackUtil;
import com.pantanal.server.content.recommendlist.ServiceInfo;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class Ul {
    public static final Uri a = Uri.parse("content://com.oplus.pantanal.ums.card.support.shelf/shelf_services");
    public static Cm b;

    public static ServiceInfo a(Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Ze.a("ShelfDecisionDao", "fromCursor start");
        String string = cursor.getString(cursor.getColumnIndexOrThrow(StatisticsTrackUtil.KEY_SERVICE_ID));
        Intrinsics.checkNotNullExpressionValue(string, "cursor.getString(cursor.…mnInfo.FIELD_SERVICE_ID))");
        ServiceInfo serviceInfo = new ServiceInfo(string, -1, new ArrayList(2), cursor.getFloat(cursor.getColumnIndexOrThrow("score")), 1, "", System.currentTimeMillis(), 0L, null, 384, null);
        serviceInfo.setIntentCategory(4);
        serviceInfo.setServiceCategory(1);
        serviceInfo.setParamsSendToSeedling(0);
        serviceInfo.setCannotReduceRecommend(true);
        serviceInfo.setForceRebuild(false);
        serviceInfo.setSeedlingType(1);
        Ze.a("ShelfDecisionDao", "fromCursor end");
        return serviceInfo;
    }

    public static ArrayList b() {
        try {
            ContentResolver contentResolver = com.pantanal.server.content.sdk.a.c.h().getContentResolver();
            Uri uri = a;
            ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                try {
                    Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uri, null, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            Ze.a("ShelfDecisionDao", Intrinsics.stringPlus("query , cursor count: ", Integer.valueOf(cursorQuery.getCount())));
                            ArrayList arrayList = new ArrayList();
                            while (cursorQuery.moveToNext()) {
                                try {
                                    arrayList.add(a(cursorQuery));
                                } catch (Exception e) {
                                    Ze.d("ShelfDecisionDao", "get item from cursor error, abandon this item", e);
                                }
                            }
                            Ze.a("ShelfDecisionDao", Intrinsics.stringPlus("query finished, list size： ", Integer.valueOf(arrayList.size())));
                            if (arrayList.size() > 1) {
                                I6.X(arrayList, new N0(5));
                            }
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj = arrayList.get(i);
                                i++;
                                ServiceInfo serviceInfo = (ServiceInfo) obj;
                                Ze.e("ShelfDecisionDao", "query from ums, serviceInfo:[serviceId=" + serviceInfo.getServiceId() + ",supportCardSizes=" + serviceInfo.getSupportCardSizes() + ",score=" + serviceInfo.getScore() + ",supportEntrance=" + serviceInfo.getSupportEntrance() + ",timeStamp=" + serviceInfo.getTimeStamp() + ",subdomain=" + ((Object) serviceInfo.getSubdomain()) + ",useTemplate=" + serviceInfo.getUseTemplate() + ",serviceType=" + serviceInfo.getServiceType() + ",versionCode=" + serviceInfo.getVersionCode() + ']');
                            }
                            cursorQuery.close();
                            AbstractC0324kl.n(contentProviderClientAcquireUnstableContentProviderClient, null);
                            return arrayList;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                AbstractC0423o8.g(cursorQuery, th);
                                throw th2;
                            }
                        }
                    }
                    AbstractC0324kl.n(contentProviderClientAcquireUnstableContentProviderClient, null);
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        AbstractC0324kl.n(contentProviderClientAcquireUnstableContentProviderClient, th3);
                        throw th4;
                    }
                }
                Ze.d("ShelfDecisionDao", "query error", e);
                return new ArrayList();
            }
            Ze.c("ShelfDecisionDao", "query, client or cursor is null");
            return new ArrayList();
        } catch (Exception e2) {
            Ze.d("ShelfDecisionDao", "query error", e2);
            return new ArrayList();
        }
    }
}

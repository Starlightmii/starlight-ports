package com.oplus.systemui.plugins.r8;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.net.Uri;
import com.oplus.channel.server.IUserContext;
import com.pantanal.server.content.dot.StatisticsBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public final class Nm {
    public static final Uri a = Uri.parse("content://com.oplus.pantanal.ums.decision/dot");
    public static final Uri b = Uri.parse("content://com.oplus.pantanal.ums.card.support.shelf/block_until_uninstall");

    public static ContentValues a(long j, List list) {
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(((StatisticsBean) it.next()).toJSONObject(j));
        }
        String string = jSONArray.toString();
        Ze.a("StatisticsDao", Intrinsics.stringPlus("insert content: = ", string));
        ContentValues contentValues = new ContentValues();
        contentValues.put("batchIntent", string);
        return contentValues;
    }

    public static void b(long j, List statisticsData) {
        Object objA;
        Intrinsics.checkNotNullParameter(statisticsData, "statisticsData");
        StringBuilder sb = new StringBuilder("Start insert statistics.register entrance:");
        com.pantanal.server.content.decision.a.c.getClass();
        sb.append(com.pantanal.server.content.decision.a.g().keySet());
        sb.append(",scene entrance:");
        com.pantanal.server.content.decision.b bVar = com.pantanal.server.content.decision.b.a;
        sb.append(com.pantanal.server.content.decision.b.c().keySet());
        Ze.e("StatisticsDao", sb.toString());
        try {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : statisticsData) {
                if (((StatisticsBean) obj).getEventCode() == 32) {
                    arrayList.add(obj);
                } else {
                    arrayList2.add(obj);
                }
            }
            Pair pair = new Pair(arrayList, arrayList2);
            List list = (List) pair.a();
            List list2 = (List) pair.b();
            if (!list.isEmpty()) {
                ContentResolver contentResolver = com.pantanal.server.content.sdk.a.c.h().getContentResolver();
                Uri uri = b;
                ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
                if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                    try {
                        contentProviderClientAcquireUnstableContentProviderClient.insert(uri, a(j, list));
                        AbstractC0324kl.n(contentProviderClientAcquireUnstableContentProviderClient, null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AbstractC0324kl.n(contentProviderClientAcquireUnstableContentProviderClient, th);
                            throw th2;
                        }
                    }
                }
            }
            if (!list2.isEmpty()) {
                C0730z8 c0730z8 = com.pantanal.server.content.sdk.a.c;
                IUserContext iUserContext = c0730z8.j().b;
                Uri SERVICE_DOT_URI = a;
                if (iUserContext != null) {
                    Ze.e("StatisticsDao", "get IUserContext,call StatisticsDao insert");
                    Intrinsics.checkNotNullExpressionValue(SERVICE_DOT_URI, "SERVICE_DOT_URI");
                    ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient2 = iUserContext.acquireUnstableContentProviderClient(SERVICE_DOT_URI);
                    if (contentProviderClientAcquireUnstableContentProviderClient2 != null) {
                        try {
                            contentProviderClientAcquireUnstableContentProviderClient2.insert(SERVICE_DOT_URI, a(j, statisticsData));
                            AbstractC0324kl.n(contentProviderClientAcquireUnstableContentProviderClient2, null);
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                AbstractC0324kl.n(contentProviderClientAcquireUnstableContentProviderClient2, th3);
                                throw th4;
                            }
                        }
                    }
                } else {
                    Ze.e("StatisticsDao", "get Context,call StatisticsDao insert");
                    ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient3 = c0730z8.h().getContentResolver().acquireUnstableContentProviderClient(SERVICE_DOT_URI);
                    if (contentProviderClientAcquireUnstableContentProviderClient3 != null) {
                        try {
                            contentProviderClientAcquireUnstableContentProviderClient3.insert(SERVICE_DOT_URI, a(j, statisticsData));
                            AbstractC0324kl.n(contentProviderClientAcquireUnstableContentProviderClient3, null);
                        } catch (Throwable th5) {
                            try {
                                throw th5;
                            } catch (Throwable th6) {
                                AbstractC0324kl.n(contentProviderClientAcquireUnstableContentProviderClient3, th5);
                                throw th6;
                            }
                        }
                    }
                }
            }
            objA = Unit.a;
        } catch (Throwable th7) {
            objA = kotlin.b.a(th7);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Ze.c("StatisticsDao", Intrinsics.stringPlus("Exception while insert statistics : ", thA.getMessage()));
        }
    }
}

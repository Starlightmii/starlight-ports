package com.oplus.systemui.plugins.r8;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import com.oplus.channel.server.IUserContext;
import com.oplus.utrace.sdk.UTrace;
import com.oplus.utrace.sdk.UTraceContext;
import com.pantanal.server.content.recommendlist.ServiceInfo;
import com.pantanal.server.content.utils.UTraceCode;
import com.pantanal.server.content.utils.UTraceUtils$ErrorType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.p8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0451p8 {
    public static final Uri b = Uri.parse("content://com.oplus.pantanal.ums.decision/services");
    public static final Uri c = Uri.parse("content://com.oplus.pantanal.ums.decision/decision_all_data");
    public static Cm d;
    public final C0369ma a = AbstractC0510rc.u("#entrance_register");

    public static String a(Set set) {
        if (set == null || set.isEmpty()) {
            Ze.f("DecisionDao", "entrances is empty,selection return null");
            return null;
        }
        Iterator it = set.iterator();
        String str = "";
        while (it.hasNext()) {
            str = str + "support_entry & ? = " + ((Number) it.next()).intValue() + " or ";
        }
        return Intrinsics.stringPlus(str, "support_entry = 0");
    }

    public static String[] b(Set set) {
        if (set == null || set.isEmpty()) {
            Ze.f("DecisionDao", "entrances is empty,selectionArgs return null");
            return null;
        }
        ArrayList arrayList = new ArrayList(I6.W(set));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).intValue()));
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            return (String[]) array;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }

    /* JADX WARN: Code duplicated, block: B:53:0x022b  */
    /* JADX WARN: Code duplicated, block: B:55:0x023b  */
    /* JADX WARN: Code duplicated, block: B:58:0x0283  */
    /* JADX WARN: Instruction removed from duplicated block: B:55:0x023b, please report this as an issue */
    public static ArrayList c(Set set, UTraceContext uTraceContext) {
        UTraceUtils$ErrorType errorType;
        String strStringPlus;
        StackTraceElement[] stackTrace;
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient;
        try {
            C0730z8 c0730z8 = com.pantanal.server.content.sdk.a.c;
            IUserContext iUserContext = c0730z8.j().b;
            Uri SERVICE_DECISION_URI = b;
            if (iUserContext != null) {
                Ze.e("DecisionDao", Intrinsics.stringPlus("get IUserContext,call DecisionDao query() ,userId ", Integer.valueOf(iUserContext.getUserId())));
                Intrinsics.checkNotNullExpressionValue(SERVICE_DECISION_URI, "SERVICE_DECISION_URI");
                contentProviderClientAcquireUnstableContentProviderClient = iUserContext.acquireUnstableContentProviderClient(Uo.c(uTraceContext, Hc.q(SERVICE_DECISION_URI)));
            } else {
                Ze.e("DecisionDao", "get Context,call DecisionDao query()");
                ContentResolver contentResolver = c0730z8.h().getContentResolver();
                Intrinsics.checkNotNullExpressionValue(SERVICE_DECISION_URI, "SERVICE_DECISION_URI");
                contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(Uo.c(uTraceContext, SERVICE_DECISION_URI));
            }
            ContentProviderClient contentProviderClient = contentProviderClientAcquireUnstableContentProviderClient;
            if (contentProviderClient != null) {
                try {
                    Ze.a("DecisionDao", Intrinsics.stringPlus("engineVersion : ", Integer.valueOf(com.pantanal.server.content.sdk.a.g)));
                    Intrinsics.checkNotNullExpressionValue(SERVICE_DECISION_URI, "SERVICE_DECISION_URI");
                    Cursor cursorQuery = contentProviderClient.query(Uo.d(uTraceContext, Hc.q(SERVICE_DECISION_URI), com.pantanal.server.content.sdk.a.g), null, a(set), b(set), null);
                    if (cursorQuery != null) {
                        try {
                            Ze.e("DecisionDao", Intrinsics.stringPlus("query , cursor count: ", Integer.valueOf(cursorQuery.getCount())));
                            ArrayList arrayList = new ArrayList();
                            while (cursorQuery.moveToNext()) {
                                try {
                                    Ze.a("DecisionDao", "fromCursor start");
                                    ServiceInfo serviceInfoG = Hc.g(cursorQuery);
                                    Ze.a("DecisionDao", "fromCursor end");
                                    Ze.a("DecisionDao", "query entrance(" + set + ") serviceInfo:[serviceId=" + serviceInfoG.getServiceId() + ",supportCardSizes=" + serviceInfoG.getSupportCardSizes() + ",score=" + serviceInfoG.getScore() + ",supportEntrance=" + serviceInfoG.getSupportEntrance() + ",timeStamp=" + serviceInfoG.getTimeStamp() + ",subdomain=" + ((Object) serviceInfoG.getSubdomain()) + ",useTemplate=" + serviceInfoG.getUseTemplate() + ",serviceType=" + serviceInfoG.getServiceType() + ",versionCode=" + serviceInfoG.getVersionCode() + ",needToWait=" + serviceInfoG.getNeedToWaitCardData() + ",cloudRemindSwitch=" + serviceInfoG.getCloudRemindSwitch() + ",instanceId=" + serviceInfoG.getInstanceId() + ",updateTime=" + serviceInfoG.getUpdateTime() + ']');
                                    Ze.a("DecisionDao", Intrinsics.stringPlus("[intent_trace] staticEntrance_get_intent_trace_context_from_sms is:", serviceInfoG.getUtraceContext()));
                                    arrayList.add(serviceInfoG);
                                    UTraceContext utraceContext = serviceInfoG.getUtraceContext();
                                    if (utraceContext != null) {
                                        So.e(utraceContext, UTraceCode.KEY_TRACE_NODE_INFO_4_000.a(), "tranceNode_A_4000");
                                        So.a();
                                    }
                                    Ze.a("DecisionDao", Intrinsics.stringPlus("[intent_trace] staticEntrance_send_intent_trace_context_to_SeedlingSDK is:", serviceInfoG.getUtraceContext()));
                                } catch (Exception e) {
                                    Ze.d("DecisionDao", "get item from cursor error, abandon this item", e);
                                }
                            }
                            StringBuilder sb = new StringBuilder();
                            sb.append("query finished, list size： ");
                            sb.append(arrayList.size());
                            sb.append(' ');
                            ArrayList arrayList2 = new ArrayList(I6.W(arrayList));
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj = arrayList.get(i);
                                i++;
                                arrayList2.add(((ServiceInfo) obj).getServiceId());
                            }
                            sb.append(arrayList2);
                            Ze.a("DecisionDao", sb.toString());
                            cursorQuery.close();
                            AbstractC0324kl.n(contentProviderClient, null);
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
                    AbstractC0324kl.n(contentProviderClient, null);
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        AbstractC0324kl.n(contentProviderClient, th3);
                        throw th4;
                    }
                }
                Ze.c("DecisionDao", Intrinsics.stringPlus("query error, ", exception.getMessage()));
                errorType = UTraceUtils$ErrorType.b;
                int i2 = Uo.a;
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                Intrinsics.checkNotNullParameter(exception, "exception");
                if (Uo.h(uTraceContext)) {
                    strStringPlus = Intrinsics.stringPlus("CAUGHT", ":");
                    stackTrace = exception.getStackTrace();
                    if (stackTrace.length >= 2) {
                        StackTraceElement stackTraceElement = stackTrace[1];
                        String fileName = stackTraceElement.getFileName();
                        String className = stackTraceElement.getClassName();
                        String methodName = stackTraceElement.getMethodName();
                        strStringPlus = strStringPlus + ((Object) className) + '.' + ((Object) methodName) + '(' + ((Object) fileName) + "/line:" + stackTraceElement.getLineNumber() + "):" + ((Object) exception.getMessage());
                    }
                    if (uTraceContext != null) {
                        UTrace.error(uTraceContext, 9310001, strStringPlus);
                    }
                    Ze.c("UTraceUtils", "[error from catch]  errorCode:9310001 errorType:" + errorType + ", uTraceContext:" + uTraceContext + ", errorInfo:" + strStringPlus);
                }
                return new ArrayList();
            }
            Ze.c("DecisionDao", "query, client or cursor is null");
            Uo.f(uTraceContext, UTraceUtils$ErrorType.c, "query, client or cursor is null", 9310002);
            return new ArrayList();
        } catch (Exception exception) {
            Ze.c("DecisionDao", Intrinsics.stringPlus("query error, ", exception.getMessage()));
            errorType = UTraceUtils$ErrorType.b;
            int i3 = Uo.a;
            Intrinsics.checkNotNullParameter(errorType, "errorType");
            Intrinsics.checkNotNullParameter(exception, "exception");
            if (Uo.h(uTraceContext)) {
                strStringPlus = Intrinsics.stringPlus("CAUGHT", ":");
                stackTrace = exception.getStackTrace();
                if (stackTrace.length >= 2) {
                    StackTraceElement stackTraceElement2 = stackTrace[1];
                    String fileName2 = stackTraceElement2.getFileName();
                    String className2 = stackTraceElement2.getClassName();
                    String methodName2 = stackTraceElement2.getMethodName();
                    strStringPlus = strStringPlus + ((Object) className2) + '.' + ((Object) methodName2) + '(' + ((Object) fileName2) + "/line:" + stackTraceElement2.getLineNumber() + "):" + ((Object) exception.getMessage());
                }
                if (uTraceContext != null) {
                    UTrace.error(uTraceContext, 9310001, strStringPlus);
                }
                Ze.c("UTraceUtils", "[error from catch]  errorCode:9310001 errorType:" + errorType + ", uTraceContext:" + uTraceContext + ", errorInfo:" + strStringPlus);
            }
            return new ArrayList();
        }
    }
}

package com.oplus.systemui.plugins.r8;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import com.oplus.channel.server.IUserContext;
import com.oplus.seedling.sdk.statistics.StatisticsTrackUtil;
import com.oplus.utrace.hlog.HLogFilesCollector;
import com.pantanal.server.content.domail.FluidCloudInfo;
import com.pantanal.server.content.domail.ISeedlingService;
import com.pantanal.server.content.domail.SeedlingServiceInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.fl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0185fl implements ISeedlingService {
    public static final C0185fl a = new C0185fl();
    public static final Uri b;
    public static final Uri c;
    public static final Uri d;
    public static final Uri e;

    static {
        Object objA;
        String str;
        Context context = com.pantanal.server.content.sdk.a.c.h();
        Uri uri = AbstractC0443p0.a;
        Intrinsics.checkNotNullParameter(context, "context");
        if (AbstractC0443p0.b) {
            str = AbstractC0443p0.c;
        } else {
            try {
                ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(AbstractC0443p0.a);
                if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                    objA = null;
                } else {
                    try {
                        Bundle bundleCall = contentProviderClientAcquireUnstableContentProviderClient.call("isAdviceCombined", null, null);
                        objA = bundleCall == null ? null : Boolean.valueOf(bundleCall.getBoolean(HLogFilesCollector.KEY_UPLOAD_FILE_RESULT_RESULT_CODE, false));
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
            } catch (Throwable th3) {
                objA = kotlin.b.a(th3);
            }
            Boolean bool = (Boolean) (objA instanceof Result.Failure ? null : objA);
            if (bool != null ? bool.booleanValue() : false) {
                Ze.b("AdviceAuthorityHelper", "advice is the latest");
                AbstractC0443p0.c = "com.oplus.advice.settings.combine.external.pas";
            }
            AbstractC0443p0.b = true;
            str = AbstractC0443p0.c;
        }
        Uri uri2 = Uri.parse("content://com.oplus.pantanal.ums.statictis");
        b = uri2;
        c = Uri.parse("content://com.oplus.pantanal.ums.decision/subdomain_title");
        d = Uri.parse("content://" + str + "/sub_domain_info");
        e = Uri.parse(uri2 + "/insert_advice_settings");
    }

    @Override // com.pantanal.server.content.domail.ISeedlingService
    public final boolean disableSubDomain(String subDomain) {
        boolean z;
        Intrinsics.checkNotNullParameter(subDomain, "subDomain");
        Ze.e("SeedlingServiceHelper", Intrinsics.stringPlus("disableSubDomain = ", subDomain));
        ContentValues contentValues = new ContentValues();
        contentValues.put("sub_domain_key", Intrinsics.stringPlus("context_aware_", subDomain));
        try {
            Ze.e("SeedlingServiceHelper", Intrinsics.stringPlus("disableSubDomain data: ", contentValues));
            C0730z8 c0730z8 = com.pantanal.server.content.sdk.a.c;
            IUserContext iUserContext = c0730z8.j().b;
            Uri SETTINGS_SUBDOMAIN_URI = d;
            if (iUserContext != null) {
                Ze.e("SeedlingServiceHelper", "get IUserContext,call SeedlingServiceHelper provider");
                Intrinsics.checkNotNullExpressionValue(SETTINGS_SUBDOMAIN_URI, "SETTINGS_SUBDOMAIN_URI");
                ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = iUserContext.acquireUnstableContentProviderClient(SETTINGS_SUBDOMAIN_URI);
                if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                    try {
                        z = contentProviderClientAcquireUnstableContentProviderClient.update(SETTINGS_SUBDOMAIN_URI, contentValues, null, null) == 1;
                        AbstractC0324kl.n(contentProviderClientAcquireUnstableContentProviderClient, null);
                        return z;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AbstractC0324kl.n(contentProviderClientAcquireUnstableContentProviderClient, th);
                            throw th2;
                        }
                    }
                }
            } else {
                Ze.e("SeedlingServiceHelper", "get Context,call SeedlingServiceHelper provider");
                ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient2 = c0730z8.h().getContentResolver().acquireUnstableContentProviderClient(SETTINGS_SUBDOMAIN_URI);
                if (contentProviderClientAcquireUnstableContentProviderClient2 != null) {
                    try {
                        z = contentProviderClientAcquireUnstableContentProviderClient2.update(SETTINGS_SUBDOMAIN_URI, contentValues, null, null) == 1;
                        AbstractC0324kl.n(contentProviderClientAcquireUnstableContentProviderClient2, null);
                        return z;
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            AbstractC0324kl.n(contentProviderClientAcquireUnstableContentProviderClient2, th3);
                            throw th4;
                        }
                    }
                }
            }
        } catch (Exception e2) {
            Ze.d("SeedlingServiceHelper", "disableSubDomain", e2);
        }
        return false;
    }

    @Override // com.pantanal.server.content.domail.ISeedlingService
    public final FluidCloudInfo queryFluidCloud(Context context, String serviceId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Ze.f("SeedlingServiceHelper", Intrinsics.stringPlus("queryFluidCloud serviceId : ", serviceId));
        List listQueryFluidClouds = queryFluidClouds(context, AbstractC0324kl.B(serviceId));
        if (listQueryFluidClouds == null || listQueryFluidClouds.isEmpty()) {
            return null;
        }
        return (FluidCloudInfo) listQueryFluidClouds.get(0);
    }

    @Override // com.pantanal.server.content.domail.ISeedlingService
    public final List queryFluidClouds(Context context, List serviceIds) {
        Bundle bundleCall;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(serviceIds, "serviceIds");
        Object objB = null;
        try {
            Ze.f("SeedlingServiceHelper", Intrinsics.stringPlus("queryFluidClouds serviceIds : ", serviceIds));
            Bundle bundle = new Bundle();
            bundle.putInt("queryType", 1004);
            bundle.putSerializable("serviceIds", new ArrayList(serviceIds));
            IUserContext iUserContext = com.pantanal.server.content.sdk.a.c.j().b;
            Uri URI_UMS_STATICTIS = b;
            if (iUserContext != null) {
                Intrinsics.checkNotNullExpressionValue(URI_UMS_STATICTIS, "URI_UMS_STATICTIS");
                bundleCall = iUserContext.getContext().getContentResolver().call(Hc.q(URI_UMS_STATICTIS), "queryFluidCloud", (String) null, bundle);
            } else {
                bundleCall = context.getContentResolver().call(URI_UMS_STATICTIS, "queryFluidCloud", (String) null, bundle);
            }
            String string = bundleCall == null ? null : bundleCall.getString("fluidCloudResult");
            Ze.f("SeedlingServiceHelper", Intrinsics.stringPlus("queryFluidClouds result json : ", string));
            objB = com.pantanal.server.content.utils.a.b(string, new C0157el().b);
            Ze.f("SeedlingServiceHelper", Intrinsics.stringPlus("queryFluidClouds fluid cloud list : ", objB));
        } catch (SecurityException e2) {
            Ze.c("SeedlingServiceHelper", Intrinsics.stringPlus("queryFluidClouds SecurityException,", e2.getMessage()));
        }
        return (List) objB;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0092  */
    /* JADX WARN: Code duplicated, block: B:73:0x0109  */
    @Override // com.pantanal.server.content.domail.ISeedlingService
    public final SeedlingServiceInfo queryServiceInfo(String serviceId) {
        Cursor cursor;
        Exception exc;
        String str;
        String string;
        String str2;
        Unit unit;
        String str3;
        Cursor cursorQuery;
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Ze.a("SeedlingServiceHelper", Intrinsics.stringPlus("queryServiceInfo: serviceId = ", serviceId));
        Drawable applicationIcon = null;
        try {
            C0730z8 c0730z8 = com.pantanal.server.content.sdk.a.c;
            IUserContext iUserContext = c0730z8.j().b;
            if (iUserContext != null) {
                Ze.f("SeedlingServiceHelper", "get IUserContext,call SeedlingServiceHelper query()");
                Uri UMS_SERVICE_URI = c;
                Intrinsics.checkNotNullExpressionValue(UMS_SERVICE_URI, "UMS_SERVICE_URI");
                Uri uriQ = Hc.q(UMS_SERVICE_URI);
                ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = iUserContext.acquireUnstableContentProviderClient(uriQ);
                if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                    cursor = null;
                } else {
                    try {
                        cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uriQ, null, "serviceId = ?", new String[]{serviceId}, null);
                        AbstractC0324kl.n(contentProviderClientAcquireUnstableContentProviderClient, null);
                        cursor = cursorQuery;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AbstractC0324kl.n(contentProviderClientAcquireUnstableContentProviderClient, th);
                            throw th2;
                        }
                    }
                }
            } else {
                ContentResolver contentResolver = c0730z8.h().getContentResolver();
                Uri uri = c;
                ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient2 = contentResolver.acquireUnstableContentProviderClient(uri);
                if (contentProviderClientAcquireUnstableContentProviderClient2 == null) {
                    cursor = null;
                } else {
                    try {
                        Ze.f("SeedlingServiceHelper", "get Context,call SeedlingServiceHelper query()");
                        cursorQuery = contentProviderClientAcquireUnstableContentProviderClient2.query(uri, null, "serviceId = ?", new String[]{serviceId}, null);
                        AbstractC0324kl.n(contentProviderClientAcquireUnstableContentProviderClient2, null);
                        cursor = cursorQuery;
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            AbstractC0324kl.n(contentProviderClientAcquireUnstableContentProviderClient2, th3);
                            throw th4;
                        }
                    }
                }
            }
        } catch (SecurityException e2) {
            Ze.c("SeedlingServiceHelper", Intrinsics.stringPlus("queryFromUMS SecurityException,", e2.getMessage()));
        } catch (Exception e3) {
            Ze.d("SeedlingServiceHelper", "queryFromUMS exception", e3);
        }
        String str4 = "";
        if (cursor == null) {
            unit = null;
            str2 = "";
            string = str2;
        } else {
            try {
                try {
                    if (cursor.moveToFirst()) {
                        String string2 = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(getColumnIndexOrThrow(name))");
                        try {
                            string = cursor.getString(cursor.getColumnIndexOrThrow("subDomain"));
                            Intrinsics.checkNotNullExpressionValue(string, "getString(getColumnIndexOrThrow(name))");
                            try {
                                String string3 = cursor.getString(cursor.getColumnIndexOrThrow("subDomainDesc"));
                                Intrinsics.checkNotNullExpressionValue(string3, "getString(getColumnIndexOrThrow(name))");
                                str2 = string3;
                                str4 = string2;
                            } catch (Exception e4) {
                                exc = e4;
                                str = "";
                                str4 = string2;
                                Ze.d("SeedlingServiceHelper", "query error", exc);
                                if (cursor != null) {
                                    cursor.close();
                                }
                                str3 = str;
                            }
                        } catch (Exception e5) {
                            exc = e5;
                            str = "";
                            string = str;
                        }
                    } else {
                        Ze.c("SeedlingServiceHelper", "query,  the cursor is empty");
                        str2 = "";
                        string = str2;
                    }
                    try {
                        unit = Unit.a;
                    } catch (Exception e6) {
                        str = str2;
                        exc = e6;
                        Ze.d("SeedlingServiceHelper", "query error", exc);
                        if (cursor != null) {
                            cursor.close();
                        }
                        str3 = str;
                    }
                } catch (Exception e7) {
                    exc = e7;
                    str = "";
                    string = str;
                }
            } catch (Throwable th5) {
                if (cursor == null) {
                    throw th5;
                }
                cursor.close();
                throw th5;
            }
        }
        if (unit == null) {
            Ze.c("SeedlingServiceHelper", "query,  the cursor is null");
        }
        if (cursor != null) {
            cursor.close();
        }
        str3 = str2;
        String str5 = str4;
        String str6 = string;
        try {
            applicationIcon = com.pantanal.server.content.sdk.a.c.h().getPackageManager().getApplicationIcon("com.heytap.speechassist");
        } catch (Throwable th6) {
            Throwable thA = Result.a(kotlin.b.a(th6));
            if (thA != null) {
                Ze.d("SeedlingServiceHelper", "getIcon failure: ", thA);
            }
        }
        return new SeedlingServiceInfo(serviceId, str5, str6, str3, applicationIcon);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x006f A[Catch: SecurityException -> 0x009c, TRY_ENTER, TRY_LEAVE, TryCatch #4 {SecurityException -> 0x009c, blocks: (B:30:0x0063, B:33:0x006f, B:47:0x0098, B:48:0x009b, B:51:0x009e, B:63:0x00c2, B:64:0x00c5, B:61:0x00c0, B:45:0x0096), top: B:78:0x0063, inners: #0, #3 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x009e A[Catch: SecurityException -> 0x009c, TRY_LEAVE, TryCatch #4 {SecurityException -> 0x009c, blocks: (B:30:0x0063, B:33:0x006f, B:47:0x0098, B:48:0x009b, B:51:0x009e, B:63:0x00c2, B:64:0x00c5, B:61:0x00c0, B:45:0x0096), top: B:78:0x0063, inners: #0, #3 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:74:0x0084 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0063 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x00b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v3, types: [com.oplus.channel.server.IUserContext] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v8 */
    @Override // com.pantanal.server.content.domail.ISeedlingService
    public final long updateFluidCloud(String serviceId, Integer num, Integer num2) {
        ContentValues contentValues;
        ?? r1;
        C0730z8 c0730z8;
        ?? r7;
        Uri UMS_INSERT_ADVICE_URI;
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient;
        Uri uriInsert;
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient2;
        Uri uriInsert2;
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Uri uri = null;
        uri = null;
         = 0;
        uri = null;
        ?? r2 = 0;
        if (serviceId.length() == 0) {
            Ze.g("SeedlingServiceHelper", "content values serviceid not empty");
        } else {
            if (num != null || num2 != null) {
                if ((num == null || num.intValue() >= 0) && (num2 == null || num2.intValue() >= 0)) {
                    contentValues = new ContentValues();
                    contentValues.put(StatisticsTrackUtil.KEY_SERVICE_ID, serviceId);
                    if (num != null && num.intValue() > -1) {
                        contentValues.put("closeEntry", num);
                    }
                    if (num2 != null && num2.intValue() > -1) {
                        contentValues.put("serviceSwitch", num2);
                    }
                } else {
                    Ze.g("SeedlingServiceHelper", "check fluid cloud param fail");
                }
                if (contentValues == null) {
                    Ze.g("SeedlingServiceHelper", "please check the param");
                    return -1L;
                }
                try {
                    c0730z8 = com.pantanal.server.content.sdk.a.c;
                    r7 = c0730z8.j().b;
                    UMS_INSERT_ADVICE_URI = e;
                    try {
                        if (r7 != 0) {
                            Ze.e("SeedlingServiceHelper", "update fluid cloud get IUserContext");
                            Intrinsics.checkNotNullExpressionValue(UMS_INSERT_ADVICE_URI, "UMS_INSERT_ADVICE_URI");
                            contentProviderClientAcquireUnstableContentProviderClient2 = r7.acquireUnstableContentProviderClient(Hc.q(UMS_INSERT_ADVICE_URI));
                            if (contentProviderClientAcquireUnstableContentProviderClient2 != null) {
                                try {
                                    uriInsert2 = contentProviderClientAcquireUnstableContentProviderClient2.insert(UMS_INSERT_ADVICE_URI, contentValues);
                                    try {
                                        Unit unit = Unit.a;
                                        AbstractC0324kl.n(contentProviderClientAcquireUnstableContentProviderClient2, null);
                                        r7 = uriInsert2;
                                        r2 = r7;
                                    } catch (Throwable th) {
                                        th = th;
                                        uri = uriInsert2;
                                        try {
                                            throw th;
                                        } catch (Throwable th2) {
                                            AbstractC0324kl.n(contentProviderClientAcquireUnstableContentProviderClient2, th);
                                            throw th2;
                                        }
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            }
                        } else {
                            Ze.e("SeedlingServiceHelper", "update fluid cloud get Context");
                            contentProviderClientAcquireUnstableContentProviderClient = c0730z8.h().getContentResolver().acquireUnstableContentProviderClient(UMS_INSERT_ADVICE_URI);
                            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                                try {
                                    uriInsert = contentProviderClientAcquireUnstableContentProviderClient.insert(UMS_INSERT_ADVICE_URI, contentValues);
                                    try {
                                        Unit unit2 = Unit.a;
                                        AbstractC0324kl.n(contentProviderClientAcquireUnstableContentProviderClient, null);
                                        r7 = uriInsert;
                                        r2 = r7;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        uri = uriInsert;
                                        try {
                                            throw th;
                                        } catch (Throwable th5) {
                                            AbstractC0324kl.n(contentProviderClientAcquireUnstableContentProviderClient, th);
                                            throw th5;
                                        }
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                }
                            }
                        }
                    } catch (SecurityException e2) {
                        e = e2;
                        r1 = r7;
                        Ze.c("SeedlingServiceHelper", Intrinsics.stringPlus("update fluid cloud SecurityException,", e.getMessage()));
                        r2 = r1;
                    }
                } catch (SecurityException e3) {
                    e = e3;
                    r1 = uri;
                    Ze.c("SeedlingServiceHelper", Intrinsics.stringPlus("update fluid cloud SecurityException,", e.getMessage()));
                    r2 = r1;
                    if (r2 == 0) {
                        return -1L;
                    }
                    return ContentUris.parseId(r2);
                }
                if (r2 == 0) {
                    return -1L;
                }
                return ContentUris.parseId(r2);
            }
            Ze.g("SeedlingServiceHelper", "content values closeEntry serviceSwitch is null");
        }
        contentValues = null;
        if (contentValues == null) {
            Ze.g("SeedlingServiceHelper", "please check the param");
            return -1L;
        }
        c0730z8 = com.pantanal.server.content.sdk.a.c;
        r7 = c0730z8.j().b;
        UMS_INSERT_ADVICE_URI = e;
        if (r7 != 0) {
            Ze.e("SeedlingServiceHelper", "update fluid cloud get IUserContext");
            Intrinsics.checkNotNullExpressionValue(UMS_INSERT_ADVICE_URI, "UMS_INSERT_ADVICE_URI");
            contentProviderClientAcquireUnstableContentProviderClient2 = r7.acquireUnstableContentProviderClient(Hc.q(UMS_INSERT_ADVICE_URI));
            if (contentProviderClientAcquireUnstableContentProviderClient2 != null) {
                uriInsert2 = contentProviderClientAcquireUnstableContentProviderClient2.insert(UMS_INSERT_ADVICE_URI, contentValues);
                Unit unit3 = Unit.a;
                AbstractC0324kl.n(contentProviderClientAcquireUnstableContentProviderClient2, null);
                r7 = uriInsert2;
                r2 = r7;
            }
        } else {
            Ze.e("SeedlingServiceHelper", "update fluid cloud get Context");
            contentProviderClientAcquireUnstableContentProviderClient = c0730z8.h().getContentResolver().acquireUnstableContentProviderClient(UMS_INSERT_ADVICE_URI);
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                uriInsert = contentProviderClientAcquireUnstableContentProviderClient.insert(UMS_INSERT_ADVICE_URI, contentValues);
                Unit unit4 = Unit.a;
                AbstractC0324kl.n(contentProviderClientAcquireUnstableContentProviderClient, null);
                r7 = uriInsert;
                r2 = r7;
            }
        }
        if (r2 == 0) {
            return -1L;
        }
        return ContentUris.parseId(r2);
    }
}

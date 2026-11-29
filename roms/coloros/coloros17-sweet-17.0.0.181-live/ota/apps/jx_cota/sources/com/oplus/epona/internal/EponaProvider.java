package com.oplus.epona.internal;

import a9.b;
import android.app.Application;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import com.oplus.epona.a;
import com.oplus.epona.provider.ProviderInfo;
import com.oplus.epona.provider.ProviderMethodInfo;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import w6.e;
import x1.i;

/* JADX INFO: loaded from: classes.dex */
public class EponaProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public final Bundle call(String str, String str2, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        e eVar = a.a().d;
        Context context = getContext();
        eVar.getClass();
        if (context != null && context.checkCallingPermission("com.oplus.permission.safe.SECURITY") == 0) {
            if (b.f187a == null) {
                synchronized (b.class) {
                    try {
                        if (b.f187a == null) {
                            b bVar = new b();
                            bVar.attachInterface(bVar, "com.oplus.epona.IRemoteTransfer");
                            b.f187a = bVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            bundle2.putBinder("KEY_REMOTE_TRANSFER", b.f187a);
        }
        if ("launchComponent".equals(str)) {
            bundle2.putBoolean("KEY_LAUNCH_SUCCESS", true);
        }
        return bundle2;
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public final void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        Map map;
        if (strArr == null || strArr.length <= 0 || !"oplus_epona".equals(strArr[0])) {
            super.dump(fileDescriptor, printWriter, strArr);
            return;
        }
        q8.b bVar = a.a().f5320g;
        bVar.getClass();
        printWriter.println("---------start dump epona register info---------");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) bVar.f8473b;
        if (concurrentHashMap.isEmpty()) {
            printWriter.println("Dynamic register provider is empty\n");
        } else {
            printWriter.println("dynamic:");
            Iterator it = concurrentHashMap.entrySet().iterator();
            if (it.hasNext()) {
                ((Map.Entry) it.next()).getValue().getClass();
                throw new ClassCastException();
            }
            printWriter.println("");
        }
        ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) bVar.f8474c;
        if (concurrentHashMap2.isEmpty()) {
            printWriter.println("Auto register provider is empty\n");
        } else {
            printWriter.println("static:");
            Iterator it2 = concurrentHashMap2.entrySet().iterator();
            while (it2.hasNext()) {
                ProviderInfo providerInfo = (ProviderInfo) ((Map.Entry) it2.next()).getValue();
                String name = providerInfo.getName();
                if (name != null) {
                    printWriter.println(name.concat(" : "));
                }
                try {
                    Field declaredField = providerInfo.getClass().getDeclaredField("mMethods");
                    declaredField.setAccessible(true);
                    map = (Map) declaredField.get(providerInfo);
                } catch (Exception e10) {
                    r9.a.b("Epona->ProviderRepo", e10.toString(), new Object[0]);
                    map = null;
                }
                if (map != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        if (entry != null) {
                            printWriter.println("    -> " + ((ProviderMethodInfo) entry.getValue()).getMethodName());
                        }
                    }
                }
                printWriter.println("");
            }
        }
        printWriter.println("-------------------- end -----------------------");
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        Context context = getContext();
        if (!a.f5314o.getAndSet(true)) {
            a aVarA = a.a();
            aVarA.j = context;
            if (context instanceof Application) {
                aVarA.f5321h = (Application) context;
            } else {
                aVarA.f5321h = (Application) context.getApplicationContext();
            }
            Application application = aVarA.f5321h;
            i iVar = aVarA.f5322i;
            if (application != null) {
                application.registerActivityLifecycleCallbacks((y8.a) iVar.f10277c);
            } else {
                iVar.getClass();
            }
            b9.b bVarA = b9.b.a();
            ConcurrentHashMap concurrentHashMap = a.a().f5315a;
            if (bVarA != null && !concurrentHashMap.containsKey("oplus_epona")) {
                concurrentHashMap.put("oplus_epona", bVarA);
            }
            if (r9.a.f8701c == null) {
                synchronized (r9.a.class) {
                    try {
                        if (r9.a.f8701c == null) {
                            r9.a.f8701c = new r9.a();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            r9.a.f8701c.getClass();
            if (!r9.a.f8700b.getAndSet(true) && context != null && context.getContentResolver() != null) {
                context.getContentResolver().registerContentObserver(Settings.System.getUriFor("log_switch_type"), false, new f4.a(null, 1));
            }
        }
        return true;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}

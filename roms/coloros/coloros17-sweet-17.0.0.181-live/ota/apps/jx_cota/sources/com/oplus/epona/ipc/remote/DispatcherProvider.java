package com.oplus.epona.ipc.remote;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import b9.b;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import r9.a;

/* JADX INFO: loaded from: classes.dex */
public class DispatcherProvider extends ContentProvider {
    /* JADX WARN: Code duplicated, block: B:20:0x004b  */
    public static Bundle a(Bundle bundle, final String str) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            final String string = bundle.getString("com.oplus.epona.Dispatcher.TRANSFER_KEY");
            IBinder binder = bundle.getBinder("com.oplus.epona.Dispatcher.TRANSFER_VALUE");
            final b bVarA = b.a();
            ConcurrentHashMap concurrentHashMap = bVarA.f2640a;
            boolean z10 = true;
            try {
                try {
                    binder.linkToDeath(new IBinder.DeathRecipient() { // from class: b9.a
                        @Override // android.os.IBinder.DeathRecipient
                        public final void binderDied() {
                            b bVar = bVarA;
                            ConcurrentHashMap concurrentHashMap2 = bVar.f2640a;
                            String str2 = string;
                            concurrentHashMap2.remove(str2);
                            bVar.f2641b.remove(str);
                            r9.a.b("Epona->Dispatcher", "unregister cached binder: " + str2, new Object[0]);
                        }
                    }, 0);
                    if (concurrentHashMap.containsKey(string)) {
                        z10 = false;
                    } else {
                        concurrentHashMap.put(string, binder);
                        bVarA.b(string, str);
                    }
                } catch (RemoteException e10) {
                    String string2 = e10.toString();
                    if (a.f8699a) {
                        if (string2 == null) {
                            string2 = "";
                        }
                        Log.w("Epona->Dispatcher", string2);
                    }
                    if (concurrentHashMap.containsKey(string)) {
                        z10 = false;
                    }
                }
                a.a("Epona->Dispatcher", "register RemoteTransfer Success: " + z10, new Object[0]);
                bundle2.putBoolean("REGISTER_TRANSFER_RESULT", z10);
            } catch (Throwable th) {
                if (!concurrentHashMap.containsKey(string)) {
                    concurrentHashMap.put(string, binder);
                    bVarA.b(string, str);
                }
                throw th;
            }
        }
        return bundle2;
    }

    public static Bundle b(Bundle bundle, String str) {
        boolean z10;
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            String string = bundle.getString("com.oplus.epona.Dispatcher.TRANSFER_KEY");
            b bVarA = b.a();
            ConcurrentHashMap concurrentHashMap = bVarA.f2640a;
            if (concurrentHashMap.containsKey(string)) {
                concurrentHashMap.remove(string);
                List list = (List) bVarA.f2641b.get(str);
                if (list != null) {
                    list.remove(string);
                }
                z10 = true;
            } else {
                z10 = false;
            }
            a.a("Epona->Dispatcher", "packageName:" + str + "unRegister RemoteTransfer component:" + string + "unRegister Success:" + z10, new Object[0]);
            bundle2.putBoolean("REGISTER_TRANSFER_RESULT", z10);
        }
        return bundle2;
    }

    @Override // android.content.ContentProvider
    public final Bundle call(String str, String str2, Bundle bundle) {
        if (getContext().checkCallingPermission("com.oplus.permission.safe.SECURITY") != 0) {
            a.b("Epona->DispatcherProvider", "<CALL> Calling package : [" + getCallingPackage() + "] have no permission : com.oplus.permission.safe.SECURITY", new Object[0]);
            return null;
        }
        if (!TextUtils.equals(str, "com.oplus.epona.Dispatcher.FIND_TRANSFER")) {
            if (TextUtils.equals(str, "com.oplus.epona.Dispatcher.REGISTER_TRANSFER")) {
                return a(bundle, getCallingPackage());
            }
            return TextUtils.equals(str, "com.oplus.epona.Dispatcher.UNREGISTER_TRANSFER") ? b(bundle, getCallingPackage()) : super.call(str, str2, bundle);
        }
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            bundle2.putBinder("com.oplus.epona.Dispatcher.TRANSFER_VALUE", (IBinder) b.a().f2640a.get(bundle.getString("com.oplus.epona.Dispatcher.TRANSFER_KEY")));
        }
        return bundle2;
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public final void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        if (strArr == null || strArr.length <= 0) {
            super.dump(fileDescriptor, printWriter, strArr);
            return;
        }
        String str = strArr[0];
        r7.b bVar = com.oplus.epona.a.f5310k;
        b bVar2 = (str == null || str.length() <= 0) ? null : (b) com.oplus.epona.a.a().f5315a.get(str);
        if (bVar2 != null) {
            printWriter.println("--- dump package register components info ---");
            for (Map.Entry entry : bVar2.f2641b.entrySet()) {
                String str2 = (String) entry.getKey();
                if (str2 != null) {
                    printWriter.println(str2);
                    List<String> list = (List) entry.getValue();
                    if (list != null) {
                        for (String str3 : list) {
                            if (str3 != null && !str3.isEmpty()) {
                                printWriter.println("    -> ".concat(str3));
                            }
                        }
                    }
                }
            }
            printWriter.println("------------------- end ---------------------");
        }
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
        return false;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, Bundle bundle, CancellationSignal cancellationSignal) {
        if (getContext().checkCallingPermission("com.oplus.permission.safe.SECURITY") != 0) {
            a.b("Epona->DispatcherProvider", "<QUERY> Calling package : [" + getCallingPackage() + "] have no permission : com.oplus.permission.safe.SECURITY", new Object[0]);
            return null;
        }
        if (bundle != null) {
            Bundle bundle2 = new Bundle();
            String string = bundle.getString("com.oplus.epona.Dispatcher.QUERY_METHOD");
            Bundle bundle3 = bundle.getBundle("com.oplus.epona.Dispatcher.QUERY_EXTRA");
            if (string != null) {
                if (string.equals("com.oplus.epona.Dispatcher.REGISTER_TRANSFER")) {
                    bundle2 = a(bundle3, getCallingPackage());
                } else if (string.equals("com.oplus.epona.Dispatcher.UNREGISTER_TRANSFER")) {
                    bundle2 = b(bundle3, getCallingPackage());
                }
                z8.a aVar = new z8.a(z8.a.f11123b);
                aVar.f11124a = new Bundle(bundle2);
                return aVar;
            }
        }
        return super.query(uri, strArr, bundle, cancellationSignal);
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        if (!(getContext().checkCallingPermission("com.oplus.permission.safe.SECURITY") == 0)) {
            a.b("Epona->DispatcherProvider", "<QUERY> Calling package : [" + getCallingPackage() + "] have no permission : com.oplus.permission.safe.SECURITY", new Object[0]);
            return null;
        }
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments != null && pathSegments.size() > 0) {
            if ("find_transfer".equals(pathSegments.get(0))) {
                Bundle bundle = new Bundle();
                if (pathSegments.size() > 1) {
                    bundle.putBinder("com.oplus.epona.Dispatcher.TRANSFER_VALUE", (IBinder) b.a().f2640a.get(pathSegments.get(1)));
                    z8.a aVar = new z8.a(z8.a.f11123b);
                    aVar.f11124a = new Bundle(bundle);
                    return aVar;
                }
                a.b("Epona->DispatcherProvider", "Get ComponentName error : " + uri, new Object[0]);
                return null;
            }
            a.b("Epona->DispatcherProvider", "The path is not /find_transfer : " + pathSegments.get(0), new Object[0]);
            return null;
        }
        a.b("Epona->DispatcherProvider", "Could not find the uri : " + uri, new Object[0]);
        return null;
    }
}

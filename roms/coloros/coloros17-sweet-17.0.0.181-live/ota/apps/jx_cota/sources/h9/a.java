package h9;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Uri f6277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f6278b;

    static {
        Uri uri = Uri.parse("content://" + d.f6282a + "/global");
        f6277a = uri;
        f6278b = new b(uri, new t8.a(uri));
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:44:? A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0074, code lost:
    
        if (r4 != 0) goto L36;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r4v0, types: [android.content.ContentProviderClient] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r4v5, types: [android.database.Cursor] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(android.content.ContentResolver r11, java.lang.String r12) throws java.lang.Throwable {
        /*
            java.lang.String r1 = " from "
            java.lang.String r2 = "Can't get key "
            h9.b r0 = h9.a.f6278b
            t8.a r3 = r0.f6281b
            android.content.ContentProviderClient r4 = r3.o(r11)
            android.net.Uri r11 = r0.f6280a
            java.lang.String r3 = "AppSettings"
            r10 = 0
            if (r4 != 0) goto L25
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r0 = "Can't get provider for "
            r12.<init>(r0)
            r12.append(r11)
            java.lang.String r11 = r12.toString()
            android.util.Log.w(r3, r11)
            return r10
        L25:
            java.lang.String r5 = "GET_global"
            android.os.Bundle r6 = new android.os.Bundle     // Catch: android.os.RemoteException -> L39
            r6.<init>()     // Catch: android.os.RemoteException -> L39
            android.os.Bundle r5 = r4.call(r5, r12, r6)     // Catch: android.os.RemoteException -> L39
            if (r5 == 0) goto L39
            java.lang.String r6 = "value"
            java.lang.String r11 = r5.getString(r6)     // Catch: android.os.RemoteException -> L39
            return r11
        L39:
            java.lang.String[] r5 = new java.lang.String[]{r12}     // Catch: java.lang.Throwable -> L8c android.os.RemoteException -> L8f
            android.os.Bundle r6 = new android.os.Bundle     // Catch: java.lang.Throwable -> L8c android.os.RemoteException -> L8f
            r6.<init>()     // Catch: java.lang.Throwable -> L8c android.os.RemoteException -> L8f
            java.lang.String r7 = "android:query-arg-sql-selection"
            java.lang.String r8 = "name=?"
            r6.putString(r7, r8)     // Catch: java.lang.Throwable -> L8c android.os.RemoteException -> L8f
            java.lang.String r7 = "android:query-arg-sql-selection-args"
            r6.putStringArray(r7, r5)     // Catch: java.lang.Throwable -> L8c android.os.RemoteException -> L8f
            android.net.Uri r5 = r0.f6280a     // Catch: java.lang.Throwable -> L8c android.os.RemoteException -> L8f
            java.lang.String[] r6 = h9.b.f6279c     // Catch: java.lang.Throwable -> L8c android.os.RemoteException -> L8f
            java.lang.String r7 = "name=?"
            java.lang.String[] r8 = new java.lang.String[]{r12}     // Catch: java.lang.Throwable -> L8c android.os.RemoteException -> L8f
            r9 = 0
            android.database.Cursor r4 = r4.query(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L8c android.os.RemoteException -> L8f
            if (r4 != 0) goto L80
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7a android.os.RemoteException -> L7e
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L7a android.os.RemoteException -> L7e
            r0.append(r12)     // Catch: java.lang.Throwable -> L7a android.os.RemoteException -> L7e
            r0.append(r1)     // Catch: java.lang.Throwable -> L7a android.os.RemoteException -> L7e
            r0.append(r11)     // Catch: java.lang.Throwable -> L7a android.os.RemoteException -> L7e
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L7a android.os.RemoteException -> L7e
            android.util.Log.w(r3, r0)     // Catch: java.lang.Throwable -> L7a android.os.RemoteException -> L7e
            if (r4 == 0) goto La9
        L76:
            r4.close()
            goto La9
        L7a:
            r0 = move-exception
            r11 = r0
            r10 = r4
            goto Laa
        L7e:
            r0 = move-exception
            goto L91
        L80:
            boolean r0 = r4.moveToNext()     // Catch: java.lang.Throwable -> L7a android.os.RemoteException -> L7e
            if (r0 == 0) goto L76
            r0 = 0
            java.lang.String r10 = r4.getString(r0)     // Catch: java.lang.Throwable -> L7a android.os.RemoteException -> L7e
            goto L76
        L8c:
            r0 = move-exception
            r11 = r0
            goto Laa
        L8f:
            r0 = move-exception
            r4 = r10
        L91:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7a
            r5.<init>(r2)     // Catch: java.lang.Throwable -> L7a
            r5.append(r12)     // Catch: java.lang.Throwable -> L7a
            r5.append(r1)     // Catch: java.lang.Throwable -> L7a
            r5.append(r11)     // Catch: java.lang.Throwable -> L7a
            java.lang.String r11 = r5.toString()     // Catch: java.lang.Throwable -> L7a
            android.util.Log.w(r3, r11, r0)     // Catch: java.lang.Throwable -> L7a
            if (r4 == 0) goto La9
            goto L76
        La9:
            return r10
        Laa:
            if (r10 == 0) goto Laf
            r10.close()
        Laf:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: h9.a.a(android.content.ContentResolver, java.lang.String):java.lang.String");
    }

    public static boolean b(ContentResolver contentResolver, String str, int i7) {
        return c(contentResolver, str, Integer.toString(i7));
    }

    public static boolean c(ContentResolver contentResolver, String str, String str2) {
        b bVar = f6278b;
        ContentProviderClient contentProviderClientO = bVar.f6281b.o(contentResolver);
        Uri uri = bVar.f6280a;
        if (contentProviderClientO == null) {
            Log.w("AppSettings", "Can't get provider for " + uri);
            return false;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString("value", str2);
            contentProviderClientO.call("PUT_global", str, bundle);
            return true;
        } catch (RemoteException e10) {
            Log.w("AppSettings", "Can't set key " + str + " in " + uri, e10);
            return false;
        }
    }
}

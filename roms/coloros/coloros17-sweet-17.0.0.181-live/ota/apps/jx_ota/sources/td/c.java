package td;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f13200a;

    static {
        Uri uri = Uri.parse("content://" + d.f13201a + "/system");
        f13200a = new a(uri, new ta.d(uri));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0078 A[PHI: r2 r10
      0x0078: PHI (r2v4 ??) = (r2v3 ??), (r2v6 ??) binds: [B:33:0x00ab, B:46:0x0078] A[DONT_GENERATE, DONT_INLINE]
      0x0078: PHI (r10v6 java.lang.String) = (r10v5 java.lang.String), (r10v9 java.lang.String) binds: [B:33:0x00ab, B:46:0x0078] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0076, code lost:
    
        if (r2 != 0) goto L46;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r2v0, types: [td.a] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.database.Cursor] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int a(android.content.ContentResolver r11, java.lang.String r12) throws java.lang.Throwable {
        /*
            java.lang.String r0 = " from "
            java.lang.String r1 = "Can't get key "
            td.a r2 = td.c.f13200a
            ta.d r3 = r2.f13199b
            android.content.ContentProviderClient r4 = r3.g(r11)
            android.net.Uri r11 = r2.f13198a
            java.lang.String r3 = "AppSettings"
            r10 = 0
            if (r4 != 0) goto L26
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r0 = "Can't get provider for "
            r12.<init>(r0)
            r12.append(r11)
            java.lang.String r11 = r12.toString()
            android.util.Log.w(r3, r11)
            goto Lae
        L26:
            java.lang.String r5 = "GET_system"
            android.os.Bundle r6 = new android.os.Bundle     // Catch: android.os.RemoteException -> L3b
            r6.<init>()     // Catch: android.os.RemoteException -> L3b
            android.os.Bundle r5 = r4.call(r5, r12, r6)     // Catch: android.os.RemoteException -> L3b
            if (r5 == 0) goto L3b
            java.lang.String r6 = "value"
            java.lang.String r10 = r5.getString(r6)     // Catch: android.os.RemoteException -> L3b
            goto Lae
        L3b:
            java.lang.String[] r5 = new java.lang.String[]{r12}     // Catch: java.lang.Throwable -> L8d android.os.RemoteException -> L8f
            android.os.Bundle r6 = new android.os.Bundle     // Catch: java.lang.Throwable -> L8d android.os.RemoteException -> L94
            r6.<init>()     // Catch: java.lang.Throwable -> L8d android.os.RemoteException -> L94
            java.lang.String r7 = "android:query-arg-sql-selection"
            java.lang.String r8 = "name=?"
            r6.putString(r7, r8)     // Catch: java.lang.Throwable -> L8d android.os.RemoteException -> L94
            java.lang.String r7 = "android:query-arg-sql-selection-args"
            r6.putStringArray(r7, r5)     // Catch: java.lang.Throwable -> L8d android.os.RemoteException -> L94
            android.net.Uri r5 = r2.f13198a     // Catch: java.lang.Throwable -> L8d android.os.RemoteException -> L8f
            java.lang.String[] r6 = td.a.c     // Catch: java.lang.Throwable -> L8d android.os.RemoteException -> L8f
            java.lang.String r7 = "name=?"
            java.lang.String[] r8 = new java.lang.String[]{r12}     // Catch: java.lang.Throwable -> L8d android.os.RemoteException -> L8f
            r9 = 0
            android.database.Cursor r2 = r4.query(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L8d android.os.RemoteException -> L8f
            if (r2 != 0) goto L81
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7c android.os.RemoteException -> L7f
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L7c android.os.RemoteException -> L7f
            r4.append(r12)     // Catch: java.lang.Throwable -> L7c android.os.RemoteException -> L7f
            r4.append(r0)     // Catch: java.lang.Throwable -> L7c android.os.RemoteException -> L7f
            r4.append(r11)     // Catch: java.lang.Throwable -> L7c android.os.RemoteException -> L7f
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L7c android.os.RemoteException -> L7f
            android.util.Log.w(r3, r4)     // Catch: java.lang.Throwable -> L7c android.os.RemoteException -> L7f
            if (r2 == 0) goto Lae
        L78:
            r2.close()
            goto Lae
        L7c:
            r11 = move-exception
            r10 = r2
            goto Lb7
        L7f:
            r4 = move-exception
            goto L96
        L81:
            boolean r4 = r2.moveToNext()     // Catch: java.lang.Throwable -> L7c android.os.RemoteException -> L7f
            if (r4 == 0) goto L78
            r4 = 0
            java.lang.String r10 = r2.getString(r4)     // Catch: java.lang.Throwable -> L7c android.os.RemoteException -> L7f
            goto L78
        L8d:
            r11 = move-exception
            goto Lb7
        L8f:
            r4 = move-exception
        L90:
            r2 = r10
            goto L96
        L92:
            r4 = r2
            goto L90
        L94:
            r2 = move-exception
            goto L92
        L96:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7c
            r5.<init>(r1)     // Catch: java.lang.Throwable -> L7c
            r5.append(r12)     // Catch: java.lang.Throwable -> L7c
            r5.append(r0)     // Catch: java.lang.Throwable -> L7c
            r5.append(r11)     // Catch: java.lang.Throwable -> L7c
            java.lang.String r11 = r5.toString()     // Catch: java.lang.Throwable -> L7c
            android.util.Log.w(r3, r11, r4)     // Catch: java.lang.Throwable -> L7c
            if (r2 == 0) goto Lae
            goto L78
        Lae:
            r11 = -1
            if (r10 == 0) goto Lb6
            int r11 = java.lang.Integer.parseInt(r10)     // Catch: java.lang.NumberFormatException -> Lb6
        Lb6:
            return r11
        Lb7:
            if (r10 == 0) goto Lbc
            r10.close()
        Lbc:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: td.c.a(android.content.ContentResolver, java.lang.String):int");
    }

    public static void b(ContentResolver contentResolver, String str, int i9) {
        String string = Integer.toString(i9);
        a aVar = f13200a;
        ContentProviderClient contentProviderClientG = aVar.f13199b.g(contentResolver);
        Uri uri = aVar.f13198a;
        if (contentProviderClientG == null) {
            Log.w("AppSettings", "Can't get provider for " + uri);
            return;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString("value", string);
            contentProviderClientG.call("PUT_system", str, bundle);
        } catch (RemoteException e3) {
            Log.w("AppSettings", "Can't set key " + str + " in " + uri, e3);
        }
    }
}

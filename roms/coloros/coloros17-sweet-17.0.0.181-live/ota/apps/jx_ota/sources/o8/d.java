package o8;

import android.content.ContentResolver;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.heytap.backup.sdk.common.utils.Constants;
import com.oplus.coreapp.appfeature.AppFeatureCache$CACHE_MODE;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Uri f12022a = Uri.parse("content://com.oplus.customize.coreapp.configmanager.configprovider.AppFeatureProvider").buildUpon().appendPath("app_feature").build();

    public static void a(ContentResolver contentResolver, List list, AppFeatureCache$CACHE_MODE appFeatureCache$CACHE_MODE) {
        Cursor cursorQuery;
        ArrayList arrayList = c.f12020a;
        a.f12017a.getClass();
        Log.i("AppFeatureCache", "enableAppFeatureCache");
        synchronized (c.class) {
            Log.i("AppFeatureCache", "clearCursorInCache");
            c.f12020a.clear();
        }
        Log.i("AppFeatureCache", "invalidateAppFeatureCache run in");
        if (list == null || list.size() == 0) {
            cursorQuery = contentResolver.query(c.f12021b, null, null, null, null);
        } else {
            cursorQuery = contentResolver.query(c.f12021b, null, "featurename in('" + TextUtils.join("','", list) + "')", null, null);
        }
        if (cursorQuery != null && cursorQuery.moveToFirst()) {
            do {
                Integer numValueOf = Integer.valueOf(cursorQuery.getInt(cursorQuery.getColumnIndex("_id")));
                String string = cursorQuery.getString(cursorQuery.getColumnIndex("featurename"));
                String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("parameters"));
                String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("lists"));
                synchronized (c.class) {
                    ArrayList arrayList2 = c.f12020a;
                    b bVar = new b();
                    bVar.f12018a = numValueOf;
                    bVar.f12019b = string;
                    bVar.c = string2;
                    bVar.d = string3;
                    arrayList2.add(bVar);
                }
            } while (cursorQuery.moveToNext());
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        Log.i("AppFeatureCache", "invalidateAppFeatureCache size: " + c.f12020a.size());
        c.c = true;
        c.d = appFeatureCache$CACHE_MODE;
    }

    public static boolean b(ContentResolver contentResolver, String str, boolean z10) {
        String strE = e(contentResolver, str, "boolean");
        if (strE == null) {
            return z10;
        }
        try {
            return Boolean.parseBoolean(strE);
        } catch (Exception e3) {
            Log.i("AppFeatureProviderUtils", "getBoolean error:" + e3.toString());
            return z10;
        }
    }

    public static int c(ContentResolver contentResolver, String str, int i9) {
        String strE = e(contentResolver, str, "int");
        if (strE == null) {
            return i9;
        }
        try {
            return Integer.parseInt(strE);
        } catch (Exception e3) {
            Log.i("AppFeatureProviderUtils", "getInt error:" + e3.toString());
            return i9;
        }
    }

    public static String d(ContentResolver contentResolver, String str) {
        String strE = e(contentResolver, str, "String");
        return strE != null ? strE : "";
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0071  */
    /* JADX WARN: Code duplicated, block: B:68:0x00df A[PHI: r0
      0x00df: PHI (r0v4 java.lang.String) = 
      (r0v3 java.lang.String)
      (r0v3 java.lang.String)
      (r0v3 java.lang.String)
      (r0v3 java.lang.String)
      (r0v5 java.lang.String)
     binds: [B:45:0x009b, B:47:0x00a1, B:49:0x00a9, B:51:0x00ac, B:66:0x00dc] A[DONT_GENERATE, DONT_INLINE]] */
    public static String e(ContentResolver contentResolver, String str, String str2) {
        Cursor cursorQuery;
        String[] strArrSplit;
        int iIndexOf;
        String strSubstring;
        ArrayList<b> arrayList;
        String str3;
        String strSubstring2 = null;
        if (contentResolver != null && !TextUtils.isEmpty(str)) {
            if (c.c) {
                a.f12017a.getClass();
                if (c.c && ((arrayList = c.f12020a) == null || arrayList.size() != 0)) {
                    MatrixCursor matrixCursor = new MatrixCursor(new String[]{"_id", "featurename", "parameters", "lists"});
                    synchronized (c.class) {
                        try {
                            for (b bVar : arrayList) {
                                if (bVar != null && (str3 = bVar.f12019b) != null && str3.equals(str)) {
                                    matrixCursor.addRow(new Object[]{bVar.f12018a, bVar.f12019b, bVar.c, bVar.d});
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    int count = matrixCursor.getCount();
                    cursorQuery = matrixCursor;
                    if (count == 0) {
                        matrixCursor.close();
                        cursorQuery = null;
                    }
                } else {
                    cursorQuery = null;
                }
            } else {
                cursorQuery = null;
            }
            if (cursorQuery == null && c.d != AppFeatureCache$CACHE_MODE.CACHE_ONLY) {
                cursorQuery = contentResolver.query(f12022a, null, "featurename=?", new String[]{str}, null);
            }
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                do {
                    String string = cursorQuery.getString(cursorQuery.getColumnIndex("parameters"));
                    if (string != null && !string.isEmpty() && (strArrSplit = string.split(Constants.DataMigration.SPLIT_TAG)) != null && strArrSplit.length > 0) {
                        for (String str4 : strArrSplit) {
                            if (str4 != null && !str4.isEmpty() && (iIndexOf = str4.indexOf(":")) > 0 && (strSubstring = str4.substring(0, iIndexOf)) != null && strSubstring.equals(str2)) {
                                strSubstring2 = str4.substring(iIndexOf + 1);
                                break;
                            }
                        }
                        if (strSubstring2 != null) {
                            break;
                        }
                    }
                } while (cursorQuery.moveToNext());
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
        return strSubstring2;
    }
}

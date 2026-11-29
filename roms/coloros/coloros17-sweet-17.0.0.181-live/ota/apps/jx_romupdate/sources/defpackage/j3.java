package defpackage;

import android.content.ContentResolver;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class j3 {
    public static final Uri a = Uri.parse("content://com.oplus.customize.coreapp.configmanager.configprovider.AppFeatureProvider").buildUpon().appendPath("app_feature").build();

    public static void a(ContentResolver contentResolver, List list) {
        Cursor cursorQuery;
        ArrayList arrayList = i3.a;
        g3.a.getClass();
        Log.i("AppFeatureCache", "enableAppFeatureCache");
        synchronized (i3.class) {
            Log.i("AppFeatureCache", "clearCursorInCache");
            i3.a.clear();
        }
        Log.i("AppFeatureCache", "invalidateAppFeatureCache run in");
        if (list == null || list.size() == 0) {
            cursorQuery = contentResolver.query(i3.b, null, null, null, null);
        } else {
            cursorQuery = contentResolver.query(i3.b, null, "featurename in('" + TextUtils.join("','", list) + "')", null, null);
        }
        if (cursorQuery != null && cursorQuery.moveToFirst()) {
            do {
                Integer numValueOf = Integer.valueOf(cursorQuery.getInt(cursorQuery.getColumnIndex("_id")));
                String string = cursorQuery.getString(cursorQuery.getColumnIndex("featurename"));
                String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("parameters"));
                String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("lists"));
                synchronized (i3.class) {
                    ArrayList arrayList2 = i3.a;
                    h3 h3Var = new h3();
                    h3Var.a = numValueOf;
                    h3Var.b = string;
                    h3Var.c = string2;
                    h3Var.d = string3;
                    arrayList2.add(h3Var);
                }
            } while (cursorQuery.moveToNext());
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        Log.i("AppFeatureCache", "invalidateAppFeatureCache size: " + i3.a.size());
        i3.c = true;
        i3.d = 2;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0072  */
    /* JADX WARN: Code duplicated, block: B:65:0x00dc A[PHI: r0
      0x00dc: PHI (r0v4 java.lang.String) = 
      (r0v3 java.lang.String)
      (r0v3 java.lang.String)
      (r0v3 java.lang.String)
      (r0v3 java.lang.String)
      (r0v5 java.lang.String)
     binds: [B:44:0x009b, B:46:0x00a1, B:48:0x00a9, B:50:0x00ac, B:63:0x00d9] A[DONT_GENERATE, DONT_INLINE]] */
    public static String b(ContentResolver contentResolver, String str, String str2) {
        Cursor cursorQuery;
        String[] strArrSplit;
        int iIndexOf;
        ArrayList arrayList;
        String str3;
        String strSubstring = null;
        if (contentResolver != null && !TextUtils.isEmpty(str)) {
            if (i3.c) {
                g3.a.getClass();
                if (i3.c && ((arrayList = i3.a) == null || arrayList.size() != 0)) {
                    MatrixCursor matrixCursor = new MatrixCursor(new String[]{"_id", "featurename", "parameters", "lists"});
                    synchronized (i3.class) {
                        try {
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj = arrayList.get(i);
                                i++;
                                h3 h3Var = (h3) obj;
                                if (h3Var != null && (str3 = h3Var.b) != null && str3.equals(str)) {
                                    matrixCursor.addRow(new Object[]{h3Var.a, h3Var.b, h3Var.c, h3Var.d});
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
            if (cursorQuery == null && i3.d != 1) {
                cursorQuery = contentResolver.query(a, null, "featurename=?", new String[]{str}, null);
            }
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                do {
                    String string = cursorQuery.getString(cursorQuery.getColumnIndex("parameters"));
                    if (string != null && !string.isEmpty() && (strArrSplit = string.split(";")) != null && strArrSplit.length > 0) {
                        for (String str4 : strArrSplit) {
                            if (str4 != null && !str4.isEmpty() && (iIndexOf = str4.indexOf(":")) > 0 && str4.substring(0, iIndexOf).equals(str2)) {
                                strSubstring = str4.substring(iIndexOf + 1);
                                break;
                            }
                        }
                        if (strSubstring != null) {
                            break;
                        }
                    }
                } while (cursorQuery.moveToNext());
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
        return strSubstring;
    }
}

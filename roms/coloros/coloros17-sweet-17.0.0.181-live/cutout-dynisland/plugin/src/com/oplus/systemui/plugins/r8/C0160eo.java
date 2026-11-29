package com.oplus.systemui.plugins.r8;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.eo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0160eo extends SQLiteOpenHelper {
    public static volatile C0160eo b;
    public static volatile SQLiteDatabase c;

    public static String a(SQLiteDatabase sQLiteDatabase, String str) throws Throwable {
        String[] strArr;
        Cursor cursor = null;
        strArr = null;
        String[] strArr2 = null;
        Cursor cursor2 = null;
        try {
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery("PRAGMA table_info(" + str + ")", null);
            if (cursorRawQuery != null) {
                try {
                    int columnIndex = cursorRawQuery.getColumnIndex("name");
                    if (-1 == columnIndex) {
                        try {
                            cursorRawQuery.close();
                        } catch (Exception unused) {
                        }
                        return null;
                    }
                    strArr2 = new String[cursorRawQuery.getCount()];
                    cursorRawQuery.moveToFirst();
                    int i = 0;
                    while (!cursorRawQuery.isAfterLast()) {
                        strArr2[i] = cursorRawQuery.getString(columnIndex);
                        i++;
                        cursorRawQuery.moveToNext();
                    }
                } catch (Exception unused2) {
                    String[] strArr3 = strArr2;
                    cursor2 = cursorRawQuery;
                    strArr = strArr3;
                    if (cursor2 != null) {
                        try {
                            cursor2.close();
                        } catch (Exception unused3) {
                        }
                    }
                    strArr2 = strArr;
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorRawQuery;
                    if (cursor != null) {
                        try {
                            cursor.close();
                        } catch (Exception unused4) {
                        }
                    }
                    throw th;
                }
            }
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Exception unused5) {
                }
            }
        } catch (Exception unused6) {
            strArr = null;
        } catch (Throwable th2) {
            th = th2;
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (strArr2 != null) {
            for (int i2 = 0; i2 < strArr2.length; i2++) {
                if (i2 == strArr2.length - 1) {
                    stringBuffer.append(strArr2[i2]);
                } else {
                    stringBuffer.append(strArr2[i2] + ",");
                }
            }
        }
        return stringBuffer.toString();
    }

    public static SQLiteDatabase b() {
        if (b == null) {
            synchronized (C0160eo.class) {
                try {
                    if (b == null) {
                        b = new C0160eo(fr.u, "track_crash_collector_db", null, 1);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (c == null || !c.isOpen()) {
            synchronized (C0160eo.class) {
                try {
                    if (c == null || !c.isOpen()) {
                        c = b.getWritableDatabase();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return c;
    }

    public static boolean m(SQLiteDatabase sQLiteDatabase, String str) {
        boolean z = false;
        if (str == null) {
            return false;
        }
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = sQLiteDatabase.rawQuery("select count(*) as c from sqlite_master where type ='table' and name ='" + str.trim() + "' ", null);
                if (cursorRawQuery.moveToNext() && cursorRawQuery.getInt(0) > 0) {
                    z = true;
                }
            } catch (Exception unused) {
                if (cursorRawQuery != null) {
                }
                return z;
            } catch (Throwable th) {
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Exception unused2) {
                    }
                }
                throw th;
            }
            cursorRawQuery.close();
        } catch (Exception unused3) {
        }
        return z;
    }

    public static void p(SQLiteDatabase sQLiteDatabase, String[] strArr) {
        try {
            try {
                try {
                    if (strArr.length == 0) {
                        sQLiteDatabase.endTransaction();
                        return;
                    }
                    sQLiteDatabase.beginTransaction();
                    for (String str : strArr) {
                        if (m(sQLiteDatabase, str)) {
                            sQLiteDatabase.execSQL("ALTER TABLE " + str + " RENAME TO " + (str + "_temp"));
                        }
                    }
                    sQLiteDatabase.execSQL("CREATE TABLE table_exception_cache (_id INTEGER PRIMARY KEY AUTOINCREMENT,module_id INTEGER,event_time INTEGER,exception Text,count INTEGER,module_version Text,md5 Text,kv_properties Text);");
                    for (String str2 : strArr) {
                        String str3 = str2 + "_temp";
                        if (m(sQLiteDatabase, str3)) {
                            String strA = a(sQLiteDatabase, str3);
                            try {
                                sQLiteDatabase.execSQL("INSERT INTO " + str2 + " (" + strA + ")  SELECT " + strA + " FROM " + str3);
                            } catch (Exception unused) {
                            }
                            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str3);
                        }
                    }
                    sQLiteDatabase.setTransactionSuccessful();
                } catch (Exception unused2) {
                    for (String str4 : strArr) {
                        try {
                            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str4);
                        } catch (Exception unused3) {
                        }
                    }
                    sQLiteDatabase.execSQL("CREATE TABLE table_exception_cache (_id INTEGER PRIMARY KEY AUTOINCREMENT,module_id INTEGER,event_time INTEGER,exception Text,count INTEGER,module_version Text,md5 Text,kv_properties Text);");
                }
                sQLiteDatabase.endTransaction();
            } catch (Throwable th) {
                try {
                    sQLiteDatabase.endTransaction();
                } catch (Exception unused4) {
                }
                throw th;
            }
        } catch (Exception unused5) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE table_exception_cache (_id INTEGER PRIMARY KEY AUTOINCREMENT,module_id INTEGER,event_time INTEGER,exception Text,count INTEGER,module_version Text,md5 Text,kv_properties Text);");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        p(sQLiteDatabase, new String[]{"table_exception_cache"});
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        p(sQLiteDatabase, new String[]{"table_exception_cache"});
    }
}

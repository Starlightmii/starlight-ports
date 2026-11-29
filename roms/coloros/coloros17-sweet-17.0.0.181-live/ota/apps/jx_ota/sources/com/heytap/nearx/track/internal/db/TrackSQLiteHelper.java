package com.heytap.nearx.track.internal.db;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.heytap.nearx.track.internal.ContextHelper;

/* JADX INFO: loaded from: classes.dex */
class TrackSQLiteHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "crash_collector_db";
    private static final int DB_VERSION = 1;
    private static volatile TrackSQLiteHelper sInstance;
    private static volatile SQLiteDatabase sSQLiteDatabase;

    private TrackSQLiteHelper(Context context) {
        super(context, DB_NAME, (SQLiteDatabase.CursorFactory) null, 1);
    }

    private void createTables(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE table_exception_cache (_id INTEGER PRIMARY KEY AUTOINCREMENT,module_id INTEGER,event_time INTEGER,exception Text,count INTEGER,module_version Text,md5 Text,kv_properties Text);");
    }

    private void deleteTables(SQLiteDatabase sQLiteDatabase, String[] strArr) {
        int i9 = 0;
        while (strArr != null) {
            try {
                if (i9 >= strArr.length) {
                    return;
                }
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + strArr[i9]);
                i9++;
            } catch (Exception unused) {
                return;
            }
        }
    }

    private String getColumnNames(SQLiteDatabase sQLiteDatabase, String str) throws Throwable {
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
                    int i9 = 0;
                    while (!cursorRawQuery.isAfterLast()) {
                        strArr2[i9] = cursorRawQuery.getString(columnIndex);
                        i9++;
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
            for (int i10 = 0; i10 < strArr2.length; i10++) {
                if (i10 == strArr2.length - 1) {
                    stringBuffer.append(strArr2[i10]);
                } else {
                    stringBuffer.append(strArr2[i10] + ",");
                }
            }
        }
        return stringBuffer.toString();
    }

    public static SQLiteDatabase getSQLiteDatabase() {
        if (sInstance == null) {
            synchronized (TrackSQLiteHelper.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new TrackSQLiteHelper(ContextHelper.getAppContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (sSQLiteDatabase == null || !sSQLiteDatabase.isOpen()) {
            synchronized (TrackSQLiteHelper.class) {
                try {
                    if (sSQLiteDatabase == null || !sSQLiteDatabase.isOpen()) {
                        sSQLiteDatabase = sInstance.getWritableDatabase();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return sSQLiteDatabase;
    }

    private boolean tabIsExist(SQLiteDatabase sQLiteDatabase, String str) {
        boolean z10 = false;
        if (str == null) {
            return false;
        }
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = sQLiteDatabase.rawQuery("select count(*) as c from sqlite_master where type ='table' and name ='" + str.trim() + "' ", null);
                if (cursorRawQuery.moveToNext() && cursorRawQuery.getInt(0) > 0) {
                    z10 = true;
                }
            } catch (Exception unused) {
                if (cursorRawQuery != null) {
                }
                return z10;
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
        return z10;
    }

    private void updateTables(SQLiteDatabase sQLiteDatabase, String[] strArr) {
        if (strArr != null) {
            try {
                try {
                    if (strArr.length != 0) {
                        sQLiteDatabase.beginTransaction();
                        for (String str : strArr) {
                            if (tabIsExist(sQLiteDatabase, str)) {
                                sQLiteDatabase.execSQL("ALTER TABLE " + str + " RENAME TO " + (str + "_temp"));
                            }
                        }
                        createTables(sQLiteDatabase);
                        for (String str2 : strArr) {
                            String str3 = str2 + "_temp";
                            if (tabIsExist(sQLiteDatabase, str3)) {
                                String columnNames = getColumnNames(sQLiteDatabase, str3);
                                try {
                                    sQLiteDatabase.execSQL("INSERT INTO " + str2 + " (" + columnNames + ")  SELECT " + columnNames + " FROM " + str3);
                                } catch (Exception unused) {
                                }
                                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str3);
                            }
                        }
                        sQLiteDatabase.setTransactionSuccessful();
                    }
                } catch (Exception unused2) {
                    deleteTables(sQLiteDatabase, strArr);
                    createTables(sQLiteDatabase);
                }
            } finally {
                try {
                    sQLiteDatabase.endTransaction();
                } catch (Exception unused3) {
                }
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        createTables(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i9, int i10) {
        updateTables(sQLiteDatabase, new String[]{"table_exception_cache"});
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i9, int i10) {
        updateTables(sQLiteDatabase, new String[]{"table_exception_cache"});
    }
}

package com.heytap.nearx.track.internal.db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ExceptionDao {
    static final String COUNT = "count";
    private static final Object DB_LOCK = new Object();
    static final String EVENT_TIME = "event_time";
    static final String EXCEPTION = "exception";
    static final String KV_PROPERTIES = "kv_properties";
    static final String MD5 = "md5";
    static final String MODULE_ID = "module_id";
    static final String MODULE_VERSION = "module_version";
    static final String TABLE_NAME = "table_exception_cache";
    static final String _ID = "_id";

    public class ExceptionIterator implements Iterator<List<ExceptionEntity>> {
        private static final int LIMIT_EXCEPTION_QUERY = 20;
        private final List<ExceptionEntity> mEntityList = new ArrayList();
        private boolean mHasNext = true;
        private long mStartIndex = 0;

        public ExceptionIterator() {
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.mHasNext;
        }

        @Override // java.util.Iterator
        public void remove() {
            ExceptionDao exceptionDao;
            synchronized (ExceptionDao.DB_LOCK) {
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    try {
                        sQLiteDatabase = TrackSQLiteHelper.getSQLiteDatabase();
                        sQLiteDatabase.beginTransaction();
                        Iterator<ExceptionEntity> it = this.mEntityList.iterator();
                        while (it.hasNext()) {
                            sQLiteDatabase.delete(ExceptionDao.TABLE_NAME, "_id =?", new String[]{String.valueOf(it.next()._id)});
                        }
                        sQLiteDatabase.setTransactionSuccessful();
                        exceptionDao = ExceptionDao.this;
                    } catch (Exception unused) {
                        exceptionDao = ExceptionDao.this;
                    } catch (Throwable th) {
                        ExceptionDao.this.endTransaction(sQLiteDatabase);
                        throw th;
                    }
                    exceptionDao.endTransaction(sQLiteDatabase);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // java.util.Iterator
        public List<ExceptionEntity> next() {
            SQLiteDatabase sQLiteDatabase;
            ExceptionDao exceptionDao;
            this.mEntityList.clear();
            synchronized (ExceptionDao.DB_LOCK) {
                Cursor cursorQuery = null;
                try {
                    try {
                        sQLiteDatabase = TrackSQLiteHelper.getSQLiteDatabase();
                        try {
                            sQLiteDatabase.beginTransaction();
                            cursorQuery = sQLiteDatabase.query(ExceptionDao.TABLE_NAME, null, "_id >=?", new String[]{String.valueOf(this.mStartIndex)}, null, null, "_id asc", String.valueOf(20));
                            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                                do {
                                    this.mEntityList.add(ExceptionEntity.convertCursor(cursorQuery));
                                } while (cursorQuery.moveToNext());
                            }
                            sQLiteDatabase.setTransactionSuccessful();
                            ExceptionDao.this.closeCursor(cursorQuery);
                            exceptionDao = ExceptionDao.this;
                        } catch (Exception unused) {
                            ExceptionDao.this.closeCursor(cursorQuery);
                            exceptionDao = ExceptionDao.this;
                        } catch (Throwable th) {
                            th = th;
                            ExceptionDao.this.closeCursor(cursorQuery);
                            ExceptionDao.this.endTransaction(sQLiteDatabase);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                } catch (Exception unused2) {
                    sQLiteDatabase = null;
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteDatabase = null;
                }
                exceptionDao.endTransaction(sQLiteDatabase);
            }
            int size = this.mEntityList.size();
            if (size > 0) {
                this.mStartIndex = this.mEntityList.get(size - 1)._id + 1;
            }
            this.mHasNext = size >= 20;
            return this.mEntityList;
        }
    }

    public static class Holder {
        private static final ExceptionDao INSTANCE = new ExceptionDao();

        private Holder() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeCursor(Cursor cursor) {
        if (cursor != null) {
            try {
                if (cursor.isClosed()) {
                    return;
                }
                cursor.close();
            } catch (Throwable unused) {
            }
        }
    }

    private void convertContentValues(ContentValues contentValues, ExceptionEntity exceptionEntity, ExceptionEntity exceptionEntity2) {
        contentValues.clear();
        contentValues.put(MODULE_ID, Long.valueOf(exceptionEntity.moduleId));
        contentValues.put("event_time", Long.valueOf(exceptionEntity.eventTime));
        contentValues.put(EXCEPTION, exceptionEntity.exception);
        contentValues.put(COUNT, Long.valueOf(exceptionEntity.count + (exceptionEntity2 == null ? 0L : exceptionEntity2.count)));
        contentValues.put(MODULE_VERSION, exceptionEntity.moduleVersion);
        contentValues.put(MD5, exceptionEntity.md5);
        contentValues.put(KV_PROPERTIES, exceptionEntity.kvProperties);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void endTransaction(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.endTransaction();
            } catch (Throwable unused) {
            }
        }
    }

    public static ExceptionDao getInstance() {
        return Holder.INSTANCE;
    }

    public void insertOrUpdate(List<ExceptionEntity> list) {
        Cursor cursor;
        SQLiteDatabase sQLiteDatabase;
        Cursor cursor2;
        if (list == null || list.isEmpty()) {
            return;
        }
        synchronized (DB_LOCK) {
            try {
                try {
                    sQLiteDatabase = TrackSQLiteHelper.getSQLiteDatabase();
                    try {
                        sQLiteDatabase.beginTransaction();
                        ContentValues contentValues = new ContentValues();
                        Iterator<ExceptionEntity> it = list.iterator();
                        Cursor cursorQuery = null;
                        while (it.hasNext()) {
                            try {
                                ExceptionEntity next = it.next();
                                String[] strArr = {String.valueOf(next.moduleId), next.md5};
                                Iterator<ExceptionEntity> it2 = it;
                                cursorQuery = sQLiteDatabase.query(TABLE_NAME, null, "module_id =? AND md5 =? ", strArr, null, null, null);
                                if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                                    convertContentValues(contentValues, next, null);
                                    sQLiteDatabase.insert(TABLE_NAME, null, contentValues);
                                } else {
                                    convertContentValues(contentValues, next, ExceptionEntity.convertCursor(cursorQuery));
                                    sQLiteDatabase.update(TABLE_NAME, contentValues, "module_id =? AND md5 =? ", strArr);
                                }
                                closeCursor(cursorQuery);
                                it = it2;
                            } catch (Exception unused) {
                                cursor2 = cursorQuery;
                                closeCursor(cursor2);
                            } catch (Throwable th) {
                                th = th;
                                cursor = cursorQuery;
                                closeCursor(cursor);
                                endTransaction(sQLiteDatabase);
                                throw th;
                            }
                        }
                        sQLiteDatabase.setTransactionSuccessful();
                        closeCursor(cursorQuery);
                    } catch (Exception unused2) {
                        cursor2 = null;
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = null;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            } catch (Exception unused3) {
                cursor2 = null;
                sQLiteDatabase = null;
            } catch (Throwable th4) {
                th = th4;
                cursor = null;
                sQLiteDatabase = null;
            }
            endTransaction(sQLiteDatabase);
        }
    }

    public ExceptionIterator obtainIterator() {
        return new ExceptionIterator();
    }
}

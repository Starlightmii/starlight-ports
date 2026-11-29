package qa;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.oplus.drs.rom.sdk.comm.log.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SQLiteDatabase f12658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ReentrantLock f12659b = new ReentrantLock();

    public b(SQLiteDatabase sQLiteDatabase) {
        this.f12658a = sQLiteDatabase;
    }

    public static ContentValues a(ClientDataEntity clientDataEntity) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(ClientDataEntity.COL_DATA, clientDataEntity.getData());
        contentValues.put(ClientDataEntity.COL_EVENT_TIME, Long.valueOf(clientDataEntity.getEventTime()));
        contentValues.put(ClientDataEntity.COL_APP_ID, clientDataEntity.getAppId());
        contentValues.put(ClientDataEntity.COL_STATUS, Integer.valueOf(clientDataEntity.getStatus()));
        contentValues.put(ClientDataEntity.COL_RETRY_COUNT, Integer.valueOf(clientDataEntity.getRetryCount()));
        contentValues.put(ClientDataEntity.COL_CREATE_TIME, Long.valueOf(clientDataEntity.getCreateTime()));
        contentValues.put(ClientDataEntity.COL_UPDATE_TIME, Long.valueOf(clientDataEntity.getUpdateTime()));
        contentValues.put(ClientDataEntity.COL_DATA_SIZE, Integer.valueOf(clientDataEntity.getDataSize()));
        contentValues.put("priority", Integer.valueOf(clientDataEntity.getPriority()));
        contentValues.put(ClientDataEntity.COL_IS_EXCEPTION_EVENT, Integer.valueOf(clientDataEntity.getIsExceptionEvent()));
        contentValues.put(ClientDataEntity.COL_EXCEPTION_TYPE, clientDataEntity.getExceptionType());
        contentValues.put(ClientDataEntity.COL_EXCEPTION_CODE, clientDataEntity.getExceptionCode());
        return contentValues;
    }

    public static String[] b(List list) {
        String[] strArr = new String[list.size()];
        for (int i9 = 0; i9 < list.size(); i9++) {
            Long l4 = (Long) list.get(i9);
            strArr[i9] = l4 == null ? null : String.valueOf(l4);
        }
        return strArr;
    }

    public static String c(int i9) {
        StringBuilder sb2 = new StringBuilder("_id IN (");
        for (int i10 = 0; i10 < i9; i10++) {
            if (i10 > 0) {
                sb2.append(',');
            }
            sb2.append('?');
        }
        sb2.append(')');
        return sb2.toString();
    }

    public static ClientDataEntity h(Cursor cursor) {
        ClientDataEntity clientDataEntity = new ClientDataEntity();
        int columnIndex = cursor.getColumnIndex("_id");
        if (columnIndex >= 0) {
            clientDataEntity.setId(cursor.getLong(columnIndex));
        }
        int columnIndex2 = cursor.getColumnIndex(ClientDataEntity.COL_DATA);
        if (columnIndex2 >= 0) {
            clientDataEntity.setData(cursor.getString(columnIndex2));
        }
        int columnIndex3 = cursor.getColumnIndex(ClientDataEntity.COL_EVENT_TIME);
        if (columnIndex3 >= 0) {
            clientDataEntity.setEventTime(cursor.getLong(columnIndex3));
        }
        int columnIndex4 = cursor.getColumnIndex(ClientDataEntity.COL_APP_ID);
        if (columnIndex4 >= 0) {
            clientDataEntity.setAppId(cursor.getString(columnIndex4));
        }
        int columnIndex5 = cursor.getColumnIndex(ClientDataEntity.COL_STATUS);
        if (columnIndex5 >= 0) {
            clientDataEntity.setStatus(cursor.getInt(columnIndex5));
        }
        int columnIndex6 = cursor.getColumnIndex(ClientDataEntity.COL_RETRY_COUNT);
        if (columnIndex6 >= 0) {
            clientDataEntity.setRetryCount(cursor.getInt(columnIndex6));
        }
        int columnIndex7 = cursor.getColumnIndex(ClientDataEntity.COL_CREATE_TIME);
        if (columnIndex7 >= 0) {
            clientDataEntity.setCreateTime(cursor.getLong(columnIndex7));
        }
        int columnIndex8 = cursor.getColumnIndex(ClientDataEntity.COL_UPDATE_TIME);
        if (columnIndex8 >= 0) {
            clientDataEntity.setUpdateTime(cursor.getLong(columnIndex8));
        }
        int columnIndex9 = cursor.getColumnIndex(ClientDataEntity.COL_DATA_SIZE);
        if (columnIndex9 >= 0) {
            clientDataEntity.setDataSize(cursor.getInt(columnIndex9));
        }
        int columnIndex10 = cursor.getColumnIndex("priority");
        if (columnIndex10 >= 0) {
            clientDataEntity.setPriority(cursor.getInt(columnIndex10));
        }
        int columnIndex11 = cursor.getColumnIndex(ClientDataEntity.COL_IS_EXCEPTION_EVENT);
        if (columnIndex11 >= 0) {
            clientDataEntity.setIsExceptionEvent(cursor.getInt(columnIndex11));
        }
        int columnIndex12 = cursor.getColumnIndex(ClientDataEntity.COL_EXCEPTION_TYPE);
        if (columnIndex12 >= 0) {
            clientDataEntity.setExceptionType(cursor.getString(columnIndex12));
        }
        int columnIndex13 = cursor.getColumnIndex(ClientDataEntity.COL_EXCEPTION_CODE);
        if (columnIndex13 >= 0) {
            clientDataEntity.setExceptionCode(cursor.getString(columnIndex13));
        }
        return clientDataEntity;
    }

    public final int d(long j2) {
        if (j2 <= 0) {
            c.c("DRS_SDK_COMMON_ClientDataDao", "claimPendingBatch: invalid epoch=%s", null, Long.valueOf(j2));
            return 0;
        }
        ReentrantLock reentrantLock = this.f12659b;
        reentrantLock.lock();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f12658a.execSQL("UPDATE client_data SET owner_epoch = ?, claim_at = ?, status = ?, update_time = ? WHERE _id IN (  SELECT _id FROM client_data  WHERE status=0    AND owner_epoch=0  ORDER BY create_time ASC LIMIT 200)", new Object[]{Long.valueOf(j2), Long.valueOf(jCurrentTimeMillis), 1, Long.valueOf(jCurrentTimeMillis)});
            int iN = n();
            c.b("DRS_SDK_COMMON_ClientDataDao", "claimPendingBatch: epoch=%s, claimed=%s, limit=%s", Long.valueOf(j2), Integer.valueOf(iN), 200);
            return iN;
        } catch (SQLException e3) {
            c.c("DRS_SDK_COMMON_ClientDataDao", "claimPendingBatch failed, epoch=" + j2, e3, new Object[0]);
            return 0;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int e(int i9) {
        ReentrantLock reentrantLock = this.f12659b;
        reentrantLock.lock();
        try {
            List listP = p("status=?", new String[]{String.valueOf(2)}, String.valueOf(i9));
            if (listP != null && !listP.isEmpty()) {
                ArrayList arrayList = new ArrayList(listP.size());
                Iterator it = listP.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(((ClientDataEntity) it.next()).getId()));
                }
                return f(arrayList);
            }
            List listP2 = p("status=?", new String[]{String.valueOf(0)}, String.valueOf(i9));
            if (listP2 == null || listP2.isEmpty()) {
                return 0;
            }
            ArrayList arrayList2 = new ArrayList(listP2.size());
            Iterator it2 = listP2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Long.valueOf(((ClientDataEntity) it2.next()).getId()));
            }
            return f(arrayList2);
        } catch (SQLException e3) {
            c.c("DRS_SDK_COMMON_ClientDataDao", "Failed to clean oldest data", e3, new Object[0]);
            return 0;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int f(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            c.c("DRS_SDK_COMMON_ClientDataDao", "IDs list is null or empty", null, new Object[0]);
            return 0;
        }
        ReentrantLock reentrantLock = this.f12659b;
        reentrantLock.lock();
        try {
            return this.f12658a.delete("client_data", c(arrayList.size()), b(arrayList));
        } catch (SQLException e3) {
            c.c("DRS_SDK_COMMON_ClientDataDao", "Failed to delete data", e3, new Object[0]);
            return 0;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int g(ArrayList arrayList, long j2) {
        if (arrayList.isEmpty()) {
            return 0;
        }
        ReentrantLock reentrantLock = this.f12659b;
        reentrantLock.lock();
        try {
            String str = c(arrayList.size()) + " AND owner_epoch=?";
            String[] strArr = new String[arrayList.size() + 1];
            for (int i9 = 0; i9 < arrayList.size(); i9++) {
                strArr[i9] = String.valueOf(arrayList.get(i9));
            }
            strArr[arrayList.size()] = String.valueOf(j2);
            return this.f12658a.delete("client_data", str, strArr);
        } catch (SQLException e3) {
            c.c("DRS_SDK_COMMON_ClientDataDao", "deleteByIdsAndEpoch failed, epoch=" + j2, e3, new Object[0]);
            return 0;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int i() {
        ReentrantLock reentrantLock = this.f12659b;
        reentrantLock.lock();
        try {
            return o("status >= 0", null);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final long j() {
        ReentrantLock reentrantLock = this.f12659b;
        reentrantLock.lock();
        Cursor cursorQuery = null;
        try {
            try {
                try {
                    cursorQuery = this.f12658a.query("client_data", new String[]{ClientDataEntity.COL_DATA_SIZE}, null, null, null, null, null);
                    long j2 = 0;
                    while (cursorQuery != null && cursorQuery.moveToNext()) {
                        int columnIndex = cursorQuery.getColumnIndex(ClientDataEntity.COL_DATA_SIZE);
                        if (columnIndex >= 0) {
                            j2 += cursorQuery.getLong(columnIndex);
                        }
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    reentrantLock.unlock();
                    return j2;
                } catch (Throwable th) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    throw th;
                }
            } catch (SQLException e3) {
                c.c("DRS_SDK_COMMON_ClientDataDao", "Failed to query total data size", e3, new Object[0]);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                reentrantLock.unlock();
                return 0L;
            }
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final long k(ClientDataEntity clientDataEntity) {
        ReentrantLock reentrantLock = this.f12659b;
        reentrantLock.lock();
        try {
            long jInsert = this.f12658a.insert("client_data", null, a(clientDataEntity));
            if (jInsert > 0) {
                clientDataEntity.setId(jInsert);
            }
            return jInsert;
        } catch (SQLException e3) {
            c.c("DRS_SDK_COMMON_ClientDataDao", "Failed to insert data", e3, new Object[0]);
            return -1L;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int l(List list) {
        if (list.isEmpty()) {
            c.c("DRS_SDK_COMMON_ClientDataDao", "IDs list is null or empty", null, new Object[0]);
            return 0;
        }
        ReentrantLock reentrantLock = this.f12659b;
        reentrantLock.lock();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(ClientDataEntity.COL_STATUS, (Integer) 0);
            contentValues.put(ClientDataEntity.COL_UPDATE_TIME, Long.valueOf(System.currentTimeMillis()));
            return this.f12658a.update("client_data", contentValues, c(list.size()), b(list));
        } catch (SQLException e3) {
            c.c("DRS_SDK_COMMON_ClientDataDao", "Failed to mark as pending", e3, new Object[0]);
            return 0;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int m(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            c.c("DRS_SDK_COMMON_ClientDataDao", "IDs list is null or empty", null, new Object[0]);
            return 0;
        }
        ReentrantLock reentrantLock = this.f12659b;
        reentrantLock.lock();
        try {
            c.e("DRS_SDK_COMMON_ClientDataDao", "mark as uploading size: %s", Integer.valueOf(arrayList.size()));
            ContentValues contentValues = new ContentValues();
            contentValues.put(ClientDataEntity.COL_STATUS, (Integer) 1);
            contentValues.put(ClientDataEntity.COL_UPDATE_TIME, Long.valueOf(System.currentTimeMillis()));
            return this.f12658a.update("client_data", contentValues, c(arrayList.size()), b(arrayList));
        } catch (SQLException e3) {
            c.c("DRS_SDK_COMMON_ClientDataDao", "Failed to mark as uploading", e3, new Object[0]);
            return 0;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int n() {
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = this.f12658a.rawQuery("SELECT changes()", null);
            if (cursorRawQuery == null || !cursorRawQuery.moveToFirst()) {
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return 0;
            }
            int i9 = cursorRawQuery.getInt(0);
            cursorRawQuery.close();
            return i9;
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0042  */
    public final int o(String str, String[] strArr) {
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = this.f12658a.query("client_data", new String[]{"COUNT(*) AS cnt"}, str, strArr, null, null, null);
                if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return 0;
                }
                int i9 = cursorQuery.getInt(0);
                cursorQuery.close();
                return i9;
            } catch (SQLException e3) {
                c.c("DRS_SDK_COMMON_ClientDataDao", "Query data count failed, selection=%s", e3, str);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return 0;
            }
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        throw th;
    }

    public final List p(String str, String[] strArr, String str2) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = this.f12658a.query("client_data", null, str, strArr, null, null, "create_time ASC", str2);
                while (cursorQuery != null && cursorQuery.moveToNext()) {
                    arrayList.add(h(cursorQuery));
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return arrayList;
            } catch (SQLException e3) {
                c.c("DRS_SDK_COMMON_ClientDataDao", "Query entities failed, selection=%s", e3, str);
                List listEmptyList = Collections.emptyList();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return listEmptyList;
            }
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    public final int q(long j2, long j3) {
        ReentrantLock reentrantLock = this.f12659b;
        reentrantLock.lock();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() - j3;
            ContentValues contentValues = new ContentValues();
            contentValues.put(ClientDataEntity.COL_STATUS, (Integer) 0);
            contentValues.put(ClientDataEntity.COL_OWNER_EPOCH, (Long) 0L);
            contentValues.put(ClientDataEntity.COL_CLAIM_AT, (Long) 0L);
            contentValues.put(ClientDataEntity.COL_UPDATE_TIME, Long.valueOf(System.currentTimeMillis()));
            return this.f12658a.update("client_data", contentValues, "status=? AND owner_epoch<? AND claim_at<?", new String[]{String.valueOf(1), String.valueOf(j2), String.valueOf(jCurrentTimeMillis)});
        } catch (SQLException e3) {
            c.c("DRS_SDK_COMMON_ClientDataDao", "recycleOrphanClaims failed", e3, new Object[0]);
            return 0;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int r(ArrayList arrayList, long j2) {
        if (arrayList.isEmpty()) {
            return 0;
        }
        ReentrantLock reentrantLock = this.f12659b;
        reentrantLock.lock();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(ClientDataEntity.COL_STATUS, (Integer) 0);
            contentValues.put(ClientDataEntity.COL_OWNER_EPOCH, (Long) 0L);
            contentValues.put(ClientDataEntity.COL_CLAIM_AT, (Long) 0L);
            contentValues.put(ClientDataEntity.COL_UPDATE_TIME, Long.valueOf(System.currentTimeMillis()));
            String str = c(arrayList.size()) + " AND owner_epoch=?";
            String[] strArr = new String[arrayList.size() + 1];
            for (int i9 = 0; i9 < arrayList.size(); i9++) {
                strArr[i9] = String.valueOf(arrayList.get(i9));
            }
            strArr[arrayList.size()] = String.valueOf(j2);
            return this.f12658a.update("client_data", contentValues, str, strArr);
        } catch (SQLException e3) {
            c.c("DRS_SDK_COMMON_ClientDataDao", "releaseClaim failed, epoch=" + j2, e3, new Object[0]);
            return 0;
        } finally {
            reentrantLock.unlock();
        }
    }
}

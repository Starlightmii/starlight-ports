package ac;

import a2.k;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.Log;
import com.oplus.drs.core.reconciliation.ValidationReason;
import com.oplus.nearx.track.internal.db.ExceptionEntity;
import com.oplus.ota.shelf.s;
import java.io.Serializable;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f221b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Serializable d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f222e;

    public /* synthetic */ d(Object obj, Object obj2, Object obj3, Serializable serializable, int i9) {
        this.f220a = i9;
        this.f222e = obj;
        this.f221b = obj2;
        this.c = obj3;
        this.d = serializable;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        SQLiteDatabase sQLiteDatabaseJ;
        Object obj;
        String string;
        Cursor cursor = null;
        switch (this.f220a) {
            case 0:
                ArrayList<f> arrayList = new ArrayList();
                Iterator it = ((HashSet) this.f221b).iterator();
                while (it.hasNext()) {
                    arrayList.add(((zb.b) it.next()).f13812b);
                }
                Thread thread = (Thread) this.c;
                Throwable th = (Throwable) this.d;
                HashMap map = new HashMap();
                for (f fVar : arrayList) {
                    fVar.getClass();
                    fVar.c = Log.getStackTraceString(th);
                    zb.a aVar = fVar.f229b;
                    if (aVar.filter(thread, th)) {
                        ExceptionEntity exceptionEntity = new ExceptionEntity();
                        exceptionEntity.moduleId = fVar.f228a;
                        try {
                            exceptionEntity.kvProperties = f.a(null).toString();
                            break;
                        } catch (Exception unused) {
                        }
                        exceptionEntity.moduleVersion = aVar.getModuleVersion();
                        String str = fVar.c;
                        exceptionEntity.exception = str;
                        char[] cArr = g.f230a;
                        if (TextUtils.isEmpty(str)) {
                            string = "";
                        } else {
                            byte[] bytes = str.getBytes();
                            MessageDigest messageDigest = g.f231b;
                            messageDigest.update(bytes);
                            byte[] bArrDigest = messageDigest.digest();
                            StringBuffer stringBuffer = new StringBuffer(bArrDigest.length * 2);
                            for (byte b4 : bArrDigest) {
                                char[] cArr2 = g.f230a;
                                char c = cArr2[(b4 & 240) >> 4];
                                char c4 = cArr2[b4 & 15];
                                stringBuffer.append(c);
                                stringBuffer.append(c4);
                            }
                            string = stringBuffer.toString();
                        }
                        exceptionEntity.md5 = string;
                        exceptionEntity.eventTime = System.currentTimeMillis();
                        long j2 = exceptionEntity.moduleId;
                        if (!map.containsKey(Long.valueOf(j2))) {
                            map.put(Long.valueOf(j2), exceptionEntity);
                        }
                    }
                }
                ArrayList<ExceptionEntity> arrayList2 = new ArrayList(map.values());
                if (!arrayList2.isEmpty()) {
                    synchronized (com.oplus.nearx.track.internal.db.b.f7923a) {
                        try {
                            try {
                                sQLiteDatabaseJ = com.oplus.nearx.track.internal.db.c.j();
                                try {
                                    sQLiteDatabaseJ.beginTransaction();
                                    ContentValues contentValues = new ContentValues();
                                    Cursor cursorQuery = null;
                                    for (ExceptionEntity exceptionEntity2 : arrayList2) {
                                        try {
                                            String[] strArr = {String.valueOf(exceptionEntity2.moduleId), exceptionEntity2.md5};
                                            cursorQuery = sQLiteDatabaseJ.query("table_exception_cache", null, "module_id =? AND md5 =? ", strArr, null, null, null);
                                            if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                                                obj = null;
                                                com.oplus.nearx.track.internal.db.b.b(contentValues, exceptionEntity2, null);
                                                sQLiteDatabaseJ.insert("table_exception_cache", null, contentValues);
                                            } else {
                                                com.oplus.nearx.track.internal.db.b.b(contentValues, exceptionEntity2, ExceptionEntity.convertCursor(cursorQuery));
                                                sQLiteDatabaseJ.update("table_exception_cache", contentValues, "module_id =? AND md5 =? ", strArr);
                                                obj = null;
                                            }
                                            com.oplus.nearx.track.internal.db.b.a(cursorQuery);
                                        } catch (Exception unused2) {
                                            cursor = cursorQuery;
                                            com.oplus.nearx.track.internal.db.b.a(cursor);
                                        } catch (Throwable th2) {
                                            th = th2;
                                            cursor = cursorQuery;
                                            com.oplus.nearx.track.internal.db.b.a(cursor);
                                            com.oplus.nearx.track.internal.db.b.c(sQLiteDatabaseJ);
                                            throw th;
                                        }
                                    }
                                    sQLiteDatabaseJ.setTransactionSuccessful();
                                    com.oplus.nearx.track.internal.db.b.a(cursorQuery);
                                } catch (Exception unused3) {
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            } catch (Throwable th4) {
                                throw th4;
                            }
                        } catch (Exception unused4) {
                            sQLiteDatabaseJ = null;
                        } catch (Throwable th5) {
                            th = th5;
                            sQLiteDatabaseJ = null;
                        }
                        com.oplus.nearx.track.internal.db.b.c(sQLiteDatabaseJ);
                    }
                }
                e eVar = (e) this.f222e;
                int i9 = eVar.f227f + 1;
                eVar.f227f = i9;
                if (i9 >= 5) {
                    eVar.f227f = 0;
                    eVar.f226e.postDelayed(new k(eVar, 3), 0L);
                }
                return Boolean.TRUE;
            default:
                SQLiteDatabase writableDatabase = ((com.oplus.nearx.track.internal.db.c) ((s) this.f222e).f8189a).getWritableDatabase();
                int iN = s.n();
                writableDatabase.beginTransaction();
                try {
                    try {
                        for (Map.Entry entry : ((Map) this.f221b).entrySet()) {
                            int iIntValue = entry.getValue() != null ? ((Integer) entry.getValue()).intValue() : 0;
                            if (iIntValue > 0) {
                                long jLongValue = ((Long) entry.getKey()).longValue();
                                ga.e eVarU = s.u(writableDatabase, (String) this.c, jLongValue, s.o(jLongValue), iN);
                                eVarU.f9180f = a.a.b(((ValidationReason) this.d).getCode(), iIntValue, eVarU.f9180f);
                                eVarU.f9194t = System.currentTimeMillis();
                                s.z(writableDatabase, eVarU);
                            }
                        }
                        writableDatabase.setTransactionSuccessful();
                        break;
                    } catch (Exception e3) {
                        v8.d.d(5, "DataReconciliationDaoImpl", "insertOrUpdateValidationFailedBatch error: appId=" + ((String) this.c) + ", " + e3.getMessage(), e3);
                    }
                    return null;
                } finally {
                    writableDatabase.endTransaction();
                }
        }
    }
}

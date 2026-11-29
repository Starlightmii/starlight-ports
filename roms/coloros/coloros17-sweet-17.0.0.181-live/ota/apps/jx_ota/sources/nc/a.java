package nc;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.appcompat.app.i;
import com.heytap.backup.sdk.common.utils.Constants;
import com.heytap.mcssdk.mode.Message;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import java.util.ArrayList;
import mc.d;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f11907a = {"_id", Constants.MessagerConstants.PATH_KEY, "manualUrl", "autoUrl", "pcdnAutoUrl", ClientDataEntity.COL_STATUS, "createTime", "totalSize", "downloadProgress", "md5", "pieceNum", Message.TYPE, "shardsCount", "shardsNumber", "shardsSize", "flowControlShardsSize"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f11908b = {"_id", "threadId", "downloadInfoId", Constants.MessagerConstants.PATH_KEY, "startPosition", "endPosition", "progress", "shardsNumber", "shardsSize"};

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, i iVar) {
        super(context, "download_info.db", (SQLiteDatabase.CursorFactory) null, 4);
        iVar.getClass();
    }

    public static d b(Cursor cursor) {
        return new d(cursor.getString(cursor.getColumnIndex("_id")), cursor.getString(cursor.getColumnIndex(Constants.MessagerConstants.PATH_KEY)), cursor.getString(cursor.getColumnIndex("manualUrl")), cursor.getString(cursor.getColumnIndex("autoUrl")), cursor.getString(cursor.getColumnIndex("pcdnAutoUrl")), cursor.getString(cursor.getColumnIndex("md5")), cursor.getInt(cursor.getColumnIndex(ClientDataEntity.COL_STATUS)), cursor.getLong(cursor.getColumnIndex("createTime")), cursor.getLong(cursor.getColumnIndex("totalSize")), cursor.getLong(cursor.getColumnIndex("downloadProgress")), cursor.getInt(cursor.getColumnIndex("pieceNum")), cursor.getInt(cursor.getColumnIndex(Message.TYPE)), cursor.getInt(cursor.getColumnIndex("shardsCount")), cursor.getInt(cursor.getColumnIndex("shardsNumber")), cursor.getInt(cursor.getColumnIndex("shardsSize")), cursor.getInt(cursor.getColumnIndex("flowControlShardsSize")));
    }

    public static mc.a c(Cursor cursor) {
        int i9 = cursor.getInt(cursor.getColumnIndex("_id"));
        int i10 = cursor.getInt(cursor.getColumnIndex("threadId"));
        return new mc.a(cursor.getLong(cursor.getColumnIndex("startPosition")), cursor.getString(cursor.getColumnIndex("downloadInfoId")), cursor.getLong(cursor.getColumnIndex("endPosition")), cursor.getString(cursor.getColumnIndex(Constants.MessagerConstants.PATH_KEY)), i9, i10, cursor.getLong(cursor.getColumnIndex("progress")), cursor.getInt(cursor.getColumnIndex("shardsSize")), cursor.getInt(cursor.getColumnIndex("shardsNumber")));
    }

    public final ArrayList a(String str) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = getReadableDatabase().query("download_piece_info", f11908b, "downloadInfoId=?", new String[]{String.valueOf(str)}, null, null, null);
        while (cursorQuery.moveToNext()) {
            try {
                arrayList.add(c(cursorQuery));
            } catch (Throwable th) {
                if (cursorQuery != null) {
                    try {
                        cursorQuery.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        cursorQuery.close();
        return arrayList;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE download_info (_id varchar(255) PRIMARY KEY NOT NULL,path varchar(255) NOT NULL,manualUrl varchar(255) NOT NULL,autoUrl varchar(255) NOT NULL,pcdnAutoUrl varchar(255) NOT NULL,status integer NOT NULL,createTime long NOT NULL,totalSize long NOT NULL,downloadProgress long NOT NULL,md5 varchar(255) NOT NULL,pieceNum integer NOT NULL, type integer NOT NULL,shardsCount integer NOT NULL, shardsNumber integer NOT NULL, shardsSize long  NOT NULL, flowControlShardsSize long  NOT NULL);");
        sQLiteDatabase.execSQL("CREATE TABLE download_piece_info (_id integer PRIMARY KEY NOT NULL,threadId integer NOT NULL,downloadInfoId varchar(255) NOT NULL,path varchar(255) NOT NULL,startPosition long NOT NULL,endPosition long NOT NULL,progress long NOT NULL, shardsNumber integer NOT NULL, shardsSize long  NOT NULL);");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i9, int i10) {
        s4.a.h("DatabaseHelper", "onDowngrade oldVersion=" + i9 + ", newVersion=" + i10);
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS download_info");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS download_piece_info");
        onCreate(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i9, int i10) {
        s4.a.h("DatabaseHelper", "onUpgrade oldVersion=" + i9 + ", newVersion=" + i10);
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS download_info");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS download_piece_info");
        onCreate(sQLiteDatabase);
    }
}

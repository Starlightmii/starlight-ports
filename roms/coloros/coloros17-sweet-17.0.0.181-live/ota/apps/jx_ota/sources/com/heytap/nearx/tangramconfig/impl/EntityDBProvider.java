package com.heytap.nearx.tangramconfig.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.emoji2.text.k;
import com.heytap.backup.sdk.common.plugin.BRPluginConfig;
import com.heytap.backup.sdk.common.utils.Constants;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.api.EntityProvider;
import com.heytap.nearx.tangramconfig.bean.ConfigTrace;
import com.heytap.nearx.tangramconfig.bean.ConfigTraceKt;
import com.heytap.nearx.tangramconfig.bean.CoreEntity;
import com.heytap.nearx.tangramconfig.bean.EntityQueryParams;
import com.heytap.nearx.tangramconfig.db.CloudSQLiteDbHelper;
import com.heytap.nearx.tangramconfig.observable.Scheduler;
import com.heytap.nearx.tangramconfig.statistic.Statistics;
import com.heytap.nearx.tangramconfig.util.LogUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.n;
import kotlin.collections.p;
import kotlin.jvm.internal.j;
import sf.b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0019\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u0013*\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J1\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u00132\u0006\u0010\u0016\u001a\u00020\t2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\t2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u001cH\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010#\u001a\u00020\r2\u0006\u0010 \u001a\u00020\t2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0012H\u0016¢\u0006\u0004\b(\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010)R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010*R\u0014\u0010+\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010\u000b\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010,R\u0018\u0010.\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00063"}, d2 = {"Lcom/heytap/nearx/tangramconfig/impl/EntityDBProvider;", "Lcom/heytap/nearx/tangramconfig/api/EntityProvider;", "Lcom/heytap/nearx/tangramconfig/bean/CoreEntity;", "Landroid/content/Context;", "context", "Lcom/heytap/nearx/tangramconfig/bean/ConfigTrace;", "configTrace", "<init>", "(Landroid/content/Context;Lcom/heytap/nearx/tangramconfig/bean/ConfigTrace;)V", "", Constants.MessagerConstants.PATH_KEY, "configName", "(Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/n;", "ensureDatabase", "()V", "openDatabase", "clearDatabase", "Lcom/heytap/nearx/tangramconfig/bean/EntityQueryParams;", "", "buildQueryParam", "(Lcom/heytap/nearx/tangramconfig/bean/EntityQueryParams;)Ljava/util/List;", "selectorKey", "", "selectorValue", "queryParams", "(Ljava/lang/String;Ljava/util/Map;)Ljava/util/List;", "selection", "", "selectionArgs", "queryConfig", "(Ljava/lang/String;[Ljava/lang/String;)Ljava/util/List;", "configId", "", BRPluginConfig.VERSION, "onConfigChanged", "(Ljava/lang/String;ILjava/lang/String;)V", "", "hasInit", "()Z", "queryEntities", "Landroid/content/Context;", "Lcom/heytap/nearx/tangramconfig/bean/ConfigTrace;", "TAG", "Ljava/lang/String;", "Landroid/database/sqlite/SQLiteDatabase;", "db", "Landroid/database/sqlite/SQLiteDatabase;", "Ljava/util/concurrent/atomic/AtomicInteger;", "queryingCount", "Ljava/util/concurrent/atomic/AtomicInteger;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class EntityDBProvider implements EntityProvider<CoreEntity> {
    private final String TAG;
    private String configName;
    private final ConfigTrace configTrace;
    private final Context context;
    private volatile SQLiteDatabase db;
    private final AtomicInteger queryingCount;

    public EntityDBProvider(Context context, ConfigTrace configTrace) {
        j.g(context, "context");
        j.g(configTrace, "configTrace");
        this.context = context;
        this.configTrace = configTrace;
        this.TAG = "EntityDBProvider";
        this.configName = configName(configTrace.getConfigPath());
        this.queryingCount = new AtomicInteger(0);
    }

    private final List<CoreEntity> buildQueryParam(EntityQueryParams entityQueryParams) {
        Map<String, String> queryMap = entityQueryParams.getQueryMap();
        if (queryMap != null && !queryMap.isEmpty()) {
            return queryParams("=", entityQueryParams.getQueryMap());
        }
        Map<String, String> queryLike = entityQueryParams.getQueryLike();
        return (queryLike == null || queryLike.isEmpty()) ? queryConfig(null, null) : queryParams("LIKE", entityQueryParams.getQueryLike());
    }

    private final void clearDatabase() {
        SQLiteDatabase sQLiteDatabase = this.db;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.close();
        }
        this.db = null;
    }

    private final String configName(String path) {
        String name = path.length() == 0 ? "" : new File(path).getName();
        j.f(name, "path.let {\n            i…e File(it).name\n        }");
        return name;
    }

    private final void ensureDatabase() {
        if (this.db == null && ConfigTraceKt.isExist(this.configTrace.getState())) {
            this.configName = configName(this.configTrace.getConfigPath());
            LogUtils.e$default(LogUtils.INSTANCE, this.TAG, "ensureDatabase ,configName : " + this.configName, null, new Object[0], 4, null);
            String str = this.configName;
            if (str == null || str.length() == 0) {
                return;
            }
            File databasePath = this.context.getDatabasePath(this.configName);
            if (databasePath == null || databasePath.exists()) {
                openDatabase();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onConfigChanged$lambda$1(EntityDBProvider this$0, String configId, String path) {
        j.g(this$0, "this$0");
        j.g(configId, "$configId");
        j.g(path, "$path");
        this$0.configTrace.getDirConfig().clearConfig$com_heytap_nearx_tangramconfig(configId, 1, new File(path));
    }

    private final void openDatabase() {
        if (this.db == null) {
            synchronized (this) {
                if (this.db == null) {
                    this.db = new CloudSQLiteDbHelper(this.context, this.configName, 1).getWritableDatabase();
                }
            }
        }
    }

    @SuppressLint({"Range"})
    private final synchronized List<CoreEntity> queryConfig(String selection, String[] selectionArgs) {
        try {
            LogUtils logUtils = LogUtils.INSTANCE;
            LogUtils.d$default(logUtils, this.TAG, "queryConfig selection : " + selection + " ,selectionArgs : " + selectionArgs, null, new Object[0], 4, null);
            ArrayList arrayList = new ArrayList();
            SQLiteDatabase sQLiteDatabase = this.db;
            Cursor cursorQuery = sQLiteDatabase != null ? sQLiteDatabase.query(CoreEntity.TABLE, null, selection, selectionArgs, null, null, null) : null;
            if (cursorQuery == null) {
                LogUtils.e$default(logUtils, this.TAG, "queryConfig error ,message : " + cursorQuery + " is null", null, new Object[0], 4, null);
                return arrayList;
            }
            while (cursorQuery.moveToNext()) {
                try {
                    try {
                        String string = cursorQuery.getColumnIndex(CoreEntity.DATA1) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA1)) : "";
                        j.f(string, "if(cursor.getColumnIndex…oreEntity.DATA1)) else \"\"");
                        String string2 = cursorQuery.getColumnIndex(CoreEntity.DATA2) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA2)) : "";
                        j.f(string2, "if(cursor.getColumnIndex…oreEntity.DATA2)) else \"\"");
                        String string3 = cursorQuery.getColumnIndex(CoreEntity.DATA3) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA3)) : "";
                        j.f(string3, "if(cursor.getColumnIndex…oreEntity.DATA3)) else \"\"");
                        String string4 = cursorQuery.getColumnIndex(CoreEntity.DATA4) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA4)) : "";
                        j.f(string4, "if(cursor.getColumnIndex…oreEntity.DATA4)) else \"\"");
                        String string5 = cursorQuery.getColumnIndex(CoreEntity.DATA5) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA5)) : "";
                        j.f(string5, "if(cursor.getColumnIndex…oreEntity.DATA5)) else \"\"");
                        String string6 = cursorQuery.getColumnIndex(CoreEntity.DATA6) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA6)) : "";
                        j.f(string6, "if(cursor.getColumnIndex…oreEntity.DATA6)) else \"\"");
                        String string7 = cursorQuery.getColumnIndex(CoreEntity.DATA7) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA7)) : "";
                        j.f(string7, "if(cursor.getColumnIndex…oreEntity.DATA7)) else \"\"");
                        String string8 = cursorQuery.getColumnIndex(CoreEntity.DATA8) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA8)) : "";
                        j.f(string8, "if(cursor.getColumnIndex…oreEntity.DATA8)) else \"\"");
                        String string9 = cursorQuery.getColumnIndex(CoreEntity.DATA9) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA9)) : "";
                        j.f(string9, "if(cursor.getColumnIndex…oreEntity.DATA9)) else \"\"");
                        String string10 = cursorQuery.getColumnIndex(CoreEntity.DATA10) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA10)) : "";
                        j.f(string10, "if(cursor.getColumnIndex…reEntity.DATA10)) else \"\"");
                        String str = string8;
                        String string11 = cursorQuery.getColumnIndex(CoreEntity.DATA11) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA11)) : "";
                        j.f(string11, "if(cursor.getColumnIndex…reEntity.DATA11)) else \"\"");
                        String str2 = string11;
                        String string12 = cursorQuery.getColumnIndex(CoreEntity.DATA12) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA12)) : "";
                        j.f(string12, "if(cursor.getColumnIndex…reEntity.DATA12)) else \"\"");
                        String str3 = string12;
                        String string13 = cursorQuery.getColumnIndex(CoreEntity.DATA13) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA13)) : "";
                        j.f(string13, "if(cursor.getColumnIndex…reEntity.DATA13)) else \"\"");
                        String str4 = string13;
                        String string14 = cursorQuery.getColumnIndex(CoreEntity.DATA14) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA14)) : "";
                        j.f(string14, "if(cursor.getColumnIndex…reEntity.DATA14)) else \"\"");
                        String str5 = string14;
                        String string15 = cursorQuery.getColumnIndex(CoreEntity.DATA15) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA15)) : "";
                        j.f(string15, "if(cursor.getColumnIndex…reEntity.DATA15)) else \"\"");
                        String str6 = string15;
                        String string16 = cursorQuery.getColumnIndex(CoreEntity.DATA16) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA16)) : "";
                        j.f(string16, "if(cursor.getColumnIndex…reEntity.DATA16)) else \"\"");
                        String str7 = string16;
                        String string17 = cursorQuery.getColumnIndex(CoreEntity.DATA17) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA17)) : "";
                        j.f(string17, "if(cursor.getColumnIndex…reEntity.DATA17)) else \"\"");
                        String str8 = string17;
                        String string18 = cursorQuery.getColumnIndex(CoreEntity.DATA18) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA18)) : "";
                        j.f(string18, "if(cursor.getColumnIndex…reEntity.DATA18)) else \"\"");
                        String str9 = string18;
                        String string19 = cursorQuery.getColumnIndex(CoreEntity.DATA19) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA19)) : "";
                        j.f(string19, "if(cursor.getColumnIndex…reEntity.DATA19)) else \"\"");
                        String str10 = string19;
                        String string20 = cursorQuery.getColumnIndex(CoreEntity.DATA20) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA20)) : "";
                        j.f(string20, "if(cursor.getColumnIndex…reEntity.DATA20)) else \"\"");
                        String str11 = string20;
                        String string21 = cursorQuery.getColumnIndex(CoreEntity.DATA21) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA21)) : "";
                        j.f(string21, "if(cursor.getColumnIndex…reEntity.DATA21)) else \"\"");
                        String str12 = string21;
                        String string22 = cursorQuery.getColumnIndex(CoreEntity.DATA22) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA22)) : "";
                        j.f(string22, "if(cursor.getColumnIndex…reEntity.DATA22)) else \"\"");
                        String str13 = string22;
                        String string23 = cursorQuery.getColumnIndex(CoreEntity.DATA23) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA23)) : "";
                        j.f(string23, "if(cursor.getColumnIndex…reEntity.DATA23)) else \"\"");
                        String str14 = string23;
                        String string24 = cursorQuery.getColumnIndex(CoreEntity.DATA24) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA24)) : "";
                        j.f(string24, "if(cursor.getColumnIndex…reEntity.DATA24)) else \"\"");
                        String str15 = string24;
                        String string25 = cursorQuery.getColumnIndex(CoreEntity.DATA25) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA25)) : "";
                        j.f(string25, "if(cursor.getColumnIndex…reEntity.DATA25)) else \"\"");
                        String str16 = string25;
                        String string26 = cursorQuery.getColumnIndex(CoreEntity.DATA26) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA26)) : "";
                        j.f(string26, "if(cursor.getColumnIndex…reEntity.DATA26)) else \"\"");
                        String str17 = string26;
                        String string27 = cursorQuery.getColumnIndex(CoreEntity.DATA27) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA27)) : "";
                        j.f(string27, "if(cursor.getColumnIndex…reEntity.DATA27)) else \"\"");
                        String str18 = string27;
                        String string28 = cursorQuery.getColumnIndex(CoreEntity.DATA28) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA28)) : "";
                        j.f(string28, "if(cursor.getColumnIndex…reEntity.DATA28)) else \"\"");
                        String str19 = string28;
                        String string29 = cursorQuery.getColumnIndex(CoreEntity.DATA29) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA29)) : "";
                        j.f(string29, "if(cursor.getColumnIndex…reEntity.DATA29)) else \"\"");
                        String str20 = string29;
                        String string30 = cursorQuery.getColumnIndex(CoreEntity.DATA30) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA30)) : "";
                        j.f(string30, "if(cursor.getColumnIndex…reEntity.DATA30)) else \"\"");
                        String str21 = string30;
                        String string31 = cursorQuery.getColumnIndex(CoreEntity.DATA31) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA31)) : "";
                        j.f(string31, "if(cursor.getColumnIndex…reEntity.DATA31)) else \"\"");
                        String str22 = string31;
                        String string32 = cursorQuery.getColumnIndex(CoreEntity.DATA32) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA32)) : "";
                        j.f(string32, "if(cursor.getColumnIndex…reEntity.DATA32)) else \"\"");
                        String str23 = string32;
                        String string33 = cursorQuery.getColumnIndex(CoreEntity.DATA33) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA33)) : "";
                        j.f(string33, "if(cursor.getColumnIndex…reEntity.DATA33)) else \"\"");
                        String str24 = string33;
                        String string34 = cursorQuery.getColumnIndex(CoreEntity.DATA34) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA34)) : "";
                        j.f(string34, "if(cursor.getColumnIndex…reEntity.DATA34)) else \"\"");
                        String str25 = string34;
                        String string35 = cursorQuery.getColumnIndex(CoreEntity.DATA35) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA35)) : "";
                        j.f(string35, "if(cursor.getColumnIndex…reEntity.DATA35)) else \"\"");
                        String str26 = string35;
                        String string36 = cursorQuery.getColumnIndex(CoreEntity.DATA36) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA36)) : "";
                        j.f(string36, "if(cursor.getColumnIndex…reEntity.DATA36)) else \"\"");
                        String str27 = string36;
                        String string37 = cursorQuery.getColumnIndex(CoreEntity.DATA37) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA37)) : "";
                        j.f(string37, "if(cursor.getColumnIndex…reEntity.DATA37)) else \"\"");
                        String str28 = string37;
                        String string38 = cursorQuery.getColumnIndex(CoreEntity.DATA38) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA38)) : "";
                        j.f(string38, "if(cursor.getColumnIndex…reEntity.DATA38)) else \"\"");
                        String str29 = string38;
                        String string39 = cursorQuery.getColumnIndex(CoreEntity.DATA39) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA39)) : "";
                        j.f(string39, "if(cursor.getColumnIndex…reEntity.DATA39)) else \"\"");
                        String str30 = string39;
                        String string40 = cursorQuery.getColumnIndex(CoreEntity.DATA40) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA40)) : "";
                        j.f(string40, "if(cursor.getColumnIndex…reEntity.DATA40)) else \"\"");
                        String str31 = string40;
                        String string41 = cursorQuery.getColumnIndex(CoreEntity.DATA41) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA41)) : "";
                        j.f(string41, "if(cursor.getColumnIndex…reEntity.DATA41)) else \"\"");
                        String str32 = string41;
                        String string42 = cursorQuery.getColumnIndex(CoreEntity.DATA42) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA42)) : "";
                        j.f(string42, "if(cursor.getColumnIndex…reEntity.DATA42)) else \"\"");
                        String str33 = string42;
                        String string43 = cursorQuery.getColumnIndex(CoreEntity.DATA43) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA43)) : "";
                        j.f(string43, "if(cursor.getColumnIndex…reEntity.DATA43)) else \"\"");
                        String str34 = string43;
                        String string44 = cursorQuery.getColumnIndex(CoreEntity.DATA44) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA44)) : "";
                        j.f(string44, "if(cursor.getColumnIndex…reEntity.DATA44)) else \"\"");
                        String str35 = string44;
                        String string45 = cursorQuery.getColumnIndex(CoreEntity.DATA45) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA45)) : "";
                        j.f(string45, "if(cursor.getColumnIndex…reEntity.DATA45)) else \"\"");
                        String str36 = string45;
                        String string46 = cursorQuery.getColumnIndex(CoreEntity.DATA46) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA46)) : "";
                        j.f(string46, "if(cursor.getColumnIndex…reEntity.DATA46)) else \"\"");
                        String str37 = string46;
                        String string47 = cursorQuery.getColumnIndex(CoreEntity.DATA47) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA47)) : "";
                        j.f(string47, "if(cursor.getColumnIndex…reEntity.DATA47)) else \"\"");
                        String str38 = string47;
                        String string48 = cursorQuery.getColumnIndex(CoreEntity.DATA48) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA48)) : "";
                        j.f(string48, "if(cursor.getColumnIndex…reEntity.DATA48)) else \"\"");
                        String str39 = string48;
                        String string49 = cursorQuery.getColumnIndex(CoreEntity.DATA49) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA49)) : "";
                        j.f(string49, "if(cursor.getColumnIndex…reEntity.DATA49)) else \"\"");
                        String str40 = string49;
                        String string50 = cursorQuery.getColumnIndex(CoreEntity.DATA50) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA50)) : "";
                        j.f(string50, "if(cursor.getColumnIndex…reEntity.DATA50)) else \"\"");
                        String str41 = string50;
                        String string51 = cursorQuery.getColumnIndex(CoreEntity.DATA51) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA51)) : "";
                        j.f(string51, "if(cursor.getColumnIndex…reEntity.DATA51)) else \"\"");
                        String str42 = string51;
                        String string52 = cursorQuery.getColumnIndex(CoreEntity.DATA52) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA52)) : "";
                        j.f(string52, "if(cursor.getColumnIndex…reEntity.DATA52)) else \"\"");
                        String str43 = string52;
                        String string53 = cursorQuery.getColumnIndex(CoreEntity.DATA53) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA53)) : "";
                        j.f(string53, "if(cursor.getColumnIndex…reEntity.DATA53)) else \"\"");
                        String str44 = string53;
                        String string54 = cursorQuery.getColumnIndex(CoreEntity.DATA54) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA54)) : "";
                        j.f(string54, "if(cursor.getColumnIndex…reEntity.DATA54)) else \"\"");
                        String str45 = string54;
                        String string55 = cursorQuery.getColumnIndex(CoreEntity.DATA55) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA55)) : "";
                        j.f(string55, "if(cursor.getColumnIndex…reEntity.DATA55)) else \"\"");
                        String str46 = string55;
                        String string56 = cursorQuery.getColumnIndex(CoreEntity.DATA56) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA56)) : "";
                        j.f(string56, "if(cursor.getColumnIndex…reEntity.DATA56)) else \"\"");
                        String str47 = string56;
                        String string57 = cursorQuery.getColumnIndex(CoreEntity.DATA57) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA57)) : "";
                        j.f(string57, "if(cursor.getColumnIndex…reEntity.DATA57)) else \"\"");
                        String str48 = string57;
                        String string58 = cursorQuery.getColumnIndex(CoreEntity.DATA58) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA58)) : "";
                        j.f(string58, "if(cursor.getColumnIndex…reEntity.DATA58)) else \"\"");
                        String str49 = string58;
                        String string59 = cursorQuery.getColumnIndex(CoreEntity.DATA59) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA59)) : "";
                        j.f(string59, "if(cursor.getColumnIndex…reEntity.DATA59)) else \"\"");
                        String str50 = string59;
                        String string60 = cursorQuery.getColumnIndex(CoreEntity.DATA60) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA60)) : "";
                        j.f(string60, "if(cursor.getColumnIndex…reEntity.DATA60)) else \"\"");
                        String str51 = string60;
                        String string61 = cursorQuery.getColumnIndex(CoreEntity.DATA61) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA61)) : "";
                        j.f(string61, "if(cursor.getColumnIndex…reEntity.DATA61)) else \"\"");
                        String str52 = string61;
                        String string62 = cursorQuery.getColumnIndex(CoreEntity.DATA62) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA62)) : "";
                        j.f(string62, "if(cursor.getColumnIndex…reEntity.DATA62)) else \"\"");
                        String str53 = string62;
                        String string63 = cursorQuery.getColumnIndex(CoreEntity.DATA63) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA63)) : "";
                        j.f(string63, "if(cursor.getColumnIndex…reEntity.DATA63)) else \"\"");
                        String str54 = string63;
                        String string64 = cursorQuery.getColumnIndex(CoreEntity.DATA64) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA64)) : "";
                        j.f(string64, "if(cursor.getColumnIndex…reEntity.DATA64)) else \"\"");
                        String str55 = string64;
                        String string65 = cursorQuery.getColumnIndex(CoreEntity.DATA65) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA65)) : "";
                        j.f(string65, "if(cursor.getColumnIndex…reEntity.DATA65)) else \"\"");
                        String str56 = string65;
                        String string66 = cursorQuery.getColumnIndex(CoreEntity.DATA66) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA66)) : "";
                        j.f(string66, "if(cursor.getColumnIndex…reEntity.DATA66)) else \"\"");
                        String str57 = string66;
                        String string67 = cursorQuery.getColumnIndex(CoreEntity.DATA67) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA67)) : "";
                        j.f(string67, "if(cursor.getColumnIndex…reEntity.DATA67)) else \"\"");
                        String str58 = string67;
                        String string68 = cursorQuery.getColumnIndex(CoreEntity.DATA68) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA68)) : "";
                        j.f(string68, "if(cursor.getColumnIndex…reEntity.DATA68)) else \"\"");
                        String str59 = string68;
                        String string69 = cursorQuery.getColumnIndex(CoreEntity.DATA69) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA69)) : "";
                        j.f(string69, "if(cursor.getColumnIndex…reEntity.DATA69)) else \"\"");
                        String str60 = string69;
                        String string70 = cursorQuery.getColumnIndex(CoreEntity.DATA70) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA70)) : "";
                        j.f(string70, "if(cursor.getColumnIndex…reEntity.DATA70)) else \"\"");
                        String str61 = string70;
                        String string71 = cursorQuery.getColumnIndex(CoreEntity.DATA71) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA71)) : "";
                        j.f(string71, "if(cursor.getColumnIndex…reEntity.DATA71)) else \"\"");
                        String str62 = string71;
                        String string72 = cursorQuery.getColumnIndex(CoreEntity.DATA72) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA72)) : "";
                        j.f(string72, "if(cursor.getColumnIndex…reEntity.DATA72)) else \"\"");
                        String str63 = string72;
                        String string73 = cursorQuery.getColumnIndex(CoreEntity.DATA73) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA73)) : "";
                        j.f(string73, "if(cursor.getColumnIndex…reEntity.DATA73)) else \"\"");
                        String str64 = string73;
                        String string74 = cursorQuery.getColumnIndex(CoreEntity.DATA74) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA74)) : "";
                        j.f(string74, "if(cursor.getColumnIndex…reEntity.DATA74)) else \"\"");
                        String str65 = string74;
                        String string75 = cursorQuery.getColumnIndex(CoreEntity.DATA75) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA75)) : "";
                        j.f(string75, "if(cursor.getColumnIndex…reEntity.DATA75)) else \"\"");
                        String str66 = string75;
                        String string76 = cursorQuery.getColumnIndex(CoreEntity.DATA76) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA76)) : "";
                        j.f(string76, "if(cursor.getColumnIndex…reEntity.DATA76)) else \"\"");
                        String str67 = string76;
                        String string77 = cursorQuery.getColumnIndex(CoreEntity.DATA77) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA77)) : "";
                        j.f(string77, "if(cursor.getColumnIndex…reEntity.DATA77)) else \"\"");
                        String str68 = string77;
                        String string78 = cursorQuery.getColumnIndex(CoreEntity.DATA78) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA78)) : "";
                        j.f(string78, "if(cursor.getColumnIndex…reEntity.DATA78)) else \"\"");
                        String str69 = string78;
                        String string79 = cursorQuery.getColumnIndex(CoreEntity.DATA79) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA79)) : "";
                        j.f(string79, "if(cursor.getColumnIndex…reEntity.DATA79)) else \"\"");
                        String str70 = string79;
                        String string80 = cursorQuery.getColumnIndex(CoreEntity.DATA80) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA80)) : "";
                        j.f(string80, "if(cursor.getColumnIndex…reEntity.DATA80)) else \"\"");
                        String str71 = string80;
                        String string81 = cursorQuery.getColumnIndex(CoreEntity.DATA81) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA81)) : "";
                        j.f(string81, "if(cursor.getColumnIndex…reEntity.DATA81)) else \"\"");
                        String str72 = string81;
                        String string82 = cursorQuery.getColumnIndex(CoreEntity.DATA82) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA82)) : "";
                        j.f(string82, "if(cursor.getColumnIndex…reEntity.DATA82)) else \"\"");
                        String str73 = string82;
                        String string83 = cursorQuery.getColumnIndex(CoreEntity.DATA83) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA83)) : "";
                        j.f(string83, "if(cursor.getColumnIndex…reEntity.DATA83)) else \"\"");
                        String str74 = string83;
                        String string84 = cursorQuery.getColumnIndex(CoreEntity.DATA84) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA84)) : "";
                        j.f(string84, "if(cursor.getColumnIndex…reEntity.DATA84)) else \"\"");
                        String str75 = string84;
                        String string85 = cursorQuery.getColumnIndex(CoreEntity.DATA85) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA85)) : "";
                        j.f(string85, "if(cursor.getColumnIndex…reEntity.DATA85)) else \"\"");
                        String str76 = string85;
                        String string86 = cursorQuery.getColumnIndex(CoreEntity.DATA86) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA86)) : "";
                        j.f(string86, "if(cursor.getColumnIndex…reEntity.DATA86)) else \"\"");
                        String str77 = string86;
                        String string87 = cursorQuery.getColumnIndex(CoreEntity.DATA87) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA87)) : "";
                        j.f(string87, "if(cursor.getColumnIndex…reEntity.DATA87)) else \"\"");
                        String str78 = string87;
                        String string88 = cursorQuery.getColumnIndex(CoreEntity.DATA88) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA88)) : "";
                        j.f(string88, "if(cursor.getColumnIndex…reEntity.DATA88)) else \"\"");
                        String str79 = string88;
                        String string89 = cursorQuery.getColumnIndex(CoreEntity.DATA89) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA89)) : "";
                        j.f(string89, "if(cursor.getColumnIndex…reEntity.DATA89)) else \"\"");
                        String str80 = string89;
                        String string90 = cursorQuery.getColumnIndex(CoreEntity.DATA90) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA90)) : "";
                        j.f(string90, "if(cursor.getColumnIndex…reEntity.DATA90)) else \"\"");
                        String str81 = string90;
                        String string91 = cursorQuery.getColumnIndex(CoreEntity.DATA91) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA91)) : "";
                        j.f(string91, "if(cursor.getColumnIndex…reEntity.DATA91)) else \"\"");
                        String str82 = string91;
                        String string92 = cursorQuery.getColumnIndex(CoreEntity.DATA92) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA92)) : "";
                        j.f(string92, "if(cursor.getColumnIndex…reEntity.DATA92)) else \"\"");
                        String str83 = string92;
                        String string93 = cursorQuery.getColumnIndex(CoreEntity.DATA93) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA93)) : "";
                        j.f(string93, "if(cursor.getColumnIndex…reEntity.DATA93)) else \"\"");
                        String str84 = string93;
                        String string94 = cursorQuery.getColumnIndex(CoreEntity.DATA94) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA94)) : "";
                        j.f(string94, "if(cursor.getColumnIndex…reEntity.DATA94)) else \"\"");
                        String str85 = string94;
                        String string95 = cursorQuery.getColumnIndex(CoreEntity.DATA95) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA95)) : "";
                        j.f(string95, "if(cursor.getColumnIndex…reEntity.DATA95)) else \"\"");
                        String str86 = string95;
                        String string96 = cursorQuery.getColumnIndex(CoreEntity.DATA96) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA96)) : "";
                        j.f(string96, "if(cursor.getColumnIndex…reEntity.DATA96)) else \"\"");
                        String str87 = string96;
                        String string97 = cursorQuery.getColumnIndex(CoreEntity.DATA97) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA97)) : "";
                        j.f(string97, "if(cursor.getColumnIndex…reEntity.DATA97)) else \"\"");
                        String str88 = string97;
                        String string98 = cursorQuery.getColumnIndex(CoreEntity.DATA98) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA98)) : "";
                        j.f(string98, "if(cursor.getColumnIndex…reEntity.DATA98)) else \"\"");
                        String str89 = string98;
                        String string99 = cursorQuery.getColumnIndex(CoreEntity.DATA99) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA99)) : "";
                        j.f(string99, "if(cursor.getColumnIndex…reEntity.DATA99)) else \"\"");
                        String str90 = string99;
                        String string100 = cursorQuery.getColumnIndex(CoreEntity.DATA100) != -1 ? cursorQuery.getString(cursorQuery.getColumnIndex(CoreEntity.DATA100)) : "";
                        j.f(string100, "if(cursor.getColumnIndex…eEntity.DATA100)) else \"\"");
                        arrayList.add(new CoreEntity(0L, string, string2, string3, string4, string5, string6, string7, str, string9, string10, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, str18, str19, str20, str21, str22, str23, str24, str25, str26, str27, str28, str29, str30, str31, str32, str33, str34, str35, str36, str37, str38, str39, str40, str41, str42, str43, str44, str45, str46, str47, str48, str49, str50, str51, str52, str53, str54, str55, str56, str57, str58, str59, str60, str61, str62, str63, str64, str65, str66, str67, str68, str69, str70, str71, str72, str73, str74, str75, str76, str77, str78, str79, str80, str81, str82, str83, str84, str85, str86, str87, str88, str89, str90, string100));
                    } catch (Exception e3) {
                        LogUtils.e$default(LogUtils.INSTANCE, this.TAG, "queryConfig error ,message : " + e3.getMessage(), null, new Object[0], 4, null);
                    }
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
            cursorQuery.close();
            return arrayList;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private final List<CoreEntity> queryParams(String selectorKey, Map<String, String> selectorValue) {
        List<CoreEntity> listQueryConfig;
        String str = n.D0(selectorValue.keySet(), dc.a.u(" ", selectorKey, " ? and "), null, null, new b() { // from class: com.heytap.nearx.tangramconfig.impl.EntityDBProvider$queryParams$where$1
            @Override // sf.b
            public final CharSequence invoke(String it) {
                j.g(it, "it");
                return it;
            }
        }, 30) + ' ' + selectorKey + " ?";
        if (j.b(selectorKey, "LIKE")) {
            Collection<String> collectionValues = selectorValue.values();
            ArrayList arrayList = new ArrayList(p.u0(collectionValues));
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                arrayList.add("%" + ((String) it.next()) + '%');
            }
            Object[] array = arrayList.toArray(new String[0]);
            j.e(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            listQueryConfig = queryConfig(str, (String[]) array);
        } else {
            Object[] array2 = selectorValue.values().toArray(new String[0]);
            j.e(array2, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            listQueryConfig = queryConfig(str, (String[]) array2);
        }
        Statistics.INSTANCE.recordQueryStatistic(this.configTrace, (listQueryConfig == null || listQueryConfig.isEmpty()) ? "false" : "true");
        return listQueryConfig;
    }

    @Override // com.heytap.nearx.tangramconfig.api.EntityProvider
    public boolean hasInit() {
        return ConfigTraceKt.isExist(this.configTrace.getState());
    }

    @Override // com.heytap.nearx.tangramconfig.api.EntityProvider
    public void onConfigChanged(String configId, int version, String path) {
        File databasePath;
        j.g(configId, "configId");
        j.g(path, "path");
        String strConfigName = configName(path);
        LogUtils.d$default(LogUtils.INSTANCE, this.TAG, "onConfigChanged ,path : ".concat(path), null, new Object[0], 4, null);
        if (strConfigName.length() > 0 && !j.b(strConfigName, this.configName) && (databasePath = this.context.getDatabasePath(strConfigName)) != null && databasePath.exists()) {
            this.configName = strConfigName;
        } else if (version == -1) {
            Scheduler.INSTANCE.executeIO(new k(this, 4, configId, path));
        }
        if (this.configTrace.getConfigVersion() == version && j.b(this.configTrace.getConfigPath(), path)) {
            return;
        }
        this.configTrace.setConfigVersion(version);
        this.configTrace.setConfigPath(path);
    }

    @Override // com.heytap.nearx.tangramconfig.api.EntityProvider
    public List<CoreEntity> queryEntities(EntityQueryParams queryParams) {
        j.g(queryParams, "queryParams");
        List<CoreEntity> list = EmptyList.INSTANCE;
        try {
            if (!ConfigTraceKt.isExist(this.configTrace.getState())) {
                return list;
            }
            try {
                this.queryingCount.incrementAndGet();
                ensureDatabase();
                List<CoreEntity> listBuildQueryParam = buildQueryParam(queryParams);
                List<CoreEntity> list2 = listBuildQueryParam;
                if (list2 != null && !list2.isEmpty()) {
                    list = listBuildQueryParam;
                }
                return list;
            } catch (Exception e3) {
                LogUtils.e$default(LogUtils.INSTANCE, this.TAG, "queryEntities error ,message : " + e3.getMessage(), null, new Object[0], 4, null);
                return list;
            }
        } finally {
            this.queryingCount.decrementAndGet();
            if (this.queryingCount.get() <= 0) {
                clearDatabase();
            }
        }
    }
}

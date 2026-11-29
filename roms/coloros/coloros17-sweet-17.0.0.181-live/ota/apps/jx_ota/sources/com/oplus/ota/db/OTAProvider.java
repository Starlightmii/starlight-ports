package com.oplus.ota.db;

import android.content.ContentProvider;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import android.os.Bundle;
import android.os.UserManager;
import android.provider.Settings;
import android.text.TextUtils;
import com.heytap.backup.sdk.common.utils.Constants;
import com.heytap.mcssdk.mode.Message;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.oplus.ota.OTAApplication;
import com.oplus.ota.OplusRecoverySystem;
import dc.a;
import hd.b;
import hd.t;
import ic.c;
import ic.e;
import ic.f;
import ic.i;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import n8.g;
import n8.k;
import n8.l;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class OTAProvider extends ContentProvider {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f7941b;
    public static final UriMatcher c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f7942a;

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        c = uriMatcher;
        uriMatcher.addURI("com.oplus.ota", "pkgList", 1);
        HashMap map = new HashMap();
        f7941b = map;
        map.put("_id", "_id");
        map.put("package_name", "package_name");
        map.put("version_name", "version_name");
        map.put(Message.TYPE, Message.TYPE);
        map.put("size", "size");
        map.put("md5", "md5");
        map.put("url", "url");
        map.put("active_url", "active_url");
        map.put("download_state", "download_state");
        map.put("downloaded_size", "downloaded_size");
        map.put(Constants.MessagerConstants.PATH_KEY, Constants.MessagerConstants.PATH_KEY);
        map.put(com.heytap.msp.okipc.Constants.ID, com.heytap.msp.okipc.Constants.ID);
        map.put("streaming_property_files", "streaming_property_files");
        map.put("streaming_extra_params", "streaming_extra_params");
        map.put("streaming_properties", "streaming_properties");
        map.put("apk_sota_name", "apk_sota_name");
        map.put("apk_sota_version", "apk_sota_version");
        map.put("apk_request_version", "apk_request_version");
        map.put("size_all", "size_all");
        map.put("md5_all", "md5_all");
        map.put("patch_result", "patch_result");
        map.put("patch_fail_reason", "patch_fail_reason");
        map.put("shards_size", "shards_size");
        map.put("pcdn_auto_url", "pcdn_auto_url");
        map.put("rus_code", "rus_code");
        map.put("rus_package_names", "rus_package_names");
        map.put("rus_is_txt", "rus_is_txt");
        map.put("source_md5", "source_md5");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0056  */
    @Override // android.content.ContentProvider
    public final Bundle call(String str, String str2, Bundle bundle) {
        String str3;
        boolean z10;
        String callingPackage = getCallingPackage();
        StringBuilder sbL = a.l("method=", str, ", arg=", str2, " from ");
        sbL.append(callingPackage);
        l.c("OTAProvider", sbL.toString());
        g.F(getContext(), callingPackage);
        if (TextUtils.isEmpty(callingPackage) || TextUtils.isEmpty(str)) {
            return null;
        }
        str.getClass();
        switch (str) {
            case "callRecoveryUpdate":
                if (bundle == null) {
                    l.c("OTAProvider", "extras is wrong!!");
                    return null;
                }
                if (ec.g.m()) {
                    l.c("OTAProvider", "ab update policy, do not install");
                    return null;
                }
                l.c("OTAProvider", "recovery update");
                ArrayList<String> stringArrayList = bundle.getStringArrayList("files");
                ArrayList arrayList = new ArrayList();
                if (stringArrayList != null) {
                    for (String str4 : stringArrayList) {
                        if (!TextUtils.isEmpty(str4)) {
                            arrayList.add(new File(str4));
                        }
                    }
                }
                try {
                    OplusRecoverySystem.installOplusOtaPackage(OTAApplication.f7930i, arrayList);
                    break;
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
                throw new SecurityException("call recovery update exception, some error happen");
            case "callOtaInfoFormAutoTestTool":
                if (!"com.test.autoupdatetool".equals(callingPackage)) {
                    l.c("OTAProvider", "no right to CALL_OTA_INFO_FORM_AUTO_TEST_TOOL");
                    return null;
                }
                l.c("OTAProvider", "callOtaInfoFormAutoTestTool");
                Bundle bundle2 = new Bundle();
                JSONObject jSONObject = new JSONObject();
                String strI = f.f9938f.i("new_otaVersion");
                int iE = f.f9938f.e(-1, "update_state");
                float fD = f.f9938f.d("ab_update_progress_float");
                float fD2 = f.f9938f.d("ab_finalizing_progress_float");
                String strI2 = f.f9938f.i("new_version_type");
                try {
                    jSONObject.put("new_otaVersion", strI);
                    jSONObject.put("update_state", String.valueOf(iE));
                    jSONObject.put("new_version_type", strI2);
                    jSONObject.put("ab_update_progress_float", String.valueOf(fD));
                    jSONObject.put("ab_finalizing_progress_float", String.valueOf(fD2));
                    break;
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
                l.c("OTAProvider", "query success :" + jSONObject);
                bundle2.putString(ClientDataEntity.COL_DATA, jSONObject.toString());
                return bundle2;
            case "callExternalGetOtaInfo":
                l.c("OTAProvider", "callExternalGetOtaInfo");
                Bundle bundle3 = new Bundle();
                JSONObject jSONObject2 = new JSONObject();
                int iE2 = f.f9938f.e(-1, "update_state");
                String strI3 = f.f9938f.i("new_romVer");
                String strI4 = f.f9938f.i("new_colorosVersion");
                String strI5 = f.f9938f.i("new_androidVersion");
                String strI6 = f.f9938f.i("new_otaVersion");
                String string = Settings.Global.getString(getContext().getContentResolver(), "recordOtaRecruitAid");
                Boolean boolValueOf = Boolean.valueOf(f.f9938f.c("is_recruit", false));
                int iE3 = f.f9938f.e(-1, "local_update_failed_error_code");
                String strI7 = f.f9938f.i("old_versionTypeH5");
                int iN0 = g.n0();
                try {
                    jSONObject2.put("have_update", k.f11872h.contains(Integer.valueOf(iE2)));
                    jSONObject2.put("new_romVer", strI3);
                    jSONObject2.put("new_colorOSVer", strI4);
                    jSONObject2.put("new_androidVer", strI5);
                    jSONObject2.put("new_otaVersion", strI6);
                    jSONObject2.put("updateStates", iN0);
                    jSONObject2.put("inRecruit", boolValueOf);
                    if (string == null) {
                        string = "";
                    }
                    jSONObject2.put("recruitId", string);
                    jSONObject2.put("localUpdateFailedErrorCode", iE3);
                    jSONObject2.put("oldVersionTypeH5", strI7);
                    jSONObject2.put("otaState", iE2);
                    str3 = "OTAProvider";
                } catch (JSONException e11) {
                    str3 = "OTAProvider";
                    a.t(e11, new StringBuilder("JSONException : "), str3);
                }
                l.c(str3, "query success :" + jSONObject2);
                bundle3.putString(ClientDataEntity.COL_DATA, jSONObject2.toString());
                return bundle3;
            case "setOtaInfoFormAutoTestTool":
                if (bundle == null) {
                    l.c("OTAProvider", "extras is wrong!!");
                    return null;
                }
                if ("com.test.autoupdatetool".equals(callingPackage) || "com.oplus.autotest.otacheck".equals(callingPackage)) {
                    l.c("OTAProvider", "setOtaInfoFormAutoTestTool");
                    i.f9941f.p("last_install_failed", bundle.getBoolean("last_install_failed"));
                } else {
                    l.c("OTAProvider", "no right to SET_OTA_INFO_FORM_TEST_TOOL");
                }
                break;
                break;
            case "getVisibilityAttr":
                boolean zC = b.c(getContext());
                Context context = t.a(getContext()).f9695b;
                if (context == null) {
                    z10 = true;
                } else {
                    UserManager userManager = (UserManager) context.getSystemService("user");
                    z10 = userManager != null && userManager.isSystemUser();
                }
                Bundle bundle4 = new Bundle();
                if (zC || !z10) {
                    bundle4.putInt("com.oplus.settings.item_visible", 1);
                } else {
                    bundle4.putInt("com.oplus.settings.item_visible", 0);
                }
                return bundle4;
            case "getOTAInfoFromAssistant":
                l.c("OTAProvider", "callOTAInfoFromAssistant");
                Bundle bundle5 = new Bundle();
                JSONObject jSONObject3 = new JSONObject();
                int iE4 = f.f9938f.e(-1, "update_state");
                try {
                    jSONObject3.put("have_update", 1 != iE4 && k.f11872h.contains(Integer.valueOf(iE4)));
                    break;
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
                l.c("OTAProvider", "query success :" + jSONObject3.toString());
                bundle5.putString(ClientDataEntity.COL_DATA, jSONObject3.toString());
                return bundle5;
            case "callSupportLocalUpdate":
                l.c("OTAProvider", "callSupportLocalUpdate");
                Bundle bundle6 = new Bundle();
                JSONObject jSONObject4 = new JSONObject();
                try {
                    jSONObject4.put("supportLocalUpdate", false);
                    break;
                } catch (Exception e13) {
                    e13.printStackTrace();
                }
                try {
                    jSONObject4.put("isABUpdateDevice", ec.g.m());
                    break;
                } catch (Exception e14) {
                    e14.printStackTrace();
                }
                l.c("OTAProvider", "call success : " + jSONObject4.toString());
                bundle6.putString(ClientDataEntity.COL_DATA, jSONObject4.toString());
                return bundle6;
        }
        return super.call(str, str2, bundle);
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        if (c.match(uri) != 1) {
            throw new IllegalArgumentException("Unknown URI " + uri);
        }
        SQLiteDatabase writableDatabase = this.f7942a.getWritableDatabase();
        if (writableDatabase == null) {
            return -1;
        }
        int iDelete = writableDatabase.delete("pkgList", str, strArr);
        getContext().getContentResolver().notifyChange(uri, null);
        return iDelete;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        SQLiteDatabase writableDatabase;
        if (c.match(uri) != 1) {
            throw new IllegalArgumentException("Unknown URI " + uri);
        }
        try {
            writableDatabase = this.f7942a.getWritableDatabase();
        } catch (SQLiteException e3) {
            e3.printStackTrace();
            l.c("OTAProvider", "SQLiteReadOnlyDatabaseException happened,");
            writableDatabase = null;
        }
        if (writableDatabase == null) {
            return null;
        }
        long jInsert = writableDatabase.insert("pkgList", null, contentValues);
        if (jInsert <= 0) {
            throw new SQLException("Failed to insert row into " + uri);
        }
        Uri uri2 = c.f9935a;
        Uri uriWithAppendedId = ContentUris.withAppendedId(uri2, jInsert);
        getContext().getContentResolver().notifyChange(uri2, null);
        return uriWithAppendedId;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        Context context = getContext();
        e eVar = new e(context, "ota.db", null, 7);
        eVar.f9937a = context;
        this.f7942a = eVar;
        f.w(getContext());
        return true;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        if (c.match(uri) != 1) {
            throw new IllegalArgumentException("Unknown URI " + uri);
        }
        sQLiteQueryBuilder.setTables("pkgList");
        sQLiteQueryBuilder.setProjectionMap(f7941b);
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        Cursor cursorQuery = sQLiteQueryBuilder.query(this.f7942a.getReadableDatabase(), strArr, str, strArr2, null, null, str2);
        if (cursorQuery != null) {
            try {
                if (!"1".equals(uri.getQueryParameter("no_notify"))) {
                    cursorQuery.setNotificationUri(getContext().getContentResolver(), uri.buildUpon().clearQuery().build());
                }
            } catch (Exception e3) {
                l.c("OTAProvider", "query uriParameter err" + e3);
            }
        }
        return cursorQuery;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        if (c.match(uri) != 1) {
            throw new IllegalArgumentException("Unknown URI " + uri);
        }
        SQLiteDatabase writableDatabase = this.f7942a.getWritableDatabase();
        if (writableDatabase == null) {
            return -1;
        }
        return writableDatabase.update("pkgList", contentValues, str, strArr);
    }
}

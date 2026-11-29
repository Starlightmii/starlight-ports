package com.oplus.ota.db;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import ec.f;
import ic.a;
import ic.h;
import ic.i;
import java.util.ArrayList;
import n8.g;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public class OTAExportUiProvider extends ContentProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Uri f7939a = Uri.parse("content://com.oplus.otaexport/");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ArrayList f7940b;

    static {
        ArrayList arrayList = new ArrayList();
        f7940b = arrayList;
        arrayList.add(1);
        arrayList.add(4);
        arrayList.add(5);
        arrayList.add(3);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.content.ContentProvider
    public final Bundle call(String str, String str2, Bundle bundle) {
        a hVar;
        String callingPackage = getCallingPackage();
        StringBuilder sbL = dc.a.l("method=", str, ", arg=", str2, " from ");
        sbL.append(callingPackage);
        l.a(2, "OTAExportUiProvider", sbL.toString());
        g.F(getContext(), callingPackage);
        Bundle bundle2 = null;
        if (!TextUtils.isEmpty(callingPackage) && !TextUtils.isEmpty(str)) {
            if (!"com.oplus.ota".equals(callingPackage)) {
                l.d("OTAExportUiProvider", "callingPackage is wrong!!");
                return null;
            }
            if (bundle == null) {
                l.d("OTAExportUiProvider", "extras is wrong!!");
                return null;
            }
            str.getClass();
            if (str.equals("STRATEGY_METHOD")) {
                str2.getClass();
                if (str2.equals("STRATEGY_METHOD_GET_UPDATE_ENGINE_STATE")) {
                    bundle2 = new Bundle();
                    bundle2.putInt("STRATEGY_RETURN", f.i().d);
                }
            } else if (str.equals("SP_METHOD")) {
                String string = bundle.getString("SP_TYPE", "");
                string.getClass();
                switch (string) {
                    case "SP_TYPE_PREF_MANAGER":
                        int i9 = bundle.getInt("SP_TYPE_PREF_MANAGER_OTHER_SP", -1);
                        if (h.f9940f.contains(Integer.valueOf(i9))) {
                            hVar = new h(getContext(), i9);
                            break;
                        } else {
                            l.d("OTAExportUiProvider", "spType is wrong!!");
                            hVar = null;
                            break;
                        }
                        break;
                    case "SP_TYPE_ENTERPRISE_PREF":
                        hVar = new ic.f(getContext());
                        break;
                    case "SP_TYPE_RECRUIT ":
                        hVar = ic.g.f9939f;
                        break;
                    case "SP_TYPE_PREF":
                        hVar = ic.f.f9938f;
                        break;
                    case "SP_TYPE_PREF_PERSISTENT":
                        hVar = i.f9941f;
                        break;
                    default:
                        hVar = null;
                        break;
                }
                if (hVar == null) {
                    l.d("OTAExportUiProvider", "unknown sp type , return null");
                    return null;
                }
                str2.getClass();
                switch (str2) {
                    case "SP_METHOD_REMOVE_ALL":
                        bundle2 = new Bundle();
                        bundle2.putBoolean("SP_RETURN", hVar.a());
                        break;
                    case "SP_METHOD_REMOVE_KEY":
                        String string2 = bundle.getString("SP_KEY_KEY_NAME", "");
                        if (TextUtils.isEmpty(string2)) {
                            l.d("OTAExportUiProvider", "unknown sp key , return null");
                            break;
                        } else {
                            bundle2 = new Bundle();
                            bundle2.putBoolean("SP_RETURN", hVar.m(string2));
                            break;
                        }
                        break;
                    case "SP_METHOD_READ":
                        String string3 = bundle.getString("SP_KEY_KEY_NAME", "");
                        if (TextUtils.isEmpty(string3)) {
                            l.d("OTAExportUiProvider", "unknown sp key , return null");
                            break;
                        } else {
                            Object obj = bundle.get("SP_DEFAULT_VALUE");
                            if (obj != null) {
                                bundle2 = new Bundle();
                                if (!bundle.getBoolean("SP_JUDGE_Set")) {
                                    bundle2.putObject(string3, hVar.l(obj, string3));
                                } else {
                                    bundle2.putObject(string3, hVar.h(obj, string3));
                                }
                            } else {
                                l.d("OTAExportUiProvider", "unknown def Value , return null");
                            }
                            break;
                        }
                        break;
                    case "SP_METHOD_WRITE":
                        String string4 = bundle.getString("SP_KEY_KEY_NAME", "");
                        if (TextUtils.isEmpty(string4)) {
                            l.d("OTAExportUiProvider", "unknown sp key , return null");
                            break;
                        } else {
                            Object obj2 = bundle.get("SP_DEFAULT_VALUE");
                            if (obj2 != null) {
                                bundle2 = new Bundle();
                                bundle2.putBoolean("SP_RETURN", bundle.getBoolean("SP_JUDGE_Set") ? hVar.t(obj2, string4) : hVar.u(obj2, string4));
                            } else {
                                l.c("OTAExportUiProvider", "unknown def Value , return null");
                            }
                            break;
                        }
                        break;
                    default:
                        l.d("OTAExportUiProvider", "unknown sp method:" + str2 + ", return null");
                        break;
                }
            }
            if (bundle2 != null) {
                l.a(2, "OTAExportUiProvider", "result: " + bundle2.toString());
            }
        }
        return bundle2;
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return false;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}

package f8;

import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.database.sqlite.SQLiteDatabase;
import com.oplus.cota.CotaApplication;
import com.oplus.cota.main.activity.GuideActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r8.g0;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f5749a;

    public e(JSONArray jSONArray, int i7) throws JSONException {
        ka.i.e(jSONArray, "moduleList");
        ArrayList arrayList = new ArrayList();
        this.f5749a = arrayList;
        arrayList.clear();
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i10);
            ka.i.d(jSONObject, "getJSONObject(...)");
            d dVar = new d();
            String strOptString = jSONObject.optString("id");
            ka.i.d(strOptString, "optString(...)");
            dVar.f5733b = strOptString;
            String strOptString2 = jSONObject.optString("moduleType");
            ka.i.d(strOptString2, "optString(...)");
            dVar.d = strOptString2;
            String strOptString3 = jSONObject.optString("moduleName");
            ka.i.d(strOptString3, "optString(...)");
            dVar.f5735e = strOptString3;
            String strOptString4 = jSONObject.optString("pkgName");
            ka.i.d(strOptString4, "optString(...)");
            dVar.f5736f = strOptString4;
            String strOptString5 = jSONObject.optString("moduleVersion");
            ka.i.d(strOptString5, "optString(...)");
            dVar.f5737g = strOptString5;
            if (strOptString5.length() > 0) {
                List listY = sa.e.Y(dVar.f5737g, new String[]{"."});
                dVar.f5737g = "";
                Iterator it = listY.iterator();
                while (it.hasNext()) {
                    String str = dVar.f5737g + ((String) it.next());
                    ka.i.e(str, "<set-?>");
                    dVar.f5737g = str;
                }
            }
            String strOptString6 = jSONObject.optString("moduleVersionName");
            ka.i.d(strOptString6, "optString(...)");
            dVar.f5738h = strOptString6;
            if (strOptString6.length() == 0) {
                String str2 = dVar.f5737g;
                ka.i.e(str2, "<set-?>");
                dVar.f5738h = str2;
            }
            ka.i.d(jSONObject.optString("respCotaType"), "optString(...)");
            ka.i.d(jSONObject.optString("diffBaseVersion"), "optString(...)");
            String strOptString7 = jSONObject.optString("zipDownloadUrl");
            ka.i.d(strOptString7, "optString(...)");
            dVar.f5739i = strOptString7;
            String strOptString8 = jSONObject.optString("freeDownLoadUrl");
            ka.i.d(strOptString8, "optString(...)");
            dVar.j = strOptString8;
            dVar.f5741l = jSONObject.optLong("zipSize", 0L);
            String strOptString9 = jSONObject.optString("imgMd5");
            ka.i.d(strOptString9, "optString(...)");
            dVar.f5744o = strOptString9;
            String strOptString10 = jSONObject.optString("zipMd5");
            ka.i.d(strOptString10, "optString(...)");
            dVar.f5743n = strOptString10;
            String strOptString11 = jSONObject.optString("iconDownloadUrl");
            ka.i.d(strOptString11, "optString(...)");
            dVar.f5740k = strOptString11;
            dVar.f5742m = jSONObject.optLong("iconSize", 0L);
            String strOptString12 = jSONObject.optString("iconMd5");
            ka.i.d(strOptString12, "optString(...)");
            dVar.f5745p = strOptString12;
            if (jSONObject.has("multiLangAppNames")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("multiLangAppNames");
                String string = jSONObject2.toString();
                ka.i.d(string, "toString(...)");
                dVar.f5747r = string;
                HashMap map = new HashMap();
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject2.optString(next));
                }
                dVar.f5746q = map;
            }
            dVar.f5748s = jSONObject.optBoolean("choose", true);
            g0.a("ModuleParser", "moduleInfo=" + dVar);
            this.f5749a.add(dVar);
            if (i7 == 2) {
                Context context = CotaApplication.f5245c;
                if (!r8.a.i0()) {
                    q8.b bVarH = q8.b.h(CotaApplication.f5245c);
                    synchronized (bVarH) {
                        try {
                            try {
                                bVarH.f8474c = ((q8.a) bVarH.f8473b).getWritableDatabase();
                                ContentValues contentValues = new ContentValues();
                                contentValues.put("id", dVar.f5733b);
                                contentValues.put("moduleType", dVar.d);
                                contentValues.put("pkgName", dVar.f5736f);
                                contentValues.put("zipDownloadUrl", dVar.f5739i);
                                contentValues.put("zipSize", Long.valueOf(dVar.f5741l));
                                contentValues.put("imgMd5", dVar.f5744o);
                                contentValues.put("zipMd5", dVar.f5743n);
                                contentValues.put("iconDownloadUrl", dVar.f5740k);
                                contentValues.put("iconSize", Long.valueOf(dVar.f5742m));
                                contentValues.put("iconMd5", dVar.f5745p);
                                contentValues.put("multiLangAppNames", dVar.f5747r);
                                contentValues.put("choose", Boolean.toString(dVar.f5748s));
                                ((SQLiteDatabase) bVarH.f8474c).insert("module_infos", null, contentValues);
                                g0.a("DBUtil", "insert moduleInfo success.");
                                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) bVarH.f8474c;
                                if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                                    ((SQLiteDatabase) bVarH.f8474c).close();
                                    bVarH.f8474c = null;
                                }
                            } catch (Exception e10) {
                                g0.d("DBUtil", e10.getMessage());
                                SQLiteDatabase sQLiteDatabase2 = (SQLiteDatabase) bVarH.f8474c;
                                if (sQLiteDatabase2 != null && sQLiteDatabase2.isOpen()) {
                                    ((SQLiteDatabase) bVarH.f8474c).close();
                                    bVarH.f8474c = null;
                                }
                            }
                        } catch (Throwable th) {
                            SQLiteDatabase sQLiteDatabase3 = (SQLiteDatabase) bVarH.f8474c;
                            if (sQLiteDatabase3 != null && sQLiteDatabase3.isOpen()) {
                                ((SQLiteDatabase) bVarH.f8474c).close();
                                bVarH.f8474c = null;
                            }
                            throw th;
                        }
                    }
                }
            }
        }
    }

    public static ArrayList d(Context context) {
        ArrayList arrayList = new ArrayList();
        List<ApplicationInfo> installedApplications = context.getPackageManager().getInstalledApplications(8192);
        ka.i.d(installedApplications, "getInstalledApplications(...)");
        for (ApplicationInfo applicationInfo : installedApplications) {
            int i7 = applicationInfo.flags;
            if ((i7 & 1) == 0 && (i7 & 128) == 0) {
                g0.a("ModuleParser", "installed uninstallable package = " + applicationInfo.packageName);
                arrayList.add(applicationInfo.packageName);
            }
        }
        return arrayList;
    }

    public final ArrayList a(Context context) {
        ka.i.e(context, "context");
        ArrayList arrayListD = d(context);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f5749a;
        int size = arrayList2.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList2.get(i7);
            i7++;
            d dVar = (d) obj;
            if ("del-app".equals(dVar.d) && !arrayListD.contains(dVar.f5736f) && dVar.f5748s) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final long b(GuideActivity guideActivity) {
        ka.i.e(guideActivity, "context");
        ArrayList arrayListA = a(guideActivity);
        int size = arrayListA.size();
        long j = 0;
        for (int i7 = 0; i7 < size; i7++) {
            j += ((d) arrayListA.get(i7)).f5741l;
        }
        return j;
    }

    public final ArrayList c(Context context) {
        ka.i.e(context, "context");
        ArrayList arrayListD = d(context);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f5749a;
        int size = arrayList2.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList2.get(i7);
            i7++;
            d dVar = (d) obj;
            if ("del-app".equals(dVar.d) && !arrayListD.contains(dVar.f5736f) && !dVar.f5748s) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final d e(String str) {
        ka.i.e(str, "name");
        ArrayList arrayList = this.f5749a;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            if (str.equals(((d) arrayList.get(i7)).f5736f)) {
                return (d) arrayList.get(i7);
            }
        }
        return null;
    }

    public e() {
        this.f5749a = new ArrayList();
    }
}

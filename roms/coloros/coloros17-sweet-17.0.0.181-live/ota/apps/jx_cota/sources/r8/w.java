package r8;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f8658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f8659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8660c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f8661e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8662f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f8663g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f8664h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public SharedPreferences f8665i;

    public final Object a(Object obj, String str) {
        if (!this.f8665i.contains(str)) {
            return obj;
        }
        switch (str.hashCode()) {
            case -752945378:
                return !str.equals("pref.last_mount_type") ? "" : Integer.valueOf(this.f8662f);
            case -213283150:
                return !str.equals("pref.sim_already_report_false") ? "" : Boolean.valueOf(this.f8659b);
            case -17123258:
                return !str.equals("pref.sim_plugin") ? "" : Boolean.valueOf(this.f8661e);
            case 547144726:
                return !str.equals("pref.query_refuse_time") ? "" : Long.valueOf(this.f8663g);
            case 755791165:
                return !str.equals("pref.report_network_status_once") ? "" : Boolean.valueOf(this.f8660c);
            case 1776149734:
                return !str.equals("pref.query_sucess") ? "" : Boolean.valueOf(this.d);
            case 1983278416:
                return !str.equals("wrapped_dek") ? "" : this.f8664h;
            default:
                return "";
        }
    }

    public final void b(Context context, String str) {
        ka.i.e(context, "mContext");
        ka.i.e(str, "mSlot");
        SharedPreferences.Editor editorEdit = this.f8665i.edit();
        boolean zEquals = "0".equals(str);
        HashMap map = this.f8658a;
        if (zEquals) {
            editorEdit.remove("pref.sim1_mcc");
            editorEdit.remove("pref.sim1_mnc");
            editorEdit.remove("pref.sim1_spn");
            editorEdit.remove("pref.sim1_gid1");
            editorEdit.remove("pref.sim1_gid2");
            editorEdit.remove("pref.sim1_cdmaimsi");
            editorEdit.remove("pref.sim1_lteimsi");
            editorEdit.remove("pref.sim1_iccId");
            map.put("0", new f8.h());
        } else if ("1".equals(str)) {
            editorEdit.remove("pref.sim2_mcc");
            editorEdit.remove("pref.sim2_mnc");
            editorEdit.remove("pref.sim2_spn");
            editorEdit.remove("pref.sim2_gid1");
            editorEdit.remove("pref.sim2_gid2");
            editorEdit.remove("pref.sim2_cdmaimsi");
            editorEdit.remove("pref.sim2_lteimsi");
            editorEdit.remove("pref.sim2_iccId");
            map.put("1", new f8.h());
        }
        editorEdit.apply();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void c(Object obj, String str) {
        f8.h hVar;
        f8.h hVar2;
        f8.h hVar3;
        f8.h hVar4;
        f8.h hVar5;
        f8.h hVar6;
        f8.h hVar7;
        f8.h hVar8;
        f8.h hVar9;
        f8.h hVar10;
        f8.h hVar11;
        f8.h hVar12;
        f8.h hVar13;
        f8.h hVar14;
        f8.h hVar15;
        f8.h hVar16;
        int iHashCode = str.hashCode();
        HashMap map = this.f8658a;
        switch (iHashCode) {
            case -1790090453:
                if (str.equals("pref.sim2_iccId") && (hVar = (f8.h) map.get("1")) != null) {
                    hVar.f5762i = String.valueOf(obj);
                }
                break;
            case -1750266509:
                if (str.equals("pref.sim1_mcc") && (hVar2 = (f8.h) map.get("0")) != null) {
                    hVar2.f5755a = String.valueOf(obj);
                }
                break;
            case -1750266168:
                if (str.equals("pref.sim1_mnc") && (hVar3 = (f8.h) map.get("0")) != null) {
                    hVar3.f5756b = String.valueOf(obj);
                }
                break;
            case -1750260329:
                if (str.equals("pref.sim1_spn") && (hVar4 = (f8.h) map.get("0")) != null) {
                    hVar4.f5757c = String.valueOf(obj);
                }
                break;
            case -1749342988:
                if (str.equals("pref.sim2_mcc") && (hVar5 = (f8.h) map.get("1")) != null) {
                    hVar5.f5755a = String.valueOf(obj);
                }
                break;
            case -1749342647:
                if (str.equals("pref.sim2_mnc") && (hVar6 = (f8.h) map.get("1")) != null) {
                    hVar6.f5756b = String.valueOf(obj);
                }
                break;
            case -1749336808:
                if (str.equals("pref.sim2_spn") && (hVar7 = (f8.h) map.get("1")) != null) {
                    hVar7.f5757c = String.valueOf(obj);
                }
                break;
            case -1625500483:
                if (str.equals("pref.sim1_lteimsi") && (hVar8 = (f8.h) map.get("0")) != null) {
                    hVar8.f5759f = String.valueOf(obj);
                }
                break;
            case -752945378:
                if (str.equals("pref.last_mount_type")) {
                    ka.i.c(obj, "null cannot be cast to non-null type kotlin.Int");
                    this.f8662f = ((Integer) obj).intValue();
                    break;
                }
                break;
            case -213283150:
                if (str.equals("pref.sim_already_report_false")) {
                    ka.i.c(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    this.f8659b = ((Boolean) obj).booleanValue();
                    break;
                }
                break;
            case -17123258:
                if (str.equals("pref.sim_plugin")) {
                    ka.i.c(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    this.f8661e = ((Boolean) obj).booleanValue();
                    break;
                }
                break;
            case 547144726:
                if (str.equals("pref.query_refuse_time")) {
                    ka.i.c(obj, "null cannot be cast to non-null type kotlin.Long");
                    this.f8663g = ((Long) obj).longValue();
                    break;
                }
                break;
            case 755791165:
                if (str.equals("pref.report_network_status_once")) {
                    ka.i.c(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    this.f8660c = ((Boolean) obj).booleanValue();
                    break;
                }
                break;
            case 862012350:
                if (str.equals("pref.sim2_lteimsi") && (hVar9 = (f8.h) map.get("1")) != null) {
                    hVar9.f5759f = String.valueOf(obj);
                }
                break;
            case 1353518760:
                if (str.equals("pref.sim2_cdmaimsi") && (hVar10 = (f8.h) map.get("1")) != null) {
                    hVar10.f5760g = String.valueOf(obj);
                }
                break;
            case 1550032265:
                if (str.equals("pref.sim1_cdmaimsi") && (hVar11 = (f8.h) map.get("0")) != null) {
                    hVar11.f5760g = String.valueOf(obj);
                }
                break;
            case 1576140169:
                if (str.equals("pref.sim1_gid1") && (hVar12 = (f8.h) map.get("0")) != null) {
                    hVar12.d = String.valueOf(obj);
                }
                break;
            case 1576140170:
                if (str.equals("pref.sim1_gid2") && (hVar13 = (f8.h) map.get("0")) != null) {
                    hVar13.f5758e = String.valueOf(obj);
                }
                break;
            case 1604769320:
                if (str.equals("pref.sim2_gid1") && (hVar14 = (f8.h) map.get("1")) != null) {
                    hVar14.d = String.valueOf(obj);
                }
                break;
            case 1604769321:
                if (str.equals("pref.sim2_gid2") && (hVar15 = (f8.h) map.get("1")) != null) {
                    hVar15.f5758e = String.valueOf(obj);
                }
                break;
            case 1617373162:
                if (str.equals("pref.sim1_iccId") && (hVar16 = (f8.h) map.get("0")) != null) {
                    hVar16.f5762i = String.valueOf(obj);
                }
                break;
            case 1776149734:
                if (str.equals("pref.query_sucess")) {
                    ka.i.c(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    this.d = ((Boolean) obj).booleanValue();
                    break;
                }
                break;
            case 1983278416:
                if (str.equals("wrapped_dek")) {
                    this.f8664h = String.valueOf(obj);
                    break;
                }
                break;
        }
    }

    public final void d(Object obj, String str) {
        ka.i.e(obj, "value");
        SharedPreferences.Editor editorEdit = this.f8665i.edit();
        if (obj instanceof Integer) {
            editorEdit.putInt(str, ((Number) obj).intValue());
        } else if (obj instanceof Long) {
            editorEdit.putLong(str, ((Number) obj).longValue());
        } else if (obj instanceof String) {
            editorEdit.putString(str, (String) obj);
        } else if (obj instanceof Boolean) {
            editorEdit.putBoolean(str, ((Boolean) obj).booleanValue());
        }
        editorEdit.apply();
        c(obj, str);
    }
}

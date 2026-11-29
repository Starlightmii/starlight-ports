package com.heytap.log;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.heytap.log.core.bean.c;
import com.heytap.log.util.f;
import com.oplus.systemui.plugins.r8.T3;
import com.oplus.utrace.hlog.HLogUtils$buildLogger$idProvider$1;
import com.oplus.utrace.lib.HLogConst;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class Settings {
    public Context a;
    public HLogUtils$buildLogger$idProvider$1 f;
    public T3 g;
    public c m;
    public c n;
    public INetAvailable o;
    public boolean p;
    public String b = "";
    public String c = "";
    public String d = "";
    public String e = "HLog_File_";
    public String h = "";
    public int i = 3;
    public int j = 7;
    public String k = "";
    public String l = "";

    public static class Builder {
        public Settings a = new Settings();

        public Builder(Context context, T3 t3, HLogUtils$buildLogger$idProvider$1 hLogUtils$buildLogger$idProvider$1) {
            com.heytap.log.util.a.l(context);
            com.heytap.log.util.a.f = context;
            this.a.a = context;
            if (context != null) {
                com.heytap.log.util.a.l(context);
            }
            Settings settings = this.a;
            settings.k = HLogConst.HLOG_BUSINESS_NAME;
            settings.l = "2013";
            settings.g = t3;
            settings.f = hLogUtils$buildLogger$idProvider$1;
        }

        public final Settings a() {
            Settings settings = this.a;
            Context context = settings.a;
            if (TextUtils.isEmpty(settings.h)) {
                settings.h = context.getPackageName();
            }
            if (TextUtils.isEmpty(settings.c)) {
                StringBuilder sbM = a.m(Settings.a(context));
                String str = File.separator;
                sbM.append(str);
                sbM.append("HeyTap");
                sbM.append(str);
                sbM.append("HLog_cache");
                String string = sbM.toString();
                settings.c = string;
                f.a().f("cache-nx-dir", string);
            }
            String str2 = settings.k;
            String str3 = settings.l;
            String strF = com.heytap.log.util.a.f(settings.a);
            StringBuilder sb = new StringBuilder();
            String str4 = settings.c;
            sb.append(str4);
            String str5 = File.separator;
            if (!str4.endsWith(str5)) {
                sb.append(str5);
            }
            settings.b.endsWith(str5);
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                sb.append(str2 + "_" + str3);
                sb.append(str5);
            } else if (!TextUtils.isEmpty(str2)) {
                sb.append(str2);
                sb.append(str5);
            } else if (!TextUtils.isEmpty(str3)) {
                sb.append(str3);
                sb.append(str5);
            }
            if (!TextUtils.isEmpty(strF)) {
                sb.append(strF);
                sb.append(str5);
            }
            Log.d("HLog_Settings", "Isolated Cache paths generated: " + ((Object) sb));
            String string2 = sb.toString();
            settings.c = string2;
            f.a().f("cache-nx-dir", string2);
            File file = new File(settings.c);
            if (!file.exists()) {
                file.mkdirs();
            }
            if (settings.m == null) {
                settings.m = new c(1);
            }
            if (TextUtils.isEmpty(settings.b)) {
                String str6 = Settings.a(context) + str5 + "HeyTap" + str5 + "HLog_file";
                settings.b = str6;
                f.a().f("log-nx-dir", str6);
                settings.d = str6;
                TextUtils.isEmpty(str6);
                f.a().f("opush-nx-dir", str6);
            }
            File file2 = new File(settings.b);
            if (!file2.exists()) {
                file2.mkdirs();
            }
            File file3 = new File(settings.d);
            if (!file3.exists()) {
                file3.mkdirs();
            }
            if (settings.n == null) {
                settings.n = new c(0);
            }
            this.a = settings;
            return settings;
        }

        public final void b(String str) {
            Settings settings = this.a;
            settings.getClass();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (!str.matches("[a-zA-Z0-9_]+")) {
                Log.e("HLog_Settings", "日志文件前缀设置不合法,设置无效");
                return;
            }
            try {
                if (str.charAt(str.length() - 1) != '_') {
                    str = str.concat("_");
                    Log.d("HLog_Settings", "业务" + settings.k + " 日志前缀设置生效 : " + str);
                }
            } catch (Throwable unused) {
            }
            settings.e = str;
        }
    }

    public interface IOpenIdProvider {
        String getDuid();

        String getGuid();

        String getOuid();
    }

    public static String a(Context context) {
        if (context == null) {
            Log.e("Error", "context is null, hlog init failure ...");
            return "";
        }
        context.getCacheDir().getAbsolutePath();
        try {
            String absolutePath = context.getExternalCacheDir().getAbsolutePath();
            return TextUtils.isEmpty(absolutePath) ? context.getCacheDir().getAbsolutePath() : absolutePath;
        } catch (Exception e) {
            Log.e("HLog", "hlog direction error : " + e.toString());
            return (context.getApplicationContext() == null || context.getApplicationContext().getExternalFilesDir(null) == null) ? context.getCacheDir().getAbsolutePath() : context.getApplicationContext().getExternalFilesDir(null).getAbsolutePath();
        }
    }

    public final INetAvailable b() {
        if (this.o == null) {
            this.o = new c(2);
        }
        return this.o;
    }
}

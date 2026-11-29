package com.oplus.systemui.plugins.r8;

import android.app.ActivityManager;
import android.content.Context;
import androidx.room.RoomDatabase$JournalMode;
import com.oplus.pantanal.plugin.Constants;
import com.pantanal.server.content.upkmanage.database.SeedlingDatabase;
import com.pantanal.server.content.upkmanage.entity.UpkConfig;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.Pair;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class Yk {
    public static final Pair a(Yk yk, String str) {
        yk.getClass();
        if (str == null) {
            Ze.g("SeedlingDatabase", "path is null");
        }
        String strJ = AbstractC0423o8.J(new File(str, "assets/card-config.json"));
        if (strJ == null || strJ.length() == 0) {
            Ze.g("SeedlingDatabase", "jsonString is null or empty");
        } else {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(strJ).optJSONObject("host");
                String strOptString = jSONObjectOptJSONObject == null ? null : jSONObjectOptJSONObject.optString("packageName");
                String strOptString2 = jSONObjectOptJSONObject == null ? null : jSONObjectOptJSONObject.optString("componentName");
                Ze.e("SeedlingDatabase", "end parseCardConfig");
                return new Pair(strOptString, strOptString2);
            } catch (Throwable th) {
                Throwable thA = Result.a(kotlin.b.a(th));
                if (thA != null) {
                    Ze.d("SeedlingDatabase", "parseCardConfig error", thA);
                }
            }
        }
        Ze.g("SeedlingDatabase", "error, parseCardConfig return null");
        return null;
    }

    public static final int b(Yk yk, String str) {
        yk.getClass();
        Ze.e("SeedlingDatabase", "start parseCardConfig");
        if (str == null) {
            Ze.g("SeedlingDatabase", "path is null");
        }
        UpkConfig upkConfig = (UpkConfig) com.pantanal.server.content.utils.a.b(AbstractC0423o8.J(new File(str, Constants.PluginFilePath.FILE_CONFIG)), UpkConfig.class);
        UpkConfig.Companion.getClass();
        return C0189fp.a(upkConfig);
    }

    public static SeedlingDatabase c(Context context) {
        Wg wg = new Wg(13);
        wg.c = new HashMap();
        Eg[] egArr = {SeedlingDatabase.MIGRATION_1_to_2, SeedlingDatabase.MIGRATION_2_to_3, SeedlingDatabase.MIGRATION_3_to_4};
        HashSet hashSet = new HashSet();
        for (int i = 0; i < 3; i++) {
            Eg eg = egArr[i];
            hashSet.add(Integer.valueOf(eg.a));
            hashSet.add(Integer.valueOf(eg.b));
        }
        wg.h(egArr);
        C0730z8 c0730z8 = new C0730z8(8);
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        C0395n8 c0395n8 = new C0395n8(context, c0730z8, wg, (activityManager == null || activityManager.isLowRamDevice()) ? RoomDatabase$JournalMode.b : RoomDatabase$JournalMode.c);
        String name = SeedlingDatabase.class.getPackage().getName();
        String canonicalName = SeedlingDatabase.class.getCanonicalName();
        if (!name.isEmpty()) {
            canonicalName = canonicalName.substring(name.length() + 1);
        }
        String str = canonicalName.replace('.', '_') + "_Impl";
        try {
            Vj vj = (Vj) Class.forName(name.isEmpty() ? str : name + "." + str, true, SeedlingDatabase.class.getClassLoader()).newInstance();
            vj.init(c0395n8);
            Intrinsics.checkNotNullExpressionValue(vj, "databaseBuilder(\n       …uctiveMigration().build()");
            return (SeedlingDatabase) vj;
        } catch (ClassNotFoundException unused) {
            throw new RuntimeException("cannot find implementation for " + SeedlingDatabase.class.getCanonicalName() + ". " + str + " does not exist");
        } catch (IllegalAccessException unused2) {
            throw new RuntimeException("Cannot access the constructor" + SeedlingDatabase.class.getCanonicalName());
        } catch (InstantiationException unused3) {
            throw new RuntimeException("Failed to create an instance of " + SeedlingDatabase.class.getCanonicalName());
        }
    }

    public final SeedlingDatabase d(Context context) {
        SeedlingDatabase seedlingDatabaseC;
        Intrinsics.checkNotNullParameter(context, "context");
        SeedlingDatabase seedlingDatabase = SeedlingDatabase.instance;
        if (seedlingDatabase != null) {
            return seedlingDatabase;
        }
        synchronized (this) {
            seedlingDatabaseC = SeedlingDatabase.instance;
            if (seedlingDatabaseC == null) {
                SeedlingDatabase.Companion.getClass();
                seedlingDatabaseC = c(context);
                SeedlingDatabase.instance = seedlingDatabaseC;
            }
        }
        return seedlingDatabaseC;
    }
}

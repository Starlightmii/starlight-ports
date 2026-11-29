package com.heytap.log.nx.obus;

import android.app.Application;
import android.content.Context;
import android.util.ArrayMap;
import android.util.Log;
import com.heytap.log.Logger;
import com.heytap.log.core.bean.c;
import com.oplus.nearx.track.TrackApi;
import com.oplus.nearx.track.TrackApiHelper;
import com.oplus.systemui.plugins.r8.C0077bo;
import com.oplus.systemui.plugins.r8.fr;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final int[] e = {35, 32, 34, 35};
    public static final int[] f = {73, 90, 84, 39, 67, 68, 39, 91, 89, 103, 99, 89, 68, 80, 123, 73, 88, 41, 87, 93, 32, 87, 101, 102, 39, 93, 34, 123, 38, 93, 117, 35};
    public a a;
    public Logger b;
    public boolean c;
    public boolean d;

    public static ArrayMap a(TaskStatisicsBean taskStatisicsBean) {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("track_id", taskStatisicsBean.track_id);
        arrayMap.put("h_business", taskStatisicsBean.h_business);
        arrayMap.put("taskType", Integer.valueOf(taskStatisicsBean.taskType));
        arrayMap.put("task_channel", Integer.valueOf(taskStatisicsBean.task_channel));
        arrayMap.put("track_pkg", taskStatisicsBean.track_pkg);
        arrayMap.put("track_pkg_ver", Integer.valueOf(taskStatisicsBean.track_pkg_ver));
        arrayMap.put("kit_ver", Integer.valueOf(taskStatisicsBean.kit_ver));
        arrayMap.put("msp_ver", Integer.valueOf(taskStatisicsBean.msp_ver));
        arrayMap.put("hlog_sdk_ver", Long.valueOf(taskStatisicsBean.hlog_sdk_ver));
        arrayMap.put("h_file_size", Long.valueOf(taskStatisicsBean.h_file_size));
        arrayMap.put("free_space", Long.valueOf(taskStatisicsBean.free_space));
        arrayMap.put("h_status", Integer.valueOf(taskStatisicsBean.h_status));
        arrayMap.put("h_error_code", Integer.valueOf(taskStatisicsBean.h_error_code));
        arrayMap.put("h_error_msg", taskStatisicsBean.h_error_msg);
        return arrayMap;
    }

    public final void b(a aVar) {
        this.a = aVar;
        aVar.b.getPackageName();
        this.d = true;
        try {
            Class.forName("com.oplus.nearx.track.TrackApiHelper");
            try {
                TrackApi.staticInitIfUninitialized((Application) aVar.b, new TrackApi.StaticConfig.Builder(TrackApiHelper.INSTANCE.getRegion()).enableLog(this.b.l()).defaultToDeviceProtectedStorage(true).build());
                TrackApi.getInstance(126900L).init(new TrackApi.Config.Builder(com.heytap.log.core.bean.b.R(e), com.heytap.log.core.bean.b.R(f)).build());
                Context context = aVar.b;
                C0077bo c0077bo = new C0077bo();
                if (fr.u == null) {
                    fr.u = context;
                }
                c0077bo.a = 126900L;
                c0077bo.a(new c(3));
                this.c = true;
            } catch (NoClassDefFoundError unused) {
                this.c = false;
            } catch (Throwable th) {
                Log.w("StatisticsManager", "[nearx:track]数据初始化失败", th);
            } finally {
                Log.e("StatisticsManager", "a.尝试使用统计上报库v3[com.oplus.nearx:track]失败:数据未成功上报，库未接入");
            }
        } catch (ClassNotFoundException unused2) {
            Log.e("StatisticsManager", "当前业务没有集成埋点SDK,请集成com.oplus.nearx:track:3.4.29.1或更新版本!");
        }
    }

    public final void c(Context context, String str, TaskStatisicsBean taskStatisicsBean) {
        if (!this.d) {
            b(this.a);
        }
        if (this.c) {
            try {
                TaskStatisicsBean.fillExtraData(context, taskStatisicsBean);
                TrackApi.getInstance(126900L).track("event_log", str, a(taskStatisicsBean));
                Log.d("StatisticsManager", "reportStatistic, " + taskStatisicsBean);
            } catch (NoClassDefFoundError e2) {
                Log.e("StatisticsManager", e2.toString());
            } catch (Throwable th) {
                Log.e("StatisticsManager", th.toString());
            }
        }
    }
}

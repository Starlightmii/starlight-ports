package com.oplus.drs.statistics.agent;

import android.content.Context;
import android.text.TextUtils;
import com.oplus.drs.statistics.data.PageVisitBean;
import com.oplus.drs.statistics.record.SimplerRouter;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.AbstractC0656wi;
import com.oplus.systemui.plugins.r8.C0248i0;
import com.oplus.systemui.plugins.r8.ar;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public class PageVisitAgent {

    /* JADX INFO: loaded from: classes2.dex */
    public static final class HandlePageVisitRunnable implements Runnable {
        public final Context b;
        public final String c;
        public final String d;
        public final long e;
        public final int f;

        public HandlePageVisitRunnable(Context context, String str, String str2, long j, int i) {
            this.b = context;
            this.c = str;
            this.d = str2;
            this.e = j;
            this.f = i;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            JSONArray jSONArray;
            long j = this.e;
            String str = this.d;
            String str2 = this.c;
            Context context = this.b;
            int i = this.f;
            if (i == 0) {
                C0248i0 c0248i0 = AbstractC0656wi.a;
                long jF = c0248i0.f("activity.end.time", -1L);
                long jF2 = c0248i0.f("activity.start.time", -1L);
                long jC = ((long) c0248i0.c("session.timeout", 30)) * 1000;
                if (j - jF2 >= jC && (-1 == jF || jF >= j || j - jF >= jC)) {
                    AppStartAgent.recordAppStart(context, str2);
                    PageVisitAgent.a(context, str2);
                }
                ((HashMap) c0248i0.c).put("activity.start.time", String.valueOf(j));
                c0248i0.i("current.activity", str);
                return;
            }
            if (i != 1) {
                return;
            }
            C0248i0 c0248i1 = AbstractC0656wi.a;
            long jF3 = c0248i1.f("activity.start.time", -1L);
            int i2 = (int) ((j - jF3) / 1000);
            if (str.equals(c0248i1.g("current.activity", "")) && i2 >= 0 && -1 != jF3) {
                try {
                    String strG = c0248i1.g("pagevisit.routes", "");
                    int iC = c0248i1.c("pagevisit.duration", 0);
                    if (TextUtils.isEmpty(strG)) {
                        jSONArray = new JSONArray();
                    } else {
                        jSONArray = new JSONArray(strG);
                        if (jSONArray.length() >= 10) {
                            PageVisitAgent.a(context, str2);
                            jSONArray = new JSONArray();
                        }
                    }
                    JSONArray jSONArray2 = new JSONArray();
                    jSONArray2.put(str);
                    jSONArray2.put(i2);
                    jSONArray.put(jSONArray2);
                    ((HashMap) c0248i1.c).put("pagevisit.duration", String.valueOf(iC + i2));
                    c0248i1.i("pagevisit.routes", jSONArray.toString());
                } catch (JSONException e) {
                    AbstractC0594uc.h("PageVisitAgent", e.toString());
                } catch (Exception e2) {
                    AbstractC0594uc.h("PageVisitAgent", e2.toString());
                    C0248i0 c0248i2 = AbstractC0656wi.a;
                    c0248i2.i("pagevisit.routes", "");
                    ((HashMap) c0248i2.c).put("pagevisit.duration", String.valueOf(0));
                }
            }
            ((HashMap) AbstractC0656wi.a.c).put("activity.end.time", String.valueOf(j));
        }
    }

    public static void a(Context context, String str) throws Throwable {
        C0248i0 c0248i0 = AbstractC0656wi.a;
        String strG = c0248i0.g("pagevisit.routes", "");
        int iC = c0248i0.c("pagevisit.duration", 0);
        if (!TextUtils.isEmpty(strG)) {
            PageVisitBean pageVisitBean = new PageVisitBean(context);
            pageVisitBean.setActivities(strG);
            pageVisitBean.setDuration(iC);
            pageVisitBean.setTime(AbstractC0594uc.j());
            SimplerRouter.getInstance().addTrackEvent(context, str, pageVisitBean);
        }
        ((HashMap) c0248i0.c).put("pagevisit.duration", String.valueOf(0));
        c0248i0.i("pagevisit.routes", "");
    }

    public void onPause(Context context, String str) {
        if (context == null) {
            AbstractC0594uc.h("PageVisitAgent", "onPause() called without context.");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String simpleName = context.getClass().getSimpleName();
        AbstractC0594uc.m("PageVisitAgent", "onPause: " + simpleName + " appCode:" + str);
        ar.a(new HandlePageVisitRunnable(context, str, simpleName, jCurrentTimeMillis, 1));
    }

    public void onResume(Context context, String str) {
        if (context == null) {
            AbstractC0594uc.h("PageVisitAgent", "onPause() called without context.");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String simpleName = context.getClass().getSimpleName();
        AbstractC0594uc.m("PageVisitAgent", "onResume: " + simpleName + " appCode:" + str);
        ar.a(new HandlePageVisitRunnable(context, str, simpleName, jCurrentTimeMillis, 0));
    }
}

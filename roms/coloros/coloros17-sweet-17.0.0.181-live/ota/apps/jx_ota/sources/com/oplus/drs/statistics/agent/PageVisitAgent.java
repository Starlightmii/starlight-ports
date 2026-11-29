package com.oplus.drs.statistics.agent;

import a8.e;
import android.content.Context;
import android.text.TextUtils;
import com.oplus.drs.statistics.data.PageVisitBean;
import com.oplus.drs.statistics.record.SimplerRouter;
import hb.a;
import ib.f;
import j8.c;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public class PageVisitAgent {

    public static final class HandlePageVisitRunnable implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f7761a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f7762b;
        public final String c;
        public final long d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f7763e;

        public HandlePageVisitRunnable(Context context, String str, String str2, long j2, int i9) {
            this.f7761a = context;
            this.f7762b = str;
            this.c = str2;
            this.d = j2;
            this.f7763e = i9;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONArray jSONArray;
            long j2 = this.d;
            String str = this.c;
            String str2 = this.f7762b;
            Context context = this.f7761a;
            int i9 = this.f7763e;
            if (i9 == 0) {
                c cVar = a.f9617a;
                long j3 = cVar.j("activity.end.time", -1L);
                long j4 = cVar.j("activity.start.time", -1L);
                long jI = ((long) cVar.i("session.timeout", 30)) * 1000;
                if (j2 - j4 >= jI && (-1 == j3 || j3 >= j2 || j2 - j3 >= jI)) {
                    AppStartAgent.recordAppStart(context, str2);
                    PageVisitAgent.a(context, str2);
                }
                ((HashMap) cVar.f10402a).put("activity.start.time", String.valueOf(j2));
                cVar.p("current.activity", str);
                return;
            }
            if (i9 != 1) {
                return;
            }
            c cVar2 = a.f9617a;
            long j10 = cVar2.j("activity.start.time", -1L);
            int i10 = (int) ((j2 - j10) / 1000);
            if (str.equals(cVar2.k("current.activity", "")) && i10 >= 0 && -1 != j10) {
                try {
                    String strK = cVar2.k("pagevisit.routes", "");
                    int i11 = cVar2.i("pagevisit.duration", 0);
                    if (TextUtils.isEmpty(strK)) {
                        jSONArray = new JSONArray();
                    } else {
                        jSONArray = new JSONArray(strK);
                        if (jSONArray.length() >= 10) {
                            PageVisitAgent.a(context, str2);
                            jSONArray = new JSONArray();
                        }
                    }
                    JSONArray jSONArray2 = new JSONArray();
                    jSONArray2.put(str);
                    jSONArray2.put(i10);
                    jSONArray.put(jSONArray2);
                    ((HashMap) cVar2.f10402a).put("pagevisit.duration", String.valueOf(i11 + i10));
                    cVar2.p("pagevisit.routes", jSONArray.toString());
                } catch (JSONException e3) {
                    a.a.r("PageVisitAgent", e3.toString());
                } catch (Exception e10) {
                    a.a.r("PageVisitAgent", e10.toString());
                    c cVar3 = a.f9617a;
                    cVar3.p("pagevisit.routes", "");
                    ((HashMap) cVar3.f10402a).put("pagevisit.duration", String.valueOf(0));
                }
            }
            ((HashMap) a.f9617a.f10402a).put("activity.end.time", String.valueOf(j2));
        }
    }

    public static void a(Context context, String str) {
        c cVar = a.f9617a;
        String strK = cVar.k("pagevisit.routes", "");
        int i9 = cVar.i("pagevisit.duration", 0);
        if (!TextUtils.isEmpty(strK)) {
            PageVisitBean pageVisitBean = new PageVisitBean(context);
            pageVisitBean.setActivities(strK);
            pageVisitBean.setDuration(i9);
            pageVisitBean.setTime(e.A());
            SimplerRouter.getInstance().addTrackEvent(context, str, pageVisitBean);
        }
        ((HashMap) cVar.f10402a).put("pagevisit.duration", String.valueOf(0));
        cVar.p("pagevisit.routes", "");
    }

    public void onPause(Context context, String str) {
        if (context == null) {
            a.a.r("PageVisitAgent", "onPause() called without context.");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String simpleName = context.getClass().getSimpleName();
        a.a.C("PageVisitAgent", "onPause: " + simpleName + " appCode:" + str);
        f.a(new HandlePageVisitRunnable(context, str, simpleName, jCurrentTimeMillis, 1));
    }

    public void onResume(Context context, String str) {
        if (context == null) {
            a.a.r("PageVisitAgent", "onPause() called without context.");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String simpleName = context.getClass().getSimpleName();
        a.a.C("PageVisitAgent", "onResume: " + simpleName + " appCode:" + str);
        f.a(new HandlePageVisitRunnable(context, str, simpleName, jCurrentTimeMillis, 0));
    }
}

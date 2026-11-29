package x1;

import android.app.AppOpsManager;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Binder;
import android.os.Process;
import android.os.UserManager;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.activity.R$id;
import com.oplus.cota.statistics.ReportEventJobService;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$dimen;
import com.support.appcompat.R$styleable;
import java.io.Closeable;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class j implements l0 {
    public static int a(Context context, String str) {
        int iC;
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, iMyPid, iMyUid) != -1) {
            String strD = w.e.d(str);
            if (strD != null) {
                if (packageName == null) {
                    String[] packagesForUid = context.getPackageManager().getPackagesForUid(iMyUid);
                    if (packagesForUid != null && packagesForUid.length > 0) {
                        packageName = packagesForUid[0];
                    }
                }
                int iMyUid2 = Process.myUid();
                String packageName2 = context.getPackageName();
                if (iMyUid2 == iMyUid && Objects.equals(packageName2, packageName)) {
                    AppOpsManager appOpsManagerC = w.f.c(context);
                    iC = w.f.a(appOpsManagerC, strD, Binder.getCallingUid(), packageName);
                    if (iC == 0) {
                        iC = w.f.a(appOpsManagerC, strD, iMyUid, w.f.b(context));
                    }
                } else {
                    iC = w.e.c((AppOpsManager) w.e.a(context, AppOpsManager.class), strD, packageName);
                }
                if (iC != 0) {
                    return -2;
                }
            }
            return 0;
        }
        return -1;
    }

    public static final void b(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                d.a(th, th2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static aa.f c(aa.f fVar, aa.f fVar2, ja.p pVar) {
        ka.i.e(pVar, "<this>");
        if (pVar instanceof ca.a) {
            return ((ca.a) pVar).create(fVar, fVar2);
        }
        aa.k context = fVar2.getContext();
        return context == aa.l.f198a ? new ba.b(fVar2, fVar, pVar) : new ba.c(fVar2, context, pVar, fVar);
    }

    public static int d(Context context, int i7) {
        if (i7 == R$attr.couiColorFocus || i7 == R$attr.couiColorDisable) {
            return a0.d.f(e(context, R$attr.couiColorContainerTheme, 0), Color.alpha(e(context, i7, 0)));
        }
        if (i7 != R$attr.couiColorFocusOutline) {
            return e(context, i7, 0);
        }
        return a0.d.f(e(context, R$attr.couiColorLabelTheme, 0), Color.alpha(e(context, i7, 0)));
    }

    public static int e(Context context, int i7, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i7});
        int color = typedArrayObtainStyledAttributes.getColor(0, i10);
        typedArrayObtainStyledAttributes.recycle();
        return color;
    }

    public static int f(Context context, int i7) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i7});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    public static float g(Context context, int i7) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i7});
        float f2 = typedArrayObtainStyledAttributes.getFloat(0, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        return f2;
    }

    public static float h(Context context, int i7) {
        TypedValue typedValue = new TypedValue();
        try {
            context.getResources().getValue(i7, typedValue, true);
            return typedValue.getFloat();
        } catch (Resources.NotFoundException | NumberFormatException e10) {
            Log.e("COUIContextUtil", "getFloat: failed error=" + e10);
            return 0.0f;
        }
    }

    public static aa.f i(aa.f fVar) {
        aa.f fVarIntercepted;
        ka.i.e(fVar, "<this>");
        ca.c cVar = fVar instanceof ca.c ? (ca.c) fVar : null;
        return (cVar == null || (fVarIntercepted = cVar.intercepted()) == null) ? fVar : fVarIntercepted;
    }

    public static boolean j(Context context) {
        if (context == null) {
            return false;
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(R$styleable.COUITheme);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUITheme_isCOUIDarkTheme, false);
        typedArrayObtainStyledAttributes.recycle();
        return z10;
    }

    public static w9.c k(ja.a aVar) {
        return new w9.i(aVar);
    }

    public static w9.i l(ja.a aVar) {
        ka.i.e(aVar, "initializer");
        return new w9.i(aVar);
    }

    public static final void m(View view, androidx.activity.r rVar) {
        ka.i.e(view, "<this>");
        view.setTag(R$id.view_tree_on_back_pressed_dispatcher_owner, rVar);
    }

    public static void n(TextView textView) {
        if (textView == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-2, -2);
        } else {
            layoutParams.width = -2;
            layoutParams.height = -2;
        }
        textView.setLayoutParams(layoutParams);
        int dimensionPixelOffset = textView.getContext().getResources().getDimensionPixelOffset(R$dimen.text_ripple_bg_padding_vertical);
        int dimensionPixelOffset2 = textView.getContext().getResources().getDimensionPixelOffset(R$dimen.text_ripple_bg_padding_horizontal);
        textView.setPadding(dimensionPixelOffset2, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset);
        l5.b bVar = new l5.b(textView.getContext());
        bVar.f6974h = 1;
        bVar.setRadius(-1);
        textView.setBackground(bVar);
        textView.setForceDarkAllowed(false);
        if (i0.o0.c(textView) == null) {
            i0.o0.j(textView, new com.google.android.material.datepicker.m(3));
        }
    }

    public static void o(Context context) {
        try {
            if (((UserManager) r8.n0.f(context).f8585a).isUserUnlocked() && q8.b.h(context).f().size() <= 0) {
                JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
                r8.g0.a("ReportSchedule", "cancel schedule");
                jobScheduler.cancel(20200513);
                return;
            }
            JobScheduler jobScheduler2 = (JobScheduler) context.getSystemService("jobscheduler");
            JobInfo.Builder builder = new JobInfo.Builder(20200513, new ComponentName(context.getPackageName(), ReportEventJobService.class.getName()));
            builder.setMinimumLatency(300000L);
            builder.setRequiredNetworkType(1);
            builder.setPersisted(true);
            JobInfo jobInfoBuild = builder.build();
            r8.g0.a("ReportSchedule", "start schedule");
            jobScheduler2.schedule(jobInfoBuild);
        } catch (Exception e10) {
            r8.g0.a("ReportSchedule", "ReportEventJobService error: " + e10.getMessage());
        }
    }
}

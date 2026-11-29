package com.oplus.drs.core.schduler;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import com.oplus.drs.base.ChannelMode;
import com.oplus.drs.base.util.Consumer;
import com.oplus.drs.base.util.Supplier;
import com.oplus.drs.base.util.ToLongFunction;
import com.oppo.obus.common.configmetadata.core.entity.common.MinCommonConfig;
import i6.e;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ToLongFunction f7527b;
    public final Consumer c;
    public final Supplier d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final UploadJobScheduler$BackendStrategy f7528e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f7529f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f7530g = new AtomicBoolean(false);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicLong f7531h = new AtomicLong(0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicReference f7532i = new AtomicReference();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile UploadJobScheduler$Backend f7533j = UploadJobScheduler$Backend.NONE;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile long f7534k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile long f7535l = -1;

    public c(String str, ToLongFunction toLongFunction, Consumer consumer, Supplier supplier, UploadJobScheduler$BackendStrategy uploadJobScheduler$BackendStrategy, e eVar) {
        this.f7526a = str;
        this.f7527b = toLongFunction;
        this.c = consumer;
        this.d = supplier;
        this.f7528e = uploadJobScheduler$BackendStrategy;
        this.f7529f = eVar;
    }

    public static String a(long j2, long j3) {
        if (j2 <= 0) {
            return "";
        }
        double d = j3 / j2;
        return (d < 0.95d || d > 1.05d) ? String.format(", scale=%.2fx", Double.valueOf(d)) : "";
    }

    public static String f(long j2) {
        if (j2 < 60000) {
            return androidx.view.e.n(new StringBuilder(), j2 / 1000, "s");
        }
        if (j2 < 3600000) {
            long j3 = j2 / 60000;
            long j4 = (j2 % 60000) / 1000;
            if (j4 <= 0) {
                return j3 + "m";
            }
            return j3 + "m" + j4 + "s";
        }
        long j10 = j2 / 3600000;
        long j11 = (j2 % 3600000) / 60000;
        if (j11 <= 0) {
            return j10 + "h";
        }
        return j10 + "h" + j11 + "m";
    }

    public final void b(String str) {
        ScheduledFuture scheduledFuture = (ScheduledFuture) this.f7532i.getAndSet(null);
        if (scheduledFuture != null && !scheduledFuture.isDone()) {
            scheduledFuture.cancel(false);
        }
        if (this.f7530g.get()) {
            v8.d.j("UploadJobScheduler", this.f7526a + " thread cancelled, reason=" + str);
        }
    }

    public final UploadJobScheduler$Backend c(Context context) {
        UploadJobScheduler$BackendStrategy uploadJobScheduler$BackendStrategy = UploadJobScheduler$BackendStrategy.FIXED_THREAD;
        UploadJobScheduler$BackendStrategy uploadJobScheduler$BackendStrategy2 = this.f7528e;
        if (uploadJobScheduler$BackendStrategy2 == uploadJobScheduler$BackendStrategy) {
            return UploadJobScheduler$Backend.THREAD;
        }
        if (uploadJobScheduler$BackendStrategy2 != UploadJobScheduler$BackendStrategy.FIXED_JOB && h(context) < 3600000) {
            return UploadJobScheduler$Backend.THREAD;
        }
        return UploadJobScheduler$Backend.JOB;
    }

    public final long d(Context context, long j2) {
        long jA = ((ja.e) this.d.get()).a(j2);
        long j3 = this.f7534k >= 0 ? this.f7534k : 0L;
        if (j2 <= 0) {
            j2 = 7200000;
        }
        long jMax = Math.max(0L, jA);
        long jMin = Math.min(600000L, Math.max(10000L, j2 / 10)) / 1000;
        long jAbs = jMax - ((jMin > 0 ? (Math.abs(j3) / 1000) % (jMin + 1) : 0L) * 1000);
        if (jAbs < 180000) {
            jAbs = 180000;
        }
        return jAbs > jMax ? jMax : jAbs;
    }

    public final String e() {
        Context context = q8.a.f12647a;
        Context applicationContext = context != null ? context.getApplicationContext() : null;
        long jH = applicationContext != null ? h(applicationContext) : 0L;
        StringBuilder sb2 = new StringBuilder("PeriodicTask{name=");
        sb2.append(this.f7526a);
        sb2.append(", strategy=");
        sb2.append(this.f7528e);
        sb2.append(", active=");
        sb2.append(this.f7533j);
        sb2.append(", base=");
        sb2.append(jH > 0 ? u4.d.u(jH) : "N/A");
        sb2.append(", firstDelayStable=");
        sb2.append(this.f7534k >= 0 ? u4.d.u(this.f7534k) : "N/A");
        sb2.append(", lastDelay=");
        sb2.append(this.f7535l >= 0 ? u4.d.u(this.f7535l) : "N/A");
        sb2.append(", policy=");
        sb2.append(((ja.e) this.d.get()).getClass().getSimpleName());
        sb2.append("}");
        return sb2.toString();
    }

    public final String g() {
        MinCommonConfig minCommonConfig;
        int iIntValue;
        String str = this.f7526a;
        if ("PSEUDO".equals(str)) {
            b9.e eVar = x8.b.c;
            minCommonConfig = eVar != null ? eVar.f2627g : null;
            return (minCommonConfig == null || (iIntValue = minCommonConfig.getPseudoPeriodMinutes().intValue()) <= 0) ? "default:5min" : androidx.view.e.h(iIntValue, "config:", "min");
        }
        if (!"NON_REALTIME".equals(str)) {
            return "unkown";
        }
        ChannelMode channelMode = q8.a.c;
        b9.e eVar2 = x8.b.c;
        minCommonConfig = eVar2 != null ? eVar2.f2627g : null;
        if (minCommonConfig != null) {
            if (channelMode == ChannelMode.DRS) {
                int iIntValue2 = minCommonConfig.getDrsUploadPeriodMinutes().intValue();
                if (iIntValue2 > 0) {
                    return androidx.view.e.h(iIntValue2, "config:", "min(DRS)");
                }
            } else {
                int iIntValue3 = minCommonConfig.getDefaultObusUploadPeriodMinutes().intValue();
                if (iIntValue3 > 0) {
                    return androidx.view.e.h(iIntValue3, "config:", "min(OBUS)");
                }
            }
        }
        return channelMode == ChannelMode.DRS ? "default:120min(DRS)" : "default:15min(OBUS)";
    }

    public final long h(Context context) {
        long jApplyAsLong;
        try {
            jApplyAsLong = this.f7527b.applyAsLong(context);
        } catch (Throwable unused) {
            jApplyAsLong = 0;
        }
        return Math.max(180000L, jApplyAsLong);
    }

    public final void i(Context context, String str) {
        try {
            this.c.accept(context);
        } catch (Throwable th) {
            v8.d.d(5, "UploadJobScheduler", dc.a.i(new StringBuilder(), this.f7526a, " ", str, " trigger error"), th);
        }
    }

    public final void j(Context context, String str, long j2) {
        String str2 = this.f7526a;
        if (this.f7529f == null || context == null) {
            return;
        }
        try {
            JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
            if (jobScheduler == null) {
                v8.d.k("UploadJobScheduler", str2 + " scheduleJob: JobScheduler is null");
                return;
            }
            ComponentName componentName = new ComponentName(context, (Class<?>) UploadJobService.class);
            long jMax = Math.max(0L, j2);
            long jH = h(context);
            JobInfo.Builder minimumLatency = new JobInfo.Builder(285639111, componentName).setRequiredNetworkType(1).setMinimumLatency(jMax);
            jobScheduler.cancel(285639111);
            int iSchedule = jobScheduler.schedule(minimumLatency.build());
            if (!"startup".equals(str)) {
                v8.d.j("UploadJobScheduler", str2 + " scheduleJob, reason=" + str + ", delay=" + f(jMax) + ", result=" + iSchedule);
                return;
            }
            v8.d.j("UploadJobScheduler", str2 + " first trigger in " + f(jMax) + " (random spread), base=" + f(jH) + ", " + g() + ", policy=" + d.a() + ", result=" + iSchedule);
        } catch (Throwable th) {
            v8.d.d(5, "UploadJobScheduler", str2 + " scheduleJob error", th);
        }
    }

    public final void k(Context context, String str, long j2) {
        if (this.f7533j != UploadJobScheduler$Backend.THREAD) {
            return;
        }
        long j3 = this.f7531h.get();
        long jH = h(context);
        this.f7535l = j2;
        ScheduledFuture scheduledFuture = (ScheduledFuture) this.f7532i.getAndSet(((ScheduledThreadPoolExecutor) r8.e.h()).schedule(new b(this, j3, context), Math.max(0L, j2), TimeUnit.MILLISECONDS));
        if (scheduledFuture != null && !scheduledFuture.isDone()) {
            scheduledFuture.cancel(false);
        }
        if (!"startup".equals(str)) {
            StringBuilder sb2 = new StringBuilder();
            dc.a.s(sb2, this.f7526a, " thread scheduled, reason=", str, ", delay=");
            sb2.append(f(j2));
            v8.d.j("UploadJobScheduler", sb2.toString());
            return;
        }
        v8.d.j("UploadJobScheduler", this.f7526a + " first trigger in " + f(j2) + " (random spread), base=" + f(jH) + ", " + g() + ", policy=" + d.a());
    }

    public final void l(Context context) {
        if (context != null && this.f7530g.compareAndSet(false, true)) {
            m(context, c(context), "startup");
        }
    }

    public final void m(Context context, UploadJobScheduler$Backend uploadJobScheduler$Backend, String str) {
        if (uploadJobScheduler$Backend == this.f7533j) {
            if (uploadJobScheduler$Backend == UploadJobScheduler$Backend.THREAD) {
                this.f7531h.incrementAndGet();
                b("reschedule");
                long jH = h(context);
                if (this.f7534k < 0) {
                    this.f7534k = d.b(jH);
                }
                k(context, str, Math.max(180000L, ((ja.e) this.d.get()).a(jH)));
                return;
            }
            if (uploadJobScheduler$Backend != UploadJobScheduler$Backend.JOB || this.f7529f == null) {
                return;
            }
            long jH2 = h(context);
            if (this.f7534k < 0) {
                this.f7534k = d.b(jH2);
            }
            j(context, str, d(context, jH2));
            return;
        }
        this.f7531h.incrementAndGet();
        if (this.f7533j == UploadJobScheduler$Backend.THREAD) {
            b("switch");
        } else if (this.f7533j == UploadJobScheduler$Backend.JOB && this.f7529f != null && context != null) {
            try {
                JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
                if (jobScheduler != null) {
                    jobScheduler.cancel(285639111);
                }
            } catch (Throwable unused) {
            }
        }
        this.f7533j = uploadJobScheduler$Backend;
        v8.d.j("UploadJobScheduler", this.f7526a + " backend switched to " + uploadJobScheduler$Backend + " (" + str + ")");
        if (uploadJobScheduler$Backend == UploadJobScheduler$Backend.THREAD) {
            long jH3 = h(context);
            if (this.f7534k < 0) {
                this.f7534k = d.b(jH3);
            }
            k(context, str, this.f7534k);
            return;
        }
        if (uploadJobScheduler$Backend == UploadJobScheduler$Backend.JOB) {
            if (this.f7529f == null) {
                v8.d.k("UploadJobScheduler", this.f7526a + " startJob ignored: jobConfig=null");
                return;
            }
            long jH4 = h(context);
            if (this.f7534k < 0) {
                this.f7534k = d.b(jH4);
            }
            j(context, str, this.f7534k);
        }
    }
}

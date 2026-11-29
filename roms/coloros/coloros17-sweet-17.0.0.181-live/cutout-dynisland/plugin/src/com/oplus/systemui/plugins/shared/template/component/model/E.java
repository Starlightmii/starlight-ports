package com.oplus.systemui.plugins.shared.template.component.model;

import android.app.Notification;
import android.content.Context;
import android.text.TextUtils;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0547sl;
import com.oplus.systemui.plugins.r8.E2;
import com.oplus.systemui.plugins.r8.Fa;
import java.time.Duration;
import java.time.Instant;
import java.util.List;
import kotlin.Result;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public abstract class E {
    public static C a(Context context, Notification.Metric metric) {
        Object objA;
        x xVar;
        Intrinsics.checkNotNull(metric);
        try {
            objA = Integer.valueOf(metric.getSemanticStyle());
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        if (objA instanceof Result.Failure) {
            objA = 0;
        }
        int iIntValue = ((Number) objA).intValue();
        Notification.Metric.TimeDifference value = metric.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        Notification.Metric.MetricValue.ValueString valueString = value.toValueString(context);
        Intrinsics.checkNotNullExpressionValue(valueString, "toValueString(...)");
        CharSequence string = !TextUtils.isEmpty(valueString.subtext()) ? context.getString(R.string.metric_label_unit, metric.getLabel(), valueString.subtext()) : metric.getLabel();
        Intrinsics.checkNotNull(string);
        if (value instanceof Notification.Metric.TimeDifference) {
            Notification.Metric.TimeDifference timeDifference = value;
            boolean z = timeDifference.getFormat() == 1;
            boolean zIsTimer = timeDifference.isTimer();
            if (timeDifference.getZeroTime() != null) {
                Instant zeroTime = timeDifference.getZeroTime();
                if (zeroTime != null) {
                    return new z(zeroTime, zIsTimer, z, string, iIntValue);
                }
                throw new IllegalStateException("Required value was null.");
            }
            if (timeDifference.getZeroElapsedRealtime() != null) {
                Long zeroElapsedRealtime = timeDifference.getZeroElapsedRealtime();
                if (zeroElapsedRealtime != null) {
                    return new y(zeroElapsedRealtime.longValue(), zIsTimer, z, string, iIntValue);
                }
                throw new IllegalStateException("Required value was null.");
            }
            if (timeDifference.getPausedDuration() != null) {
                Duration pausedDuration = timeDifference.getPausedDuration();
                if (pausedDuration != null) {
                    return new A(pausedDuration, zIsTimer, z, string, iIntValue);
                }
                throw new IllegalStateException("Required value was null.");
            }
            List listTextVariants = valueString.textVariants();
            Intrinsics.checkNotNullExpressionValue(listTextVariants, "textVariants(...)");
            xVar = new x(listTextVariants, string, iIntValue);
        } else {
            List listTextVariants2 = valueString.textVariants();
            Intrinsics.checkNotNullExpressionValue(listTextVariants2, "textVariants(...)");
            xVar = new x(listTextVariants2, string, iIntValue);
        }
        return xVar;
    }

    public static final Fa b(Notification.MetricStyle metricStyle, final Context context) {
        Intrinsics.checkNotNullParameter(metricStyle, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        List metrics = metricStyle.getMetrics();
        Intrinsics.checkNotNullExpressionValue(metrics, "getMetrics(...)");
        Intrinsics.checkNotNullParameter(metrics, "<this>");
        return AbstractC0547sl.M(new E2(1, metrics), new Function1() { // from class: com.oplus.systemui.plugins.shared.template.component.model.D
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return E.a(context, (Notification.Metric) obj);
            }
        });
    }
}

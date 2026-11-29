package com.oplus.utrace.lib;

import android.os.Build;
import android.os.Bundle;
import com.heytap.log.a;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.Oc;
import com.oplus.systemui.plugins.r8.Qc;
import com.oplus.systemui.plugins.r8.Rc;
import com.oplus.utrace.utils.Logs;
import com.oplus.utrace.utils.TimeSupplier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.b;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class SdkConfigData {
    public static final Companion Companion;
    private static final long DEFAULT_BIND_WINDOW;
    private static final long DEFAULT_EXPIRE_WINDOW;
    private static final FlowCtrl DEFAULT_OVERFLOW;
    private static final String KEY_BIND_WINDOW = "bind_window";
    private static final String KEY_EXPIRE_TIME = "expire_time";
    private static final String KEY_HLOG_CTRL = "hlog_ctrl";
    private static final String KEY_LOGS_DEBUGGABLE = "logs_debuggable";
    private static final String KEY_MAX_FLOW = "max_flow";
    private static final String KEY_OVERFLOW_MAX = "overflow_max";
    private static final String KEY_OVERFLOW_PT = "overflow_pt";
    private static final String KEY_OVERFLOW_WINDOW = "overflow_window";
    private static final String KEY_PATTERN = "pattern";
    private static final String KEY_TRACE_CACHE_METRICS = "trace_cache_metrics";
    private static final String KEY_TRACE_LOG_CTRL = "trace_log_ctrl";
    private static final String KEY_WINDOW = "window";
    private static final String TAG = "UTrace.Lib.SdkConfigData";
    private final long bindWindow;
    private final long expireTime;
    private final Map<String, FlowCtrl> flowCtrlPt;
    private final HLogCtrl hLogCtrl;
    private final boolean isEnabled;
    private final boolean logsDebuggable;
    private final FlowCtrl overflow;
    private final String overflowPt;
    private final TraceCacheMetrics traceCacheMetrics;
    private final TraceLogCtrl traceLogCtrl;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final SdkConfigData create(boolean z, long j, long j2, String str, boolean z2, String str2, String str3, String str4, long j3, long j4) {
            return new SdkConfigData(z, new FlowCtrl(j >= 1000 ? j : 1000L, j2 <= 0 ? LongCompanionObject.MAX_VALUE : j2), str, z2, TraceCacheMetrics.Companion.fromJsonString$utrace_lib_release(str2), TraceLogCtrl.Companion.fromJsonString$utrace_lib_release(str3), HLogCtrl.Companion.fromJsonString(str4), j3 < 60000 ? 60000L : j3, j4);
        }

        public static /* synthetic */ long expireTime$default(Companion companion, Float f, int i, Object obj) {
            if ((i & 1) != 0) {
                f = null;
            }
            return companion.expireTime(f);
        }

        private static /* synthetic */ void getDEFAULT_BIND_WINDOW$annotations() {
        }

        public static /* synthetic */ void getDEFAULT_EXPIRE_WINDOW$annotations() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long now() {
            return TimeSupplier.Companion.getInstance().currentTimeMillis();
        }

        private final Map<String, FlowCtrl> parseOverflowPtListToMap(List<FlowCtrlPt0> list) {
            HashMap map = new HashMap();
            for (FlowCtrlPt0 flowCtrlPt0 : list) {
                FlowCtrl flowCtrl = new FlowCtrl(flowCtrlPt0.getWindow(), flowCtrlPt0.getMaxFlow());
                Iterator<T> it = flowCtrlPt0.getPatterns().iterator();
                while (it.hasNext()) {
                    map.put((String) it.next(), flowCtrl);
                }
            }
            return map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r14v2, types: [kotlin.Result$Failure] */
        /* JADX WARN: Type inference failed for: r14v3, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r14v4 */
        /* JADX WARN: Type inference failed for: r14v6 */
        /* JADX WARN: Type inference failed for: r14v8, types: [java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r14v9 */
        /* JADX WARN: Type inference failed for: r7v0, types: [kotlin.collections.EmptyList] */
        /* JADX WARN: Type inference failed for: r7v1 */
        /* JADX WARN: Type inference failed for: r7v2, types: [java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r9v0, types: [java.util.List] */
        private final List<FlowCtrlPt0> parseOverflowPtToList(String str) {
            ?? A;
            ?? arrayList;
            try {
                JSONArray jSONArray = new JSONArray(str);
                Rc rcI = AbstractC0594uc.I(0, jSONArray.length());
                ArrayList arrayList2 = new ArrayList();
                Iterator it = rcI.iterator();
                while (((Qc) it).d) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(((Oc) it).nextInt());
                    if (jSONObjectOptJSONObject != null) {
                        arrayList2.add(jSONObjectOptJSONObject);
                    }
                }
                A = new ArrayList();
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    JSONObject jSONObject = (JSONObject) obj;
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(SdkConfigData.KEY_PATTERN);
                    if (jSONArrayOptJSONArray != null) {
                        Intrinsics.checkNotNullExpressionValue(jSONArrayOptJSONArray, "optJSONArray(KEY_PATTERN)");
                        Rc rcI2 = AbstractC0594uc.I(0, jSONArrayOptJSONArray.length());
                        arrayList = new ArrayList();
                        Iterator it2 = rcI2.iterator();
                        while (((Qc) it2).d) {
                            String strOptString = jSONArrayOptJSONArray.optString(((Oc) it2).nextInt());
                            if (strOptString != null) {
                                arrayList.add(strOptString);
                            }
                        }
                    } else {
                        arrayList = EmptyList.b;
                    }
                    ?? r9 = arrayList;
                    long jOptLong = jSONObject.optLong(SdkConfigData.KEY_WINDOW);
                    long jOptLong2 = jSONObject.optLong(SdkConfigData.KEY_MAX_FLOW);
                    FlowCtrlPt0 flowCtrlPt0 = (r9.isEmpty() || jOptLong < 1000 || jOptLong2 <= 0) ? null : new FlowCtrlPt0(r9, jOptLong, jOptLong2);
                    if (flowCtrlPt0 != null) {
                        A.add(flowCtrlPt0);
                    }
                }
            } catch (Throwable th) {
                A = b.a(th);
            }
            Throwable thA = Result.a(A);
            if (thA != null) {
                Logs logs = Logs.INSTANCE;
                StringBuilder sbO = a.o("parseOverflowPt() string=", str, " exception=");
                sbO.append(thA.getMessage());
                logs.d(SdkConfigData.TAG, sbO.toString(), thA);
            }
            EmptyList emptyList = EmptyList.b;
            boolean z = A instanceof Result.Failure;
            ?? r14 = A;
            if (z) {
                r14 = emptyList;
            }
            return (List) r14;
        }

        public final long bindWindow(boolean z) {
            if (z) {
                return 60000L;
            }
            return ConstValuesKt.HOUR;
        }

        public final SdkConfigData createFromBundle(Bundle bundle) {
            Object objA;
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            try {
                boolean z = bundle.getBoolean("is_enabled", false);
                long j = bundle.getLong(SdkConfigData.KEY_OVERFLOW_WINDOW, SdkConfigData.DEFAULT_OVERFLOW.getWindow());
                long j2 = bundle.getLong(SdkConfigData.KEY_OVERFLOW_MAX, SdkConfigData.DEFAULT_OVERFLOW.getMaxFlow());
                String string = bundle.getString(SdkConfigData.KEY_OVERFLOW_PT, SdkConfigConst.EMPTY_JSON_ARRAY);
                Intrinsics.checkNotNullExpressionValue(string, "bundle.getString(KEY_OVE…LOW_PT, EMPTY_JSON_ARRAY)");
                boolean z2 = bundle.getBoolean(SdkConfigData.KEY_LOGS_DEBUGGABLE, Logs.INSTANCE.getDebuggable());
                String string2 = bundle.getString(SdkConfigData.KEY_TRACE_CACHE_METRICS, "");
                Intrinsics.checkNotNullExpressionValue(string2, "bundle.getString(KEY_TRACE_CACHE_METRICS, \"\")");
                String string3 = bundle.getString(SdkConfigData.KEY_TRACE_LOG_CTRL, "");
                Intrinsics.checkNotNullExpressionValue(string3, "bundle.getString(KEY_TRACE_LOG_CTRL, \"\")");
                String string4 = bundle.getString(SdkConfigData.KEY_HLOG_CTRL, "");
                Intrinsics.checkNotNullExpressionValue(string4, "bundle.getString(KEY_HLOG_CTRL, \"\")");
                objA = create(z, j, j2, string, z2, string2, string3, string4, bundle.getLong(SdkConfigData.KEY_BIND_WINDOW, SdkConfigData.DEFAULT_BIND_WINDOW), bundle.getLong(SdkConfigData.KEY_EXPIRE_TIME, now()));
            } catch (Throwable th) {
                objA = b.a(th);
            }
            Throwable thA = Result.a(objA);
            if (thA != null) {
                Logs.INSTANCE.d(SdkConfigData.TAG, "createFromBundle() exception: " + thA.getMessage(), thA);
            }
            if (objA instanceof Result.Failure) {
                objA = null;
            }
            return (SdkConfigData) objA;
        }

        public final SdkConfigData createFromJSONString(String s) {
            Object objA;
            Intrinsics.checkNotNullParameter(s, "s");
            try {
                String str = !StringsKt.isBlank(s) ? s : null;
                if (str != null) {
                    JSONObject jSONObject = new JSONObject(str);
                    boolean zOptBoolean = jSONObject.optBoolean("is_enabled", false);
                    long jOptLong = jSONObject.optLong(SdkConfigData.KEY_OVERFLOW_WINDOW, SdkConfigData.DEFAULT_OVERFLOW.getWindow());
                    long jOptLong2 = jSONObject.optLong(SdkConfigData.KEY_OVERFLOW_MAX, SdkConfigData.DEFAULT_OVERFLOW.getMaxFlow());
                    String strOptString = jSONObject.optString(SdkConfigData.KEY_OVERFLOW_PT, SdkConfigConst.EMPTY_JSON_ARRAY);
                    Intrinsics.checkNotNullExpressionValue(strOptString, "it.optString(KEY_OVERFLOW_PT, EMPTY_JSON_ARRAY)");
                    boolean zOptBoolean2 = jSONObject.optBoolean(SdkConfigData.KEY_LOGS_DEBUGGABLE, Logs.INSTANCE.getDebuggable());
                    String strOptString2 = jSONObject.optString(SdkConfigData.KEY_TRACE_CACHE_METRICS, "");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "it.optString(KEY_TRACE_CACHE_METRICS, \"\")");
                    String strOptString3 = jSONObject.optString(SdkConfigData.KEY_TRACE_LOG_CTRL, "");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "it.optString(KEY_TRACE_LOG_CTRL, \"\")");
                    String strOptString4 = jSONObject.optString(SdkConfigData.KEY_HLOG_CTRL, "");
                    Intrinsics.checkNotNullExpressionValue(strOptString4, "it.optString(KEY_HLOG_CTRL, \"\")");
                    objA = create(zOptBoolean, jOptLong, jOptLong2, strOptString, zOptBoolean2, strOptString2, strOptString3, strOptString4, jSONObject.optLong(SdkConfigData.KEY_BIND_WINDOW, SdkConfigData.DEFAULT_BIND_WINDOW), jSONObject.optLong(SdkConfigData.KEY_EXPIRE_TIME, now()));
                } else {
                    objA = null;
                }
            } catch (Throwable th) {
                objA = b.a(th);
            }
            Throwable thA = Result.a(objA);
            if (thA != null) {
                Logs logs = Logs.INSTANCE;
                StringBuilder sbO = a.o("createFromJSONString() string='", s, "' exception='");
                sbO.append(thA.getMessage());
                sbO.append('\'');
                logs.d(SdkConfigData.TAG, sbO.toString(), thA);
            }
            return (SdkConfigData) (objA instanceof Result.Failure ? null : objA);
        }

        /* JADX WARN: Code duplicated, block: B:9:0x001a  */
        public final long expireTime(Float f) {
            long default_expire_window;
            if (f == null) {
                default_expire_window = getDEFAULT_EXPIRE_WINDOW();
            } else {
                if (f.floatValue() <= 0.0f) {
                    f = null;
                }
                if (f != null) {
                    default_expire_window = (long) (f.floatValue() * ConstValuesKt.HOUR);
                } else {
                    default_expire_window = getDEFAULT_EXPIRE_WINDOW();
                }
            }
            return now() + default_expire_window;
        }

        public final long getDEFAULT_EXPIRE_WINDOW() {
            return SdkConfigData.DEFAULT_EXPIRE_WINDOW;
        }

        public final Map<String, FlowCtrl> parseOverflowPt$utrace_lib_release(String s) {
            Intrinsics.checkNotNullParameter(s, "s");
            return parseOverflowPtListToMap(parseOverflowPtToList(s));
        }

        private Companion() {
        }
    }

    public static final class FlowCtrl {
        private final long maxFlow;
        private final long window;

        public FlowCtrl() {
            this(0L, 0L, 3, null);
        }

        public static /* synthetic */ FlowCtrl copy$default(FlowCtrl flowCtrl, long j, long j2, int i, Object obj) {
            if ((i & 1) != 0) {
                j = flowCtrl.window;
            }
            if ((i & 2) != 0) {
                j2 = flowCtrl.maxFlow;
            }
            return flowCtrl.copy(j, j2);
        }

        public final long component1() {
            return this.window;
        }

        public final long component2() {
            return this.maxFlow;
        }

        public final FlowCtrl copy(long j, long j2) {
            return new FlowCtrl(j, j2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FlowCtrl)) {
                return false;
            }
            FlowCtrl flowCtrl = (FlowCtrl) obj;
            return this.window == flowCtrl.window && this.maxFlow == flowCtrl.maxFlow;
        }

        public final long getMaxFlow() {
            return this.maxFlow;
        }

        public final long getWindow() {
            return this.window;
        }

        public int hashCode() {
            return Long.hashCode(this.maxFlow) + (Long.hashCode(this.window) * 31);
        }

        public String toString() {
            return "FlowCtrl(window=" + this.window + ", maxFlow=" + this.maxFlow + ')';
        }

        public FlowCtrl(long j, long j2) {
            this.window = j;
            this.maxFlow = j2;
        }

        public /* synthetic */ FlowCtrl(long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? ConstValuesKt.DAY : j, (i & 2) != 0 ? LongCompanionObject.MAX_VALUE : j2);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class FlowCtrlPt0 {
        private final long maxFlow;
        private final List<String> patterns;
        private final long window;

        public FlowCtrlPt0() {
            this(null, 0L, 0L, 7, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FlowCtrlPt0 copy$default(FlowCtrlPt0 flowCtrlPt0, List list, long j, long j2, int i, Object obj) {
            if ((i & 1) != 0) {
                list = flowCtrlPt0.patterns;
            }
            if ((i & 2) != 0) {
                j = flowCtrlPt0.window;
            }
            if ((i & 4) != 0) {
                j2 = flowCtrlPt0.maxFlow;
            }
            return flowCtrlPt0.copy(list, j, j2);
        }

        public final List<String> component1() {
            return this.patterns;
        }

        public final long component2() {
            return this.window;
        }

        public final long component3() {
            return this.maxFlow;
        }

        public final FlowCtrlPt0 copy(List<String> patterns, long j, long j2) {
            Intrinsics.checkNotNullParameter(patterns, "patterns");
            return new FlowCtrlPt0(patterns, j, j2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FlowCtrlPt0)) {
                return false;
            }
            FlowCtrlPt0 flowCtrlPt0 = (FlowCtrlPt0) obj;
            return Intrinsics.areEqual(this.patterns, flowCtrlPt0.patterns) && this.window == flowCtrlPt0.window && this.maxFlow == flowCtrlPt0.maxFlow;
        }

        public final long getMaxFlow() {
            return this.maxFlow;
        }

        public final List<String> getPatterns() {
            return this.patterns;
        }

        public final long getWindow() {
            return this.window;
        }

        public int hashCode() {
            return Long.hashCode(this.maxFlow) + AbstractC0517rj.c(this.window, this.patterns.hashCode() * 31, 31);
        }

        public String toString() {
            return "FlowCtrlPt0(patterns=" + this.patterns + ", window=" + this.window + ", maxFlow=" + this.maxFlow + ')';
        }

        public FlowCtrlPt0(List<String> patterns, long j, long j2) {
            Intrinsics.checkNotNullParameter(patterns, "patterns");
            this.patterns = patterns;
            this.window = j;
            this.maxFlow = j2;
        }

        public FlowCtrlPt0(List list, long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? EmptyList.b : list, (i & 2) != 0 ? ConstValuesKt.DAY : j, (i & 4) != 0 ? LongCompanionObject.MAX_VALUE : j2);
        }
    }

    public static final class HLogCtrl {
        public static final Companion Companion = new Companion(null);
        private final int expireDays;
        private final int expireDaysV2;
        private int hlogEnv;
        private final boolean logEnabled;
        private final boolean logEnabledV2;
        private final int maxLogFileSizeMB;
        private final int maxLogFilesMB;

        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final HLogCtrl fromJsonString(String str) {
                Object objA;
                Intrinsics.checkNotNullParameter(str, "str");
                Integer num = null;
                if (StringsKt.isBlank(str)) {
                    str = null;
                }
                if (str == null) {
                    return null;
                }
                try {
                    objA = new JSONObject(str);
                } catch (Throwable th) {
                    objA = b.a(th);
                }
                if (objA instanceof Result.Failure) {
                    objA = null;
                }
                JSONObject jSONObject = (JSONObject) objA;
                if (jSONObject == null) {
                    return null;
                }
                boolean zOptBoolean = jSONObject.optBoolean(HLogConst.KEY_LOG_ENABLED, false);
                boolean zOptBoolean2 = jSONObject.optBoolean(HLogConst.KEY_LOG_ENABLED_V2, zOptBoolean);
                int iOptInt = jSONObject.optInt(HLogConst.KEY_LOG_EXPIRE_DAYS, 0);
                Integer numValueOf = Integer.valueOf(iOptInt);
                if (iOptInt <= 0) {
                    numValueOf = null;
                }
                int iIntValue = numValueOf != null ? numValueOf.intValue() : 7;
                int iOptInt2 = jSONObject.optInt(HLogConst.KEY_LOG_EXPIRE_DAYS_V2, iIntValue);
                Integer numValueOf2 = Integer.valueOf(iOptInt2);
                if (iOptInt2 <= 0) {
                    numValueOf2 = null;
                }
                int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : 7;
                int iOptInt3 = jSONObject.optInt(HLogConst.KEY_MAX_LOG_FILES_MB, 0);
                Integer numValueOf3 = Integer.valueOf(iOptInt3);
                if (iOptInt3 <= 0) {
                    numValueOf3 = null;
                }
                int iIntValue3 = numValueOf3 != null ? numValueOf3.intValue() : HLogConst.DEFAULT_MAX_LOG_FILES_MB;
                int iOptInt4 = jSONObject.optInt(HLogConst.KEY_MAX_LOG_FILE_SIZE_MB, 0);
                Integer numValueOf4 = Integer.valueOf(iOptInt4);
                Rc log_file_size_mb_range = HLogConst.INSTANCE.getLOG_FILE_SIZE_MB_RANGE();
                int i = log_file_size_mb_range.b;
                if (iOptInt4 <= log_file_size_mb_range.c && i <= iOptInt4) {
                    num = numValueOf4;
                }
                int iIntValue4 = num != null ? num.intValue() : 4;
                int iOptInt5 = jSONObject.optInt(HLogConst.KEY_HLOG_CONFIG_ENV, -1);
                HLogCtrl hLogCtrl = new HLogCtrl(zOptBoolean, iIntValue, iIntValue3, iIntValue4, zOptBoolean2, iIntValue2);
                hLogCtrl.setHlogEnv(iOptInt5);
                return hLogCtrl;
            }

            private Companion() {
            }
        }

        public HLogCtrl() {
            this(false, 0, 0, 0, false, 0, 63, null);
        }

        public static /* synthetic */ HLogCtrl copy$default(HLogCtrl hLogCtrl, boolean z, int i, int i2, int i3, boolean z2, int i4, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                z = hLogCtrl.logEnabled;
            }
            if ((i5 & 2) != 0) {
                i = hLogCtrl.expireDays;
            }
            if ((i5 & 4) != 0) {
                i2 = hLogCtrl.maxLogFilesMB;
            }
            if ((i5 & 8) != 0) {
                i3 = hLogCtrl.maxLogFileSizeMB;
            }
            if ((i5 & 16) != 0) {
                z2 = hLogCtrl.logEnabledV2;
            }
            if ((i5 & 32) != 0) {
                i4 = hLogCtrl.expireDaysV2;
            }
            boolean z3 = z2;
            int i6 = i4;
            return hLogCtrl.copy(z, i, i2, i3, z3, i6);
        }

        public static /* synthetic */ void getExpireDays$annotations() {
        }

        public static /* synthetic */ void getLogEnabled$annotations() {
        }

        public final boolean component1() {
            return this.logEnabled;
        }

        public final int component2() {
            return this.expireDays;
        }

        public final int component3() {
            return this.maxLogFilesMB;
        }

        public final int component4() {
            return this.maxLogFileSizeMB;
        }

        public final boolean component5() {
            return this.logEnabledV2;
        }

        public final int component6() {
            return this.expireDaysV2;
        }

        public final HLogCtrl copy(boolean z, int i, int i2, int i3, boolean z2, int i4) {
            return new HLogCtrl(z, i, i2, i3, z2, i4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof HLogCtrl)) {
                return false;
            }
            HLogCtrl hLogCtrl = (HLogCtrl) obj;
            return this.logEnabled == hLogCtrl.logEnabled && this.expireDays == hLogCtrl.expireDays && this.maxLogFilesMB == hLogCtrl.maxLogFilesMB && this.maxLogFileSizeMB == hLogCtrl.maxLogFileSizeMB && this.logEnabledV2 == hLogCtrl.logEnabledV2 && this.expireDaysV2 == hLogCtrl.expireDaysV2;
        }

        public final int getExpireDays() {
            return this.expireDays;
        }

        public final int getExpireDaysV2() {
            return this.expireDaysV2;
        }

        public final int getHlogEnv() {
            return this.hlogEnv;
        }

        public final boolean getLogEnabled() {
            return this.logEnabled;
        }

        public final boolean getLogEnabledV2() {
            return this.logEnabledV2;
        }

        public final int getMaxLogFileSizeMB() {
            return this.maxLogFileSizeMB;
        }

        public final int getMaxLogFilesMB() {
            return this.maxLogFilesMB;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v6, types: [int] */
        /* JADX WARN: Type inference failed for: r0v8 */
        /* JADX WARN: Type inference failed for: r0v9 */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2 */
        public int hashCode() {
            boolean z = this.logEnabled;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            int iC = a.c(this.maxLogFileSizeMB, a.c(this.maxLogFilesMB, a.c(this.expireDays, r0 * 31, 31), 31), 31);
            boolean z2 = this.logEnabledV2;
            return Integer.hashCode(this.expireDaysV2) + ((iC + (z2 ? 1 : z2)) * 31);
        }

        public final void setHlogEnv(int i) {
            this.hlogEnv = i;
        }

        public final String toJsonString() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(HLogConst.KEY_LOG_ENABLED, this.logEnabled);
            jSONObject.put(HLogConst.KEY_LOG_ENABLED_V2, this.logEnabledV2);
            jSONObject.put(HLogConst.KEY_LOG_EXPIRE_DAYS, this.expireDays);
            jSONObject.put(HLogConst.KEY_LOG_EXPIRE_DAYS_V2, this.expireDaysV2);
            jSONObject.put(HLogConst.KEY_MAX_LOG_FILES_MB, this.maxLogFilesMB);
            jSONObject.put(HLogConst.KEY_MAX_LOG_FILE_SIZE_MB, this.maxLogFileSizeMB);
            jSONObject.put(HLogConst.KEY_HLOG_CONFIG_ENV, this.hlogEnv);
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "JSONObject().also {\n    …Env)\n        }.toString()");
            return string;
        }

        public String toString() {
            return "HLogCtrl(logEnabled=" + this.logEnabled + ", expireDays=" + this.expireDays + ", maxLogFilesMB=" + this.maxLogFilesMB + ", maxLogFileSizeMB=" + this.maxLogFileSizeMB + ", logEnabledV2=" + this.logEnabledV2 + ", expireDaysV2=" + this.expireDaysV2 + ')';
        }

        public HLogCtrl(boolean z, int i, int i2, int i3, boolean z2, int i4) {
            this.logEnabled = z;
            this.expireDays = i;
            this.maxLogFilesMB = i2;
            this.maxLogFileSizeMB = i3;
            this.logEnabledV2 = z2;
            this.expireDaysV2 = i4;
            this.hlogEnv = -1;
        }

        public /* synthetic */ HLogCtrl(boolean z, int i, int i2, int i3, boolean z2, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this((i5 & 1) != 0 ? false : z, (i5 & 2) != 0 ? 7 : i, (i5 & 4) != 0 ? HLogConst.DEFAULT_MAX_LOG_FILES_MB : i2, (i5 & 8) != 0 ? 4 : i3, (i5 & 16) != 0 ? false : z2, (i5 & 32) != 0 ? 7 : i4);
        }
    }

    public static final class TraceCacheMetrics {
        public static final Companion Companion;
        private static final long DEFAULT_DB_CACHE_WINDOW;
        public static final long DEFAULT_DB_DELAY_SEND = 300000;
        private static final int DEFAULT_DB_EXPIRE_MP = 6;
        private static final long DEFAULT_DB_EXPIRE_WINDOW;
        private static final long DEFAULT_DB_SEND_WINDOW;
        public static final long DEFAULT_DEV_TIME_OUT = 900000;
        private static final int DEFAULT_SPAN_NAME_CACHE_SIZE = 600;
        private static final long DELAY_ADDTRACE_LIST = 500;
        private static final int INVALID_VALUE = 0;
        private static final String KEY_DB_CACHE_WINDOW = "key_db_cache_window";
        private static final String KEY_DB_DELAY_SEND = "key_db_delay_send";
        private static final String KEY_DB_EXPIRE_WINDOW = "key_db_expire_window";
        private static final String KEY_DB_SEND_WINDOW = "key_db_send_window";
        private static final String KEY_DELAY_ADDTRACE_LIST = "key_delay_addtrace_list";
        private static final String KEY_MAX_PENDING_RECORDS_L1 = "key_max_pending_records_l1";
        private static final String KEY_MAX_PENDING_RECORDS_L2 = "key_max_pending_records_l2";
        private static final String KEY_SPAN_NAME_CACHE_SIZE = "key_span_name_cache_size";
        private static final int MAX_PENDING_RECORDS_L1 = 1000;
        private static final int MAX_PENDING_RECORDS_L2 = 50;
        private static final int MAX_SPAN_NAME_CACHE_SIZE = 1000;
        private static final int MIN_SPAN_NAME_CACHE_SIZE = 50;
        private final long dbCacheWindow;
        private final long dbDelaySend;
        private final long dbExpireWindow;
        private final long dbSendWindow;
        private final long delayAddTraceList;
        private final int maxPendingRecordsL1;
        private final int maxPendingRecordsL2;
        private final int spanNameCacheSize;

        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final long getDBCacheWindow(boolean z) {
                Integer num = 0;
                num = num.intValue() <= 0 ? null : 0;
                if (num != null) {
                    return ((long) num.intValue()) * 60000;
                }
                if (z) {
                    return 120000L;
                }
                return ConstValuesKt.HOUR;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final long getDBExpireWindow(Long l, boolean z) {
                return (l != null ? l.longValue() : getDBCacheWindow(z)) * ((long) 6);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final long getDBSendWindow(Long l, boolean z) {
                return l != null ? l.longValue() : getDBCacheWindow(z);
            }

            public static /* synthetic */ void getDEFAULT_DB_CACHE_WINDOW$utrace_lib_release$annotations() {
            }

            public static /* synthetic */ void getDEFAULT_DB_DELAY_SEND$utrace_lib_release$annotations() {
            }

            public static /* synthetic */ void getDEFAULT_DB_EXPIRE_WINDOW$utrace_lib_release$annotations() {
            }

            public final TraceCacheMetrics fromJsonString$utrace_lib_release(String str) {
                Object objA;
                String str2 = str;
                Intrinsics.checkNotNullParameter(str2, "str");
                if (StringsKt.isBlank(str2)) {
                    str2 = null;
                }
                if (str2 != null) {
                    Companion companion = TraceCacheMetrics.Companion;
                    try {
                        objA = new JSONObject(str2);
                    } catch (Throwable th) {
                        objA = b.a(th);
                    }
                    if (objA instanceof Result.Failure) {
                        objA = null;
                    }
                    JSONObject jSONObject = (JSONObject) objA;
                    if (jSONObject != null) {
                        int iOptInt = jSONObject.optInt(TraceCacheMetrics.KEY_MAX_PENDING_RECORDS_L1, 0);
                        Integer numValueOf = Integer.valueOf(iOptInt);
                        if (iOptInt <= 0) {
                            numValueOf = null;
                        }
                        int iIntValue = numValueOf != null ? numValueOf.intValue() : 1000;
                        int iOptInt2 = jSONObject.optInt(TraceCacheMetrics.KEY_MAX_PENDING_RECORDS_L2, 0);
                        Integer numValueOf2 = Integer.valueOf(iOptInt2);
                        if (iOptInt2 <= 0) {
                            numValueOf2 = null;
                        }
                        int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : 50;
                        long jOptLong = jSONObject.optLong(TraceCacheMetrics.KEY_DELAY_ADDTRACE_LIST, 0L);
                        Long lValueOf = Long.valueOf(jOptLong);
                        if (jOptLong <= 0) {
                            lValueOf = null;
                        }
                        long jLongValue = lValueOf != null ? lValueOf.longValue() : TraceCacheMetrics.DELAY_ADDTRACE_LIST;
                        int iIntValue3 = TraceCacheMetrics.DEFAULT_SPAN_NAME_CACHE_SIZE;
                        int iOptInt3 = jSONObject.optInt(TraceCacheMetrics.KEY_SPAN_NAME_CACHE_SIZE, TraceCacheMetrics.DEFAULT_SPAN_NAME_CACHE_SIZE);
                        Integer numValueOf3 = Integer.valueOf(iOptInt3);
                        if (50 > iOptInt3 || iOptInt3 >= 1001) {
                            numValueOf3 = null;
                        }
                        if (numValueOf3 != null) {
                            iIntValue3 = numValueOf3.intValue();
                        }
                        int i = iIntValue3;
                        long jOptLong2 = jSONObject.optLong(TraceCacheMetrics.KEY_DB_CACHE_WINDOW, 0L);
                        Long lValueOf2 = Long.valueOf(jOptLong2);
                        if (jOptLong2 < 60000) {
                            lValueOf2 = null;
                        }
                        long jLongValue2 = lValueOf2 != null ? lValueOf2.longValue() : TraceCacheMetrics.Companion.getDEFAULT_DB_CACHE_WINDOW$utrace_lib_release();
                        long jOptLong3 = jSONObject.optLong(TraceCacheMetrics.KEY_DB_SEND_WINDOW, 0L);
                        Long lValueOf3 = Long.valueOf(jOptLong3);
                        if (jOptLong3 < 60000) {
                            lValueOf3 = null;
                        }
                        long jLongValue3 = lValueOf3 != null ? lValueOf3.longValue() : TraceCacheMetrics.Companion.getDEFAULT_DB_SEND_WINDOW();
                        long jOptLong4 = jSONObject.optLong(TraceCacheMetrics.KEY_DB_EXPIRE_WINDOW, 0L);
                        Long lValueOf4 = Long.valueOf(jOptLong4);
                        if (jOptLong4 < 60000) {
                            lValueOf4 = null;
                        }
                        long jLongValue4 = lValueOf4 != null ? lValueOf4.longValue() : TraceCacheMetrics.Companion.getDEFAULT_DB_EXPIRE_WINDOW$utrace_lib_release();
                        long j = jLongValue;
                        long jLongValue5 = TraceCacheMetrics.DEFAULT_DB_DELAY_SEND;
                        long jOptLong5 = jSONObject.optLong(TraceCacheMetrics.KEY_DB_DELAY_SEND, TraceCacheMetrics.DEFAULT_DB_DELAY_SEND);
                        Long lValueOf5 = Long.valueOf(jOptLong5);
                        if (jOptLong5 <= 0) {
                            lValueOf5 = null;
                        }
                        if (lValueOf5 != null) {
                            jLongValue5 = lValueOf5.longValue();
                        }
                        return new TraceCacheMetrics(iIntValue, iIntValue2, j, i, jLongValue2, jLongValue3, jLongValue4, jLongValue5);
                    }
                }
                return new TraceCacheMetrics(0, 0, 0L, 0, 0L, 0L, 0L, 0L, 255, null);
            }

            public final long getDEFAULT_DB_CACHE_WINDOW$utrace_lib_release() {
                return TraceCacheMetrics.DEFAULT_DB_CACHE_WINDOW;
            }

            public final long getDEFAULT_DB_EXPIRE_WINDOW$utrace_lib_release() {
                return TraceCacheMetrics.DEFAULT_DB_EXPIRE_WINDOW;
            }

            public final long getDEFAULT_DB_SEND_WINDOW() {
                return TraceCacheMetrics.DEFAULT_DB_SEND_WINDOW;
            }

            private Companion() {
            }
        }

        static {
            Companion companion = new Companion(null);
            Companion = companion;
            long dBCacheWindow = companion.getDBCacheWindow(false);
            DEFAULT_DB_CACHE_WINDOW = dBCacheWindow;
            DEFAULT_DB_SEND_WINDOW = companion.getDBSendWindow(Long.valueOf(dBCacheWindow), false);
            DEFAULT_DB_EXPIRE_WINDOW = companion.getDBExpireWindow(Long.valueOf(dBCacheWindow), false);
        }

        public TraceCacheMetrics() {
            this(0, 0, 0L, 0, 0L, 0L, 0L, 0L, 255, null);
        }

        public static /* synthetic */ TraceCacheMetrics copy$default(TraceCacheMetrics traceCacheMetrics, int i, int i2, long j, int i3, long j2, long j3, long j4, long j5, int i4, Object obj) {
            return traceCacheMetrics.copy((i4 & 1) != 0 ? traceCacheMetrics.maxPendingRecordsL1 : i, (i4 & 2) != 0 ? traceCacheMetrics.maxPendingRecordsL2 : i2, (i4 & 4) != 0 ? traceCacheMetrics.delayAddTraceList : j, (i4 & 8) != 0 ? traceCacheMetrics.spanNameCacheSize : i3, (i4 & 16) != 0 ? traceCacheMetrics.dbCacheWindow : j2, (i4 & 32) != 0 ? traceCacheMetrics.dbSendWindow : j3, (i4 & 64) != 0 ? traceCacheMetrics.dbExpireWindow : j4, (i4 & 128) != 0 ? traceCacheMetrics.dbDelaySend : j5);
        }

        public static /* synthetic */ void getDelayAddTraceList$annotations() {
        }

        public static /* synthetic */ void getMaxPendingRecordsL1$annotations() {
        }

        public static /* synthetic */ void getMaxPendingRecordsL2$annotations() {
        }

        public final int component1() {
            return this.maxPendingRecordsL1;
        }

        public final int component2() {
            return this.maxPendingRecordsL2;
        }

        public final long component3() {
            return this.delayAddTraceList;
        }

        public final int component4() {
            return this.spanNameCacheSize;
        }

        public final long component5() {
            return this.dbCacheWindow;
        }

        public final long component6() {
            return this.dbSendWindow;
        }

        public final long component7() {
            return this.dbExpireWindow;
        }

        public final long component8() {
            return this.dbDelaySend;
        }

        public final TraceCacheMetrics copy(int i, int i2, long j, int i3, long j2, long j3, long j4, long j5) {
            return new TraceCacheMetrics(i, i2, j, i3, j2, j3, j4, j5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TraceCacheMetrics)) {
                return false;
            }
            TraceCacheMetrics traceCacheMetrics = (TraceCacheMetrics) obj;
            return this.maxPendingRecordsL1 == traceCacheMetrics.maxPendingRecordsL1 && this.maxPendingRecordsL2 == traceCacheMetrics.maxPendingRecordsL2 && this.delayAddTraceList == traceCacheMetrics.delayAddTraceList && this.spanNameCacheSize == traceCacheMetrics.spanNameCacheSize && this.dbCacheWindow == traceCacheMetrics.dbCacheWindow && this.dbSendWindow == traceCacheMetrics.dbSendWindow && this.dbExpireWindow == traceCacheMetrics.dbExpireWindow && this.dbDelaySend == traceCacheMetrics.dbDelaySend;
        }

        public final long getDbCacheWindow() {
            return this.dbCacheWindow;
        }

        public final long getDbDelaySend() {
            return this.dbDelaySend;
        }

        public final long getDbExpireWindow() {
            return this.dbExpireWindow;
        }

        public final long getDbSendWindow() {
            return this.dbSendWindow;
        }

        public final long getDelayAddTraceList() {
            return this.delayAddTraceList;
        }

        public final int getMaxPendingRecordsL1() {
            return this.maxPendingRecordsL1;
        }

        public final int getMaxPendingRecordsL2() {
            return this.maxPendingRecordsL2;
        }

        public final int getSpanNameCacheSize() {
            return this.spanNameCacheSize;
        }

        public int hashCode() {
            return Long.hashCode(this.dbDelaySend) + AbstractC0517rj.c(this.dbExpireWindow, AbstractC0517rj.c(this.dbSendWindow, AbstractC0517rj.c(this.dbCacheWindow, a.c(this.spanNameCacheSize, AbstractC0517rj.c(this.delayAddTraceList, a.c(this.maxPendingRecordsL2, Integer.hashCode(this.maxPendingRecordsL1) * 31, 31), 31), 31), 31), 31), 31);
        }

        public final TraceCacheMetrics overrideDBCacheWindow(Long l, boolean z) {
            long jLongValue = l != null ? l.longValue() : Companion.getDBCacheWindow(z);
            Companion companion = Companion;
            return copy$default(this, 0, 0, 0L, 0, jLongValue, companion.getDBSendWindow(Long.valueOf(jLongValue), z), companion.getDBExpireWindow(Long.valueOf(jLongValue), z), 0L, 143, null);
        }

        public final String toJsonString$utrace_lib_release() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(KEY_MAX_PENDING_RECORDS_L1, this.maxPendingRecordsL1);
            jSONObject.put(KEY_MAX_PENDING_RECORDS_L2, this.maxPendingRecordsL2);
            jSONObject.put(KEY_DELAY_ADDTRACE_LIST, this.delayAddTraceList);
            jSONObject.put(KEY_SPAN_NAME_CACHE_SIZE, this.spanNameCacheSize);
            jSONObject.put(KEY_DB_CACHE_WINDOW, this.dbCacheWindow);
            jSONObject.put(KEY_DB_SEND_WINDOW, this.dbSendWindow);
            jSONObject.put(KEY_DB_EXPIRE_WINDOW, this.dbExpireWindow);
            jSONObject.put(KEY_DB_DELAY_SEND, this.dbDelaySend);
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "JSONObject().also {\n    …end)\n        }.toString()");
            return string;
        }

        public String toString() {
            return "TraceCacheMetrics(maxPendingRecordsL1=" + this.maxPendingRecordsL1 + ", maxPendingRecordsL2=" + this.maxPendingRecordsL2 + ", delayAddTraceList=" + this.delayAddTraceList + ", spanNameCacheSize=" + this.spanNameCacheSize + ", dbCacheWindow=" + this.dbCacheWindow + ", dbSendWindow=" + this.dbSendWindow + ", dbExpireWindow=" + this.dbExpireWindow + ", dbDelaySend=" + this.dbDelaySend + ')';
        }

        public TraceCacheMetrics(int i, int i2, long j, int i3, long j2, long j3, long j4, long j5) {
            this.maxPendingRecordsL1 = i;
            this.maxPendingRecordsL2 = i2;
            this.delayAddTraceList = j;
            this.spanNameCacheSize = i3;
            this.dbCacheWindow = j2;
            this.dbSendWindow = j3;
            this.dbExpireWindow = j4;
            this.dbDelaySend = j5;
        }

        public /* synthetic */ TraceCacheMetrics(int i, int i2, long j, int i3, long j2, long j3, long j4, long j5, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this((i4 & 1) != 0 ? 1000 : i, (i4 & 2) != 0 ? 50 : i2, (i4 & 4) != 0 ? DELAY_ADDTRACE_LIST : j, (i4 & 8) != 0 ? DEFAULT_SPAN_NAME_CACHE_SIZE : i3, (i4 & 16) != 0 ? DEFAULT_DB_CACHE_WINDOW : j2, (i4 & 32) != 0 ? DEFAULT_DB_SEND_WINDOW : j3, (i4 & 64) != 0 ? DEFAULT_DB_EXPIRE_WINDOW : j4, (i4 & 128) != 0 ? 300000L : j5);
        }
    }

    public static final class TraceLogCtrl {
        private static final boolean CODE_USE_DEFAULT = true;
        public static final Companion Companion = new Companion(null);
        private static final boolean INTENT_USE_DEFAULT = false;
        private static final String KEY_CODE_USE_INFO = "key_code_use_info";
        private static final String KEY_INTENT_USE_INFO = "key_intent_use_info";
        private final boolean codeUseInfo;
        private final boolean intentUseInfo;

        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final TraceLogCtrl fromJsonString$utrace_lib_release(String str) {
                Object objA;
                Intrinsics.checkNotNullParameter(str, "str");
                DefaultConstructorMarker defaultConstructorMarker = null;
                if (StringsKt.isBlank(str)) {
                    str = null;
                }
                boolean z = false;
                if (str != null) {
                    try {
                        objA = new JSONObject(str);
                    } catch (Throwable th) {
                        objA = b.a(th);
                    }
                    if (objA instanceof Result.Failure) {
                        objA = null;
                    }
                    JSONObject jSONObject = (JSONObject) objA;
                    if (jSONObject != null) {
                        return new TraceLogCtrl(jSONObject.optBoolean(TraceLogCtrl.KEY_INTENT_USE_INFO, false), jSONObject.optBoolean(TraceLogCtrl.KEY_CODE_USE_INFO, true));
                    }
                }
                return new TraceLogCtrl(z, z, 3, defaultConstructorMarker);
            }

            private Companion() {
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public TraceLogCtrl() {
            boolean z = false;
            this(z, z, 3, null);
        }

        public static /* synthetic */ TraceLogCtrl copy$default(TraceLogCtrl traceLogCtrl, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = traceLogCtrl.intentUseInfo;
            }
            if ((i & 2) != 0) {
                z2 = traceLogCtrl.codeUseInfo;
            }
            return traceLogCtrl.copy(z, z2);
        }

        public final boolean component1() {
            return this.intentUseInfo;
        }

        public final boolean component2() {
            return this.codeUseInfo;
        }

        public final TraceLogCtrl copy(boolean z, boolean z2) {
            return new TraceLogCtrl(z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TraceLogCtrl)) {
                return false;
            }
            TraceLogCtrl traceLogCtrl = (TraceLogCtrl) obj;
            return this.intentUseInfo == traceLogCtrl.intentUseInfo && this.codeUseInfo == traceLogCtrl.codeUseInfo;
        }

        public final boolean getCodeUseInfo() {
            return this.codeUseInfo;
        }

        public final boolean getIntentUseInfo() {
            return this.intentUseInfo;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2 */
        public int hashCode() {
            boolean z = this.intentUseInfo;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            int i = r0 * 31;
            boolean z2 = this.codeUseInfo;
            return i + (z2 ? 1 : z2);
        }

        public final String toJsonString$utrace_lib_release() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(KEY_INTENT_USE_INFO, this.intentUseInfo);
            jSONObject.put(KEY_CODE_USE_INFO, this.codeUseInfo);
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "JSONObject().also {\n    …nfo)\n        }.toString()");
            return string;
        }

        public String toString() {
            return "TraceLogCtrl(intentUseInfo=" + this.intentUseInfo + ", codeUseInfo=" + this.codeUseInfo + ')';
        }

        public TraceLogCtrl(boolean z, boolean z2) {
            this.intentUseInfo = z;
            this.codeUseInfo = z2;
        }

        public /* synthetic */ TraceLogCtrl(boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? true : z2);
        }
    }

    static {
        Companion companion = new Companion(null);
        Companion = companion;
        DEFAULT_OVERFLOW = new FlowCtrl(1000L, LongCompanionObject.MAX_VALUE);
        DEFAULT_BIND_WINDOW = companion.bindWindow(false);
        DEFAULT_EXPIRE_WINDOW = ((long) (Build.VERSION.SDK_INT >= 35 ? 12 : 1)) * ConstValuesKt.HOUR;
    }

    public SdkConfigData() {
        this(false, null, null, false, null, null, null, 0L, 0L, 511, null);
    }

    public static /* synthetic */ SdkConfigData copy$default(SdkConfigData sdkConfigData, boolean z, FlowCtrl flowCtrl, String str, boolean z2, TraceCacheMetrics traceCacheMetrics, TraceLogCtrl traceLogCtrl, HLogCtrl hLogCtrl, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = sdkConfigData.isEnabled;
        }
        if ((i & 2) != 0) {
            flowCtrl = sdkConfigData.overflow;
        }
        if ((i & 4) != 0) {
            str = sdkConfigData.overflowPt;
        }
        if ((i & 8) != 0) {
            z2 = sdkConfigData.logsDebuggable;
        }
        if ((i & 16) != 0) {
            traceCacheMetrics = sdkConfigData.traceCacheMetrics;
        }
        if ((i & 32) != 0) {
            traceLogCtrl = sdkConfigData.traceLogCtrl;
        }
        if ((i & 64) != 0) {
            hLogCtrl = sdkConfigData.hLogCtrl;
        }
        if ((i & 128) != 0) {
            j = sdkConfigData.bindWindow;
        }
        if ((i & 256) != 0) {
            j2 = sdkConfigData.expireTime;
        }
        long j3 = j2;
        long j4 = j;
        TraceLogCtrl traceLogCtrl2 = traceLogCtrl;
        HLogCtrl hLogCtrl2 = hLogCtrl;
        TraceCacheMetrics traceCacheMetrics2 = traceCacheMetrics;
        String str2 = str;
        return sdkConfigData.copy(z, flowCtrl, str2, z2, traceCacheMetrics2, traceLogCtrl2, hLogCtrl2, j4, j3);
    }

    public static /* synthetic */ void getBindWindow$annotations() {
    }

    public static /* synthetic */ void getOverflow$annotations() {
    }

    public final boolean component1() {
        return this.isEnabled;
    }

    public final FlowCtrl component2() {
        return this.overflow;
    }

    public final String component3() {
        return this.overflowPt;
    }

    public final boolean component4() {
        return this.logsDebuggable;
    }

    public final TraceCacheMetrics component5() {
        return this.traceCacheMetrics;
    }

    public final TraceLogCtrl component6() {
        return this.traceLogCtrl;
    }

    public final HLogCtrl component7() {
        return this.hLogCtrl;
    }

    public final long component8() {
        return this.bindWindow;
    }

    public final long component9() {
        return this.expireTime;
    }

    public final SdkConfigData copy(boolean z, FlowCtrl overflow, String overflowPt, boolean z2, TraceCacheMetrics traceCacheMetrics, TraceLogCtrl traceLogCtrl, HLogCtrl hLogCtrl, long j, long j2) {
        Intrinsics.checkNotNullParameter(overflow, "overflow");
        Intrinsics.checkNotNullParameter(overflowPt, "overflowPt");
        Intrinsics.checkNotNullParameter(traceCacheMetrics, "traceCacheMetrics");
        Intrinsics.checkNotNullParameter(traceLogCtrl, "traceLogCtrl");
        return new SdkConfigData(z, overflow, overflowPt, z2, traceCacheMetrics, traceLogCtrl, hLogCtrl, j, j2);
    }

    public final boolean diverse(SdkConfigData rhs) {
        Intrinsics.checkNotNullParameter(rhs, "rhs");
        if (this.isEnabled != rhs.isEnabled || this.logsDebuggable != rhs.logsDebuggable) {
            return true;
        }
        HLogCtrl hLogCtrl = this.hLogCtrl;
        Boolean boolValueOf = hLogCtrl != null ? Boolean.valueOf(hLogCtrl.getLogEnabledV2()) : null;
        HLogCtrl hLogCtrl2 = rhs.hLogCtrl;
        if (!Intrinsics.areEqual(boolValueOf, hLogCtrl2 != null ? Boolean.valueOf(hLogCtrl2.getLogEnabledV2()) : null)) {
            return true;
        }
        HLogCtrl hLogCtrl3 = this.hLogCtrl;
        Integer numValueOf = hLogCtrl3 != null ? Integer.valueOf(hLogCtrl3.getExpireDaysV2()) : null;
        HLogCtrl hLogCtrl4 = rhs.hLogCtrl;
        return (Intrinsics.areEqual(numValueOf, hLogCtrl4 != null ? Integer.valueOf(hLogCtrl4.getExpireDaysV2()) : null) && Intrinsics.areEqual(this.traceCacheMetrics, rhs.traceCacheMetrics)) ? false : true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SdkConfigData)) {
            return false;
        }
        SdkConfigData sdkConfigData = (SdkConfigData) obj;
        return this.isEnabled == sdkConfigData.isEnabled && Intrinsics.areEqual(this.overflow, sdkConfigData.overflow) && Intrinsics.areEqual(this.overflowPt, sdkConfigData.overflowPt) && this.logsDebuggable == sdkConfigData.logsDebuggable && Intrinsics.areEqual(this.traceCacheMetrics, sdkConfigData.traceCacheMetrics) && Intrinsics.areEqual(this.traceLogCtrl, sdkConfigData.traceLogCtrl) && Intrinsics.areEqual(this.hLogCtrl, sdkConfigData.hLogCtrl) && this.bindWindow == sdkConfigData.bindWindow && this.expireTime == sdkConfigData.expireTime;
    }

    public final long getBindWindow() {
        return this.bindWindow;
    }

    public final long getExpireTime() {
        return this.expireTime;
    }

    public final Map<String, FlowCtrl> getFlowCtrlPt() {
        return this.flowCtrlPt;
    }

    public final HLogCtrl getHLogCtrl() {
        return this.hLogCtrl;
    }

    public final boolean getLogsDebuggable() {
        return this.logsDebuggable;
    }

    public final FlowCtrl getOverflow() {
        return this.overflow;
    }

    public final String getOverflowPt() {
        return this.overflowPt;
    }

    public final TraceCacheMetrics getTraceCacheMetrics() {
        return this.traceCacheMetrics;
    }

    public final TraceLogCtrl getTraceLogCtrl() {
        return this.traceLogCtrl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v11 */
    public int hashCode() {
        boolean z = this.isEnabled;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int iB = AbstractC0517rj.b((this.overflow.hashCode() + (r0 * 31)) * 31, 31, this.overflowPt);
        boolean z2 = this.logsDebuggable;
        int iHashCode = (this.traceLogCtrl.hashCode() + ((this.traceCacheMetrics.hashCode() + ((iB + (z2 ? 1 : z2)) * 31)) * 31)) * 31;
        HLogCtrl hLogCtrl = this.hLogCtrl;
        return Long.hashCode(this.expireTime) + AbstractC0517rj.c(this.bindWindow, (iHashCode + (hLogCtrl == null ? 0 : hLogCtrl.hashCode())) * 31, 31);
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    public final boolean isExpired() {
        return Companion.now() > this.expireTime;
    }

    public final String toJSONString() throws JSONException {
        String jsonString;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_enabled", this.isEnabled);
        jSONObject.put(KEY_OVERFLOW_MAX, this.overflow.getMaxFlow());
        jSONObject.put(KEY_OVERFLOW_WINDOW, this.overflow.getWindow());
        jSONObject.put(KEY_OVERFLOW_PT, this.overflowPt);
        jSONObject.put(KEY_LOGS_DEBUGGABLE, this.logsDebuggable);
        jSONObject.put(KEY_TRACE_CACHE_METRICS, this.traceCacheMetrics.toJsonString$utrace_lib_release());
        jSONObject.put(KEY_TRACE_LOG_CTRL, this.traceLogCtrl.toJsonString$utrace_lib_release());
        HLogCtrl hLogCtrl = this.hLogCtrl;
        if (hLogCtrl != null && (jsonString = hLogCtrl.toJsonString()) != null) {
            jSONObject.put(KEY_HLOG_CTRL, jsonString);
        }
        jSONObject.put(KEY_BIND_WINDOW, this.bindWindow);
        jSONObject.put(KEY_EXPIRE_TIME, this.expireTime);
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "JSONObject().also {\n    …ime)\n        }.toString()");
        return string;
    }

    public String toString() {
        return "SdkConfigData(isEnabled=" + this.isEnabled + ", overflow=" + this.overflow + ", overflowPt=" + this.overflowPt + ", logsDebuggable=" + this.logsDebuggable + ", traceCacheMetrics=" + this.traceCacheMetrics + ", traceLogCtrl=" + this.traceLogCtrl + ", hLogCtrl=" + this.hLogCtrl + ", bindWindow=" + this.bindWindow + ", expireTime=" + this.expireTime + ')';
    }

    public final void writeToBundle(Bundle bundle) {
        String jsonString;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        bundle.putBoolean("is_enabled", this.isEnabled);
        bundle.putLong(KEY_OVERFLOW_MAX, this.overflow.getMaxFlow());
        bundle.putLong(KEY_OVERFLOW_WINDOW, this.overflow.getWindow());
        bundle.putString(KEY_OVERFLOW_PT, this.overflowPt);
        bundle.putBoolean(KEY_LOGS_DEBUGGABLE, this.logsDebuggable);
        bundle.putString(KEY_TRACE_CACHE_METRICS, this.traceCacheMetrics.toJsonString$utrace_lib_release());
        bundle.putString(KEY_TRACE_LOG_CTRL, this.traceLogCtrl.toJsonString$utrace_lib_release());
        HLogCtrl hLogCtrl = this.hLogCtrl;
        if (hLogCtrl != null && (jsonString = hLogCtrl.toJsonString()) != null) {
            bundle.putString(KEY_HLOG_CTRL, jsonString);
        }
        bundle.putLong(KEY_BIND_WINDOW, this.bindWindow);
        bundle.putLong(KEY_EXPIRE_TIME, this.expireTime);
    }

    public SdkConfigData(boolean z, FlowCtrl overflow, String overflowPt, boolean z2, TraceCacheMetrics traceCacheMetrics, TraceLogCtrl traceLogCtrl, HLogCtrl hLogCtrl, long j, long j2) {
        Intrinsics.checkNotNullParameter(overflow, "overflow");
        Intrinsics.checkNotNullParameter(overflowPt, "overflowPt");
        Intrinsics.checkNotNullParameter(traceCacheMetrics, "traceCacheMetrics");
        Intrinsics.checkNotNullParameter(traceLogCtrl, "traceLogCtrl");
        this.isEnabled = z;
        this.overflow = overflow;
        this.overflowPt = overflowPt;
        this.logsDebuggable = z2;
        this.traceCacheMetrics = traceCacheMetrics;
        this.traceLogCtrl = traceLogCtrl;
        this.hLogCtrl = hLogCtrl;
        this.bindWindow = j;
        this.expireTime = j2;
        this.flowCtrlPt = Companion.parseOverflowPt$utrace_lib_release(overflowPt);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SdkConfigData(boolean z, FlowCtrl flowCtrl, String str, boolean z2, TraceCacheMetrics traceCacheMetrics, TraceLogCtrl traceLogCtrl, HLogCtrl hLogCtrl, long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z3 = false;
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? DEFAULT_OVERFLOW : flowCtrl, (i & 4) != 0 ? SdkConfigConst.EMPTY_JSON_ARRAY : str, (i & 8) != 0 ? Logs.INSTANCE.getDebuggable() : z2, (i & 16) != 0 ? new TraceCacheMetrics(0, 0, 0L, 0, 0L, 0L, 0L, 0L, 255, null) : traceCacheMetrics, (i & 32) != 0 ? new TraceLogCtrl(z3, z3, 3, null) : traceLogCtrl, (i & 64) != 0 ? null : hLogCtrl, (i & 128) != 0 ? DEFAULT_BIND_WINDOW : j, (i & 256) != 0 ? Companion.expireTime$default(Companion, null, 1, null) : j2);
    }
}

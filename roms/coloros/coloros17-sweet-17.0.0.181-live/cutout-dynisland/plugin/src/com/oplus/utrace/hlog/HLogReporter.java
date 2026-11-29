package com.oplus.utrace.hlog;

import android.content.Context;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.utrace.lib.HLogConst;
import com.oplus.utrace.utils.DcsCommon;
import com.oplus.utrace.utils.DcsWrapper;
import com.oplus.utrace.utils.Logs;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class HLogReporter implements IHLogReporter {
    public static final Companion Companion = new Companion(null);
    private static final String TIMESTAMP_FORMAT = "yyyyMMdd HHmmss.SSS";
    private Object pushData;
    private long traceId;
    private String targetPkg = "";
    private List<LogFileInfo> logFiles = EmptyList.b;
    private final Map<String, Object> extras = new LinkedHashMap();

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String getPackageName() {
            return DcsWrapper.INSTANCE.getPackageName$utrace_sdk_log_logRelease();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String getVersionName() {
            return DcsWrapper.INSTANCE.getVersionName$utrace_sdk_log_logRelease();
        }

        public final void init$utrace_sdk_log_logRelease(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            DcsWrapper.INSTANCE.init(context);
        }

        private Companion() {
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class LogFileInfo {
        private final String name;
        private final long size;

        public LogFileInfo(String name, long j) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
            this.size = j;
        }

        public static /* synthetic */ LogFileInfo copy$default(LogFileInfo logFileInfo, String str, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                str = logFileInfo.name;
            }
            if ((i & 2) != 0) {
                j = logFileInfo.size;
            }
            return logFileInfo.copy(str, j);
        }

        public final String component1() {
            return this.name;
        }

        public final long component2() {
            return this.size;
        }

        public final LogFileInfo copy(String name, long j) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new LogFileInfo(name, j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LogFileInfo)) {
                return false;
            }
            LogFileInfo logFileInfo = (LogFileInfo) obj;
            return Intrinsics.areEqual(this.name, logFileInfo.name) && this.size == logFileInfo.size;
        }

        public final String getName() {
            return this.name;
        }

        public final long getSize() {
            return this.size;
        }

        public int hashCode() {
            return Long.hashCode(this.size) + (this.name.hashCode() * 31);
        }

        public String toString() {
            return "LogFileInfo(name=" + this.name + ", size=" + this.size + ')';
        }
    }

    public final HLogReporter mergeTo(IHLogReporter iHLogReporter) {
        HLogReporter hLogReporter = iHLogReporter instanceof HLogReporter ? (HLogReporter) iHLogReporter : null;
        if (hLogReporter == null) {
            return this;
        }
        hLogReporter.extras.putAll(this.extras);
        return hLogReporter;
    }

    @Override // com.oplus.utrace.hlog.IHLogReporter
    public void report(IHLogReporter.Codes code, String message) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(message, "message");
        reportDirect(code, false, message);
    }

    @Override // com.oplus.utrace.hlog.IHLogReporter
    public void reportDirect(IHLogReporter.Codes code, boolean z, String message) throws JSONException {
        String string;
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(message, "message");
        DcsWrapper dcsWrapper = DcsWrapper.INSTANCE;
        if (!dcsWrapper.getAvailable$utrace_sdk_log_logRelease()) {
            Logs.INSTANCE.i("UTrace.Sdk.HLogReporter", dcsWrapper.getLogPrefix$utrace_sdk_log_logRelease() + " report() DCS is not available");
            return;
        }
        if (z && !dcsWrapper.getDirectReport()) {
            Logs.INSTANCE.i("UTrace.Sdk.HLogReporter", "report() only in UMS,like time changed");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event_time", new SimpleDateFormat(TIMESTAMP_FORMAT, Locale.getDefault()).format(new Date(System.currentTimeMillis())));
        for (Map.Entry<String, Object> entry : this.extras.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        List<LogFileInfo> list = this.logFiles;
        ArrayList arrayList = new ArrayList(I6.W(list));
        for (LogFileInfo logFileInfo : list) {
            arrayList.add(kotlin.collections.a.J(new Pair("name", logFileInfo.getName()), new Pair(HLogConst.KEY_SIZE, Long.valueOf(logFileInfo.getSize()))));
        }
        JSONArray jSONArray = new JSONArray((Collection) arrayList);
        Pair pair = new Pair("code", String.valueOf(code.getValue()));
        Pair pair2 = new Pair("message", "(" + code.name() + ')' + message);
        Pair pair3 = new Pair("trace_id", String.valueOf(this.traceId));
        Pair pair4 = new Pair("target_pkg", this.targetPkg);
        Pair pair5 = new Pair("push_data", String.valueOf(this.pushData));
        Companion companion = Companion;
        Pair pair6 = new Pair("app_package", companion.getPackageName());
        Pair pair7 = new Pair("app_version_name", companion.getVersionName());
        Pair pair8 = new Pair("utrace_version_name", "2.0.48-f378a7d-20260327-022527");
        if (this.logFiles.isEmpty()) {
            string = "";
        } else {
            string = jSONArray.toString();
            Intrinsics.checkNotNullExpressionValue(string, "logFilesJson.toString()");
        }
        DcsWrapper.INSTANCE.report(DcsCommon.LOG_TAG_ULOG, DcsCommon.EVENT_ID_HLOG_REPORTER, kotlin.collections.a.K(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, new Pair("log_files", string), new Pair("extras", jSONObject.toString()), new Pair("config", HLogConfigHelper.INSTANCE.getLocalHLogCtrl$utrace_sdk_log_logRelease().toJsonString())));
    }

    @Override // com.oplus.utrace.hlog.IHLogReporter
    public /* bridge */ /* synthetic */ IHLogReporter setExtras(Pair[] pairArr) {
        return setExtras((Pair<String, ? extends Object>[]) pairArr);
    }

    @Override // com.oplus.utrace.hlog.IHLogReporter
    public /* bridge */ /* synthetic */ IHLogReporter setLogFiles(List list) {
        return setLogFiles((List<? extends File>) list);
    }

    @Override // com.oplus.utrace.hlog.IHLogReporter
    public HLogReporter setExtras(Pair<String, ? extends Object>... pairs) {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        for (Pair<String, ? extends Object> pair : pairs) {
            Object objD = pair.d();
            if (objD != null) {
                this.extras.put((String) pair.c(), objD);
            } else {
                this.extras.remove(pair.c());
            }
        }
        return this;
    }

    @Override // com.oplus.utrace.hlog.IHLogReporter
    public HLogReporter setLogFiles(List<? extends File> files) {
        Intrinsics.checkNotNullParameter(files, "files");
        ArrayList arrayList = new ArrayList(I6.W(files));
        for (File file : files) {
            String name = file.getName();
            Intrinsics.checkNotNullExpressionValue(name, "it.name");
            arrayList.add(new LogFileInfo(name, file.length()));
        }
        this.logFiles = arrayList;
        Map<String, Object> map = this.extras;
        int size = arrayList.size();
        long size2 = 0;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            size2 += ((LogFileInfo) obj).getSize();
        }
        map.put("log_files_size", Long.valueOf(size2));
        return this;
    }

    @Override // com.oplus.utrace.hlog.IHLogReporter
    public HLogReporter setPushData(long j, String targetPkg, Object obj) {
        Intrinsics.checkNotNullParameter(targetPkg, "targetPkg");
        this.traceId = j;
        this.targetPkg = targetPkg;
        this.pushData = obj;
        return this;
    }

    @Override // com.oplus.utrace.hlog.IHLogReporter
    public HLogReporter setPushData(PushData pushData) {
        Intrinsics.checkNotNullParameter(pushData, "pushData");
        return setPushData(pushData.getTraceId(), pushData.getTracePkg(), (Object) pushData);
    }
}

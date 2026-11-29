package ig;

import android.util.Log;
import com.heytap.msp.v2.result.BaseAppError;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import kotlin.text.o;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f9974a = new d();

    @Override // java.util.logging.Handler
    public final void close() {
    }

    @Override // java.util.logging.Handler
    public final void flush() {
    }

    @Override // java.util.logging.Handler
    public final void publish(LogRecord record) {
        int i9;
        int iMin;
        kotlin.jvm.internal.j.g(record, "record");
        CopyOnWriteArraySet copyOnWriteArraySet = c.f9972a;
        String loggerName = record.getLoggerName();
        kotlin.jvm.internal.j.f(loggerName, "record.loggerName");
        int iIntValue = record.getLevel().intValue();
        Level level = Level.INFO;
        if (iIntValue > level.intValue()) {
            i9 = 5;
        } else {
            i9 = record.getLevel().intValue() == level.intValue() ? 4 : 3;
        }
        String message = record.getMessage();
        kotlin.jvm.internal.j.f(message, "record.message");
        Throwable thrown = record.getThrown();
        String strV0 = (String) c.f9973b.get(loggerName);
        if (strV0 == null) {
            strV0 = o.v0(23, loggerName);
        }
        if (Log.isLoggable(strV0, i9)) {
            if (thrown != null) {
                message = message + '\n' + Log.getStackTraceString(thrown);
            }
            int length = message.length();
            int i10 = 0;
            while (i10 < length) {
                int iE0 = o.e0(message, '\n', i10, false, 4);
                if (iE0 == -1) {
                    iE0 = length;
                }
                while (true) {
                    iMin = Math.min(iE0, i10 + BaseAppError.COMMON_BUNDLE_PARAMS_ERROR);
                    String strSubstring = message.substring(i10, iMin);
                    kotlin.jvm.internal.j.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    Log.println(i9, strV0, strSubstring);
                    if (iMin >= iE0) {
                        break;
                    } else {
                        i10 = iMin;
                    }
                }
                i10 = iMin + 1;
            }
        }
    }
}

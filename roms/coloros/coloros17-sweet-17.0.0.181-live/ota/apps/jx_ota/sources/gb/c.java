package gb;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import com.oplus.drs.statistics.data.TrackEvent;
import com.oplus.drs.statistics.record.IRecorder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c implements IRecorder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f9207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f9208b;

    static {
        byte[] bArrDecode = Base64.decode("Y29tLm5lYXJtZS5zdGF0aXN0aWNzLnJvbQ==", 0);
        Charset charset = StandardCharsets.UTF_8;
        f9207a = new String(bArrDecode, charset);
        f9208b = new String(Base64.decode("Y29tLm5lYXJtZS5zdGF0aXN0aWNzLnJvbS5zZXJ2aWNlLlJlY2VpdmVyU2VydmljZQ==", 0), charset);
    }

    public static Intent a(TrackEvent trackEvent) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(f9207a, f9208b));
        for (Map.Entry<String, Object> entry : trackEvent.getTrackInfo().entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                intent.putExtra(key, (String) value);
            } else if (value instanceof Integer) {
                intent.putExtra(key, (Integer) value);
            } else if (value instanceof Long) {
                intent.putExtra(key, (Long) value);
            } else if (value instanceof Boolean) {
                intent.putExtra(key, (Boolean) value);
            }
        }
        return intent;
    }

    @Override // com.oplus.drs.statistics.record.IRecorder
    public final void addTrackEvent(Context context, String str, TrackEvent trackEvent) {
        if (trackEvent == null || context == null) {
            a.a.o("ServiceRecorder", "add Task failed: bean or context is null. context=" + context);
        } else {
            try {
                context.startService(a(trackEvent));
            } catch (Exception e3) {
                a.a.T("ServiceRecorder", "startService exception=" + e3);
            }
        }
    }
}

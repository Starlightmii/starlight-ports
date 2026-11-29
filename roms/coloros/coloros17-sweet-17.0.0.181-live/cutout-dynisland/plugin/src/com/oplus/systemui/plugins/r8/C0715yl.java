package com.oplus.systemui.plugins.r8;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import com.oplus.drs.statistics.data.TrackEvent;
import com.oplus.drs.statistics.record.IRecorder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.yl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0715yl implements IRecorder {
    public static final String a;
    public static final String b;

    static {
        byte[] bArrDecode = Base64.decode("Y29tLm5lYXJtZS5zdGF0aXN0aWNzLnJvbQ==", 0);
        Charset charset = StandardCharsets.UTF_8;
        a = new String(bArrDecode, charset);
        b = new String(Base64.decode("Y29tLm5lYXJtZS5zdGF0aXN0aWNzLnJvbS5zZXJ2aWNlLlJlY2VpdmVyU2VydmljZQ==", 0), charset);
    }

    public static Intent a(TrackEvent trackEvent) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(a, b));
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
            AbstractC0594uc.f("ServiceRecorder", "add Task failed: bean or context is null. context=" + context);
        } else {
            try {
                context.startService(a(trackEvent));
            } catch (Exception e) {
                AbstractC0594uc.K("ServiceRecorder", "startService exception=" + e);
            }
        }
    }
}

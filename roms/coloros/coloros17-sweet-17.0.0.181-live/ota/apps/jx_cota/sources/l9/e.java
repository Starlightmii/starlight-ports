package l9;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.util.ArrayMap;
import android.util.Base64;
import android.util.Log;
import androidx.appcompat.widget.e0;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class e implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f7070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f7071b;

    static {
        byte[] bArrDecode = Base64.decode("Y29tLm5lYXJtZS5zdGF0aXN0aWNzLnJvbQ==", 0);
        Charset charset = StandardCharsets.UTF_8;
        f7070a = new String(bArrDecode, charset);
        f7071b = new String(Base64.decode("Y29tLm5lYXJtZS5zdGF0aXN0aWNzLnJvbS5zZXJ2aWNlLlJlY2VpdmVyU2VydmljZQ==", 0), charset);
    }

    public static Intent a(e0 e0Var) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(f7070a, f7071b));
        for (Map.Entry entry : new ArrayMap((ArrayMap) e0Var.f715c).entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                intent.putExtra(str, (String) value);
            } else if (value instanceof Integer) {
                intent.putExtra(str, (Integer) value);
            } else if (value instanceof Long) {
                intent.putExtra(str, (Long) value);
            } else if (value instanceof Boolean) {
                intent.putExtra(str, (Boolean) value);
            }
        }
        return intent;
    }

    @Override // l9.c
    public final void f(Context context, e0 e0Var) {
        if (context == null) {
            return;
        }
        try {
            context.startService(a(e0Var));
        } catch (Exception e10) {
            Log.w("OplusTrack-ServiceRecorder", "startService exception=" + e10);
        }
    }
}

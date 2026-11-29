package ff;

import com.customer.feedback.sdk.util.LogUtil;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8941b;
    public final String c;
    public final String d;

    public b(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f8940a = ((Long) jSONObject.get("t")).longValue();
            this.f8941b = ((Integer) jSONObject.get("l")).intValue();
            this.c = (String) jSONObject.get("n");
            this.d = (String) jSONObject.get("c");
        } catch (JSONException e3) {
            LogUtil.e("FbLogData", "exceptionInfo：" + e3);
        }
    }

    public final String a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("t", this.f8940a);
            jSONObject.put("l", this.f8941b);
            jSONObject.put("n", this.c);
            jSONObject.put("c", this.d);
        } catch (JSONException e3) {
            LogUtil.e("FbLogData", "exceptionInfo：" + e3);
        }
        return jSONObject.toString();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+8"));
        sb2.append(simpleDateFormat.format(new Date(this.f8940a)));
        sb2.append(",");
        String str = "[I]";
        switch (this.f8941b) {
            case 2:
                str = "[V]";
                break;
            case 3:
                str = "[D]";
                break;
            case 5:
                str = "[W]";
                break;
            case 6:
                str = "[E]";
                break;
            case 7:
                str = "[A]";
                break;
        }
        sb2.append(str);
        sb2.append(",");
        sb2.append(this.c);
        sb2.append(",");
        return androidx.view.e.p(sb2, this.d, ",");
    }

    public b(int i9, long j2, String str, String str2) {
        this.f8940a = j2;
        this.f8941b = i9;
        this.c = str;
        str2.replace("\r\n", "  ");
        str2.replace("\n", "  ");
        str2.replace("\r", "  ");
        this.d = str2;
    }
}

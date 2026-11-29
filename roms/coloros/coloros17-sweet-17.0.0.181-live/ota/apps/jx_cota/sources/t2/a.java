package t2;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f9361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile OkHttpClient f9362b;

    static {
        Pattern.compile("(https?|ftp|file)://[-A-Za-z0-9+&@#/%?=~_|!:,.;]+[-A-Za-z0-9+&@#/%=~_|]");
        f9361a = Pattern.compile("([a-zA-Z0-9]([a-zA-Z0-9\\-]{0,61}[a-zA-Z0-9])?\\.)+[a-zA-Z]{2,6}");
    }

    public static Response a(String str, String str2) {
        Request requestBuild = new Request.Builder().url(str).post(RequestBody.create(MediaType.parse("application/json; charset=utf-8"), str2)).build();
        if (f9362b == null) {
            synchronized (OkHttpClient.class) {
                try {
                    if (f9362b == null) {
                        f9362b = new OkHttpClient();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f9362b.newCall(requestBuild).execute();
    }

    public static String b(String str, String str2) {
        if (str == null) {
            return null;
        }
        Matcher matcher = f9361a.matcher(str);
        if (matcher.find()) {
            return a0.c.o("https://", matcher.group(), str2);
        }
        return null;
    }
}

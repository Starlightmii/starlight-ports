package v8;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f13384a = Pattern.compile("/?\\b(?:(?:25[0-5]|2[0-4]\\d|[01]?\\d?\\d)\\.){3}(?:25[0-5]|2[0-4]\\d|[01]?\\d?\\d)\\b(?::\\d{1,5})?(?:\\s*\\(port\\s+\\d{1,5}\\))?");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f13385b = Pattern.compile("\\[(?:[0-9a-fA-F:]+)](?::\\d{1,5})?");
    public static final Pattern c = Pattern.compile("https?://[\\w\\-./:%?=&#@]+", 2);
    public static final Pattern d = Pattern.compile("\\b(?:[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?\\.){2,}[a-z]{2,}\\b");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Pattern f13386e = Pattern.compile("\\b[0-9A-Fa-f]{16,}\\b");

    public static String a(Throwable th) {
        if (th == null) {
            return "none";
        }
        String message = th.getMessage();
        if (message == null || message.isEmpty()) {
            return "";
        }
        try {
            return b(d.matcher(f13384a.matcher(f13385b.matcher(c.matcher(message).replaceAll("<url>")).replaceAll("<ipv6>")).replaceAll("<ip>")).replaceAll("<host>"));
        } catch (Throwable unused) {
            return "<sanitize_failed>";
        }
    }

    public static String b(String str) {
        Matcher matcher = f13386e.matcher(str);
        if (!matcher.find()) {
            return str;
        }
        StringBuffer stringBuffer = new StringBuffer(str.length());
        do {
            String strGroup = matcher.group();
            matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement(strGroup.substring(0, 4) + "***" + strGroup.substring(strGroup.length() - 4)));
        } while (matcher.find());
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    public static String c(String str) {
        if (str == null) {
            return "null";
        }
        int length = str.length();
        if (length == 0) {
            return "";
        }
        if (length <= 8) {
            return "***";
        }
        return str.substring(0, 4) + "***" + str.substring(length - 4);
    }
}

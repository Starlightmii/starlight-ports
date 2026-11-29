package com.platform.usercenter.basic.core.mvvm;

import com.google.gson.JsonSyntaxException;
import com.platform.usercenter.tools.log.UCLogUtil;
import eg.g;
import java.io.IOException;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.Collections;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import retrofit2.HttpException;
import retrofit2.k0;

/* JADX INFO: loaded from: classes2.dex */
public class ApiResponse<T> {
    private static final String NEXT_LINK = "next";
    private final T body;
    private final int code;
    private final String errorMessage;
    public final Map<String, String> links;
    private static final Pattern LINK_PATTERN = Pattern.compile("<([^>]*)>[\\s]*;[\\s]*rel=\"([a-zA-Z0-9]+)\"");
    private static final Pattern PAGE_PATTERN = Pattern.compile("\\bpage=(\\d+)");

    public ApiResponse(retrofit2.c<T> cVar, Throwable th) {
        if (th instanceof JsonSyntaxException) {
            if (th.getCause() instanceof NumberFormatException) {
                this.code = -1000;
            } else {
                this.code = -1004;
            }
        } else if (th instanceof HttpException) {
            this.code = ((HttpException) th).code();
        } else if (th instanceof SocketTimeoutException) {
            this.code = -1002;
        } else if (th instanceof ConnectException) {
            this.code = -1003;
        } else if (th instanceof UnknownHostException) {
            this.code = -1005;
        } else {
            this.code = -1001;
        }
        this.body = null;
        this.errorMessage = th.getMessage();
        this.links = Collections.emptyMap();
    }

    private String message(k0<T> k0Var) {
        g gVar = k0Var.c;
        if (gVar == null) {
            return null;
        }
        try {
            return gVar.e();
        } catch (IOException e3) {
            UCLogUtil.e(e3.getMessage(), " error while parsing response");
            return null;
        }
    }

    public T getBody() {
        return this.body;
    }

    public int getCode() {
        return this.code;
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }

    public Integer getNextPage() {
        String str = this.links.get(NEXT_LINK);
        if (str == null) {
            return null;
        }
        Matcher matcher = PAGE_PATTERN.matcher(str);
        if (matcher.find() && matcher.groupCount() == 1) {
            try {
                return Integer.valueOf(Integer.parseInt(matcher.group(1)));
            } catch (NumberFormatException unused) {
                UCLogUtil.w("cannot parse next page from %s", str);
            }
        }
        return null;
    }

    public boolean isSuccessful() {
        int i9 = this.code;
        return i9 >= 200 && i9 < 300;
    }

    public ApiResponse(retrofit2.c<T> cVar, k0<T> k0Var) {
        this.code = k0Var.f12874a.b();
        okhttp3.k0 k0Var2 = k0Var.f12874a;
        if (k0Var2.d()) {
            this.body = (T) k0Var.f12875b;
            this.errorMessage = null;
        } else {
            String strMessage = k0Var.c != null ? message(k0Var) : null;
            this.errorMessage = (strMessage == null || strMessage.trim().length() == 0) ? k0Var2.c : strMessage;
            this.body = null;
        }
        String strA = k0Var2.f12210f.a("link");
        if (strA == null) {
            this.links = Collections.emptyMap();
            return;
        }
        this.links = new k.b();
        Matcher matcher = LINK_PATTERN.matcher(strA);
        while (matcher.find()) {
            if (matcher.groupCount() == 2) {
                this.links.put(matcher.group(2), matcher.group(1));
            }
        }
    }
}

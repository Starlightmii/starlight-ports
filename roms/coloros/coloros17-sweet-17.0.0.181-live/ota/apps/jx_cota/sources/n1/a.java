package n1;

import java.io.BufferedReader;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HttpURLConnection f7217b;

    public /* synthetic */ a(HttpURLConnection httpURLConnection, int i7) {
        this.f7216a = i7;
        this.f7217b = httpURLConnection;
    }

    public final String b() {
        switch (this.f7216a) {
            case 0:
                HttpURLConnection httpURLConnection = this.f7217b;
                boolean z10 = false;
                try {
                    if (httpURLConnection.getResponseCode() / 100 == 2) {
                        z10 = true;
                    }
                } catch (IOException unused) {
                }
                if (z10) {
                    return null;
                }
                try {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Unable to fetch ");
                    sb.append(httpURLConnection.getURL());
                    sb.append(". Failed with ");
                    sb.append(httpURLConnection.getResponseCode());
                    sb.append(StringUtils.LF);
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
                    StringBuilder sb2 = new StringBuilder();
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                try {
                                    bufferedReader.close();
                                    break;
                                } catch (Exception unused2) {
                                }
                                sb.append(sb2.toString());
                                return sb.toString();
                            }
                            sb2.append(line);
                            sb2.append('\n');
                        } catch (Throwable th) {
                            try {
                                bufferedReader.close();
                                break;
                            } catch (Exception unused3) {
                            }
                            throw th;
                        }
                    }
                } catch (IOException e10) {
                    q1.b.c("get error failed ", e10);
                    return e10.getMessage();
                }
                break;
            default:
                HttpURLConnection httpURLConnection2 = this.f7217b;
                boolean z11 = false;
                try {
                    if (httpURLConnection2.getResponseCode() / 100 == 2) {
                        z11 = true;
                    }
                } catch (IOException unused4) {
                }
                if (z11) {
                    return null;
                }
                try {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("Unable to fetch ");
                    sb3.append(httpURLConnection2.getURL());
                    sb3.append(". Failed with ");
                    sb3.append(httpURLConnection2.getResponseCode());
                    sb3.append(StringUtils.LF);
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(httpURLConnection2.getErrorStream()));
                    StringBuilder sb4 = new StringBuilder();
                    while (true) {
                        try {
                            String line2 = bufferedReader2.readLine();
                            if (line2 == null) {
                                try {
                                    bufferedReader2.close();
                                    break;
                                } catch (Exception unused5) {
                                }
                                sb3.append(sb4.toString());
                                return sb3.toString();
                            }
                            sb4.append(line2);
                            sb4.append('\n');
                        } catch (Throwable th2) {
                            try {
                                bufferedReader2.close();
                                break;
                            } catch (Exception unused6) {
                            }
                            throw th2;
                        }
                    }
                } catch (IOException e11) {
                    u7.c.c("get error failed ", e11);
                    return e11.getMessage();
                }
                break;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.f7216a) {
            case 0:
                this.f7217b.disconnect();
                break;
            default:
                this.f7217b.disconnect();
                break;
        }
    }
}

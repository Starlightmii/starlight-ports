package ef;

import android.text.TextUtils;
import com.customer.feedback.sdk.feedbacka;
import com.customer.feedback.sdk.util.LogUtil;
import ff.d;
import java.io.File;
import java.util.concurrent.CopyOnWriteArrayList;
import p000if.e;
import sc.c;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f8753b;
    public final /* synthetic */ c c;

    public /* synthetic */ a(c cVar, String str, int i9) {
        this.f8752a = i9;
        this.f8753b = str;
        this.c = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strB;
        switch (this.f8752a) {
            case 0:
                String str = this.f8753b;
                try {
                    long length = new File(str).length();
                    if (length <= 5242880) {
                        CopyOnWriteArrayList copyOnWriteArrayList = feedbacka.f4906feedbackf;
                        LogUtil.d("FeedbackHelper", "start upload customerLog.");
                        this.c.p(hg.c.n(str, false), e.f9963e);
                    } else {
                        CopyOnWriteArrayList copyOnWriteArrayList2 = feedbacka.f4906feedbackf;
                        LogUtil.d("FeedbackHelper", String.format("customerLog %.2fM is oversize 5M,can't upload.", Float.valueOf((length / 1024) / 1024.0f)));
                    }
                    return;
                } catch (Exception e3) {
                    CopyOnWriteArrayList copyOnWriteArrayList3 = feedbacka.f4906feedbackf;
                    LogUtil.e("FeedbackHelper", "exceptionInfo:" + e3);
                    return;
                }
            default:
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    d dVar = d.d;
                    dVar.getClass();
                    synchronized (dVar) {
                        try {
                            String str2 = dVar.f8944a;
                            strB = str2 != null ? ff.c.b(str2, jCurrentTimeMillis) : "";
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    if (TextUtils.isEmpty(strB)) {
                        LogUtil.d("feedbackc.feedbackh", "file is not exists");
                        return;
                    }
                    File file = new File(strB);
                    float length2 = file.length() / 1024.0f;
                    if (file.exists() && length2 != 0.0f) {
                        LogUtil.d("feedbackc.feedbackh", "file upload size is " + length2);
                        byte[] bArrP = this.c.p(strB, this.f8753b);
                        file.delete();
                        if (bArrP == null) {
                            LogUtil.d("feedbackc.feedbackh", "buf after return  = null");
                            return;
                        } else {
                            LogUtil.d("feedbackc.feedbackh", "upload log return json = ".concat(new String(bArrP, "UTF-8")));
                            return;
                        }
                    }
                    LogUtil.d("feedbackc.feedbackh", "file is not exists or file hasn't content!");
                    return;
                } catch (Exception unused) {
                    LogUtil.e("feedbackc.feedbackh", "startUpload Exception");
                    return;
                }
        }
    }
}

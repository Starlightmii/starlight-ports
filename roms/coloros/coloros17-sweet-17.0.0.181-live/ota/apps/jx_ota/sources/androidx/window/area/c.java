package androidx.window.area;

import a2.g0;
import android.database.sqlite.SQLiteDatabase;
import android.text.Editable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.n1;
import androidx.core.view.w;
import androidx.core.view.z;
import androidx.window.extensions.core.util.function.Consumer;
import com.coui.appcompat.input.COUILockScreenPwdInputLayout;
import com.coui.appcompat.input.COUILockScreenPwdInputView;
import com.coui.appcompat.poplist.COUIPopupMenuRootView;
import com.coui.appcompat.poplist.c0;
import com.coui.appcompat.poplist.m;
import com.customer.feedback.sdk.FeedbackHelper;
import com.customer.feedback.sdk.log.CustomerLogCallback;
import com.customer.feedback.sdk.util.H5Callback;
import com.google.common.base.o;
import com.google.common.cache.u;
import com.google.firebase.encoders.EncodingException;
import com.heytap.msp.okipc.Constants;
import com.oplus.ota.R;
import com.oplus.otaui.activity.AgreementActivity;
import com.oplus.otaui.activity.AppointmentActivity;
import com.oplus.otaui.activity.fragment.FragmentBusy;
import com.oplus.otaui.questionnaire.QuestionnaireEntryActivity;
import com.platform.usercenter.network.header.HeaderConstant;
import g1.d;
import g1.i;
import j1.f;
import j1.h;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.RandomAccessFile;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.Iterator;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.channels.s;
import n7.e;
import n8.g;
import okhttp3.q;
import org.apache.commons.io.filefilter.MagicNumberFileFilter;
import p3.n;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Consumer, g0, q, j1.q, o, CustomerLogCallback, H5Callback, f, w, tg.c, w3.a, com.coui.appcompat.indicator.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2436b;

    public /* synthetic */ c(WindowAreaControllerImpl windowAreaControllerImpl, s sVar) {
        this.f2435a = 0;
        this.f2436b = windowAreaControllerImpl;
    }

    @Override // j1.f
    public void a(Object obj, float f3) {
        boolean z10 = h.x;
        h hVar = (h) this.f2436b;
        if (z10) {
            hVar.getClass();
            Log.d("COUIPressAnimatorUnit", "setProgress: " + f3);
        }
        hVar.f10295q = f3;
        hVar.f10296r = f3;
        i iVar = hVar.f10294p;
        d dVar = hVar.c;
        if (dVar != null) {
            dVar.d(iVar);
        }
    }

    @Override // androidx.window.extensions.core.util.function.Consumer
    public void accept(Object obj) {
        Integer status = (Integer) obj;
        j.f(status, "status");
        WindowAreaControllerImpl.c((WindowAreaControllerImpl) this.f2436b, status.intValue());
        throw null;
    }

    @Override // com.google.common.base.o
    public Object apply(Object obj) {
        ((u) this.f2436b).f6127b.set(obj);
        return obj;
    }

    @Override // tg.c
    public Object b(RandomAccessFile randomAccessFile) {
        return MagicNumberFileFilter.a((MagicNumberFileFilter) this.f2436b, randomAccessFile);
    }

    public void c(Editable editable) {
        COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout = (COUILockScreenPwdInputLayout) this.f2436b;
        COUILockScreenPwdInputView cOUILockScreenPwdInputView = cOUILockScreenPwdInputLayout.f3746f;
        if (cOUILockScreenPwdInputView.c) {
            if (cOUILockScreenPwdInputView.getMinInputCount() <= editable.length()) {
                cOUILockScreenPwdInputLayout.e(true);
            } else {
                cOUILockScreenPwdInputLayout.e(false);
            }
            if (editable.length() > cOUILockScreenPwdInputLayout.f3746f.getMaxCount()) {
                cOUILockScreenPwdInputLayout.f3746f.getEditText().setText(editable.subSequence(0, cOUILockScreenPwdInputLayout.f3746f.getMaxCount()));
            }
        }
        g0 g0Var = cOUILockScreenPwdInputLayout.f3748h;
        if (g0Var != null) {
            ((c) g0Var).c(editable);
        }
    }

    @Override // com.customer.feedback.sdk.util.H5Callback
    public void callback(int i9, String str, String str2) {
        FeedbackHelper.Companion.setH5Callback$lambda$2((H5Callback) this.f2436b, i9, str, str2);
    }

    public com.google.crypto.tink.shaded.protobuf.d d(Object obj) throws IOException {
        o3.b bVar = (o3.b) obj;
        o3.c cVar = (o3.c) this.f2436b;
        e9.a.i("CctTransportBackend", "Making request to: %s", bVar.f11987a);
        HttpURLConnection httpURLConnection = (HttpURLConnection) bVar.f11987a.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(cVar.f11993g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", "datatransport/3.0.0 android/");
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", HeaderConstant.HEAD_V_APPLICATION_JSON);
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = bVar.c;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    j8.c cVar2 = cVar.f11989a;
                    p3.i iVar = bVar.f11988b;
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                    n7.d dVar = (n7.d) cVar2.f10402a;
                    e eVar = new e(bufferedWriter, dVar.f11847a, dVar.f11848b, dVar.c, dVar.d);
                    eVar.a(iVar);
                    eVar.e();
                    eVar.f11850b.flush();
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Log.i("TransportRuntime.".concat("CctTransportBackend"), androidx.view.e.f(responseCode, "Status Code: "));
                    Log.i("TransportRuntime.".concat("CctTransportBackend"), "Content-Type: " + httpURLConnection.getHeaderField("Content-Type"));
                    Log.i("TransportRuntime.".concat("CctTransportBackend"), "Content-Encoding: " + httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new com.google.crypto.tink.shaded.protobuf.d(responseCode, new URL(httpURLConnection.getHeaderField(HeaderConstant.HEAD_K_302_LOCATION)), 0L);
                    }
                    if (responseCode != 200) {
                        return new com.google.crypto.tink.shaded.protobuf.d(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField("Content-Encoding")) ? new GZIPInputStream(inputStream) : inputStream;
                        try {
                            com.google.crypto.tink.shaded.protobuf.d dVar2 = new com.google.crypto.tink.shaded.protobuf.d(responseCode, null, n.a(new BufferedReader(new InputStreamReader(gZIPInputStream))).f12558a);
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return dVar2;
                        } catch (Throwable th) {
                            if (gZIPInputStream == null) {
                                throw th;
                            }
                            try {
                                gZIPInputStream.close();
                                throw th;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        if (inputStream == null) {
                            throw th3;
                        }
                        try {
                            inputStream.close();
                            throw th3;
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                            throw th3;
                        }
                    }
                } catch (Throwable th5) {
                    try {
                        gZIPOutputStream.close();
                        throw th5;
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                        throw th5;
                    }
                }
            } catch (Throwable th7) {
                if (outputStream == null) {
                    throw th7;
                }
                try {
                    outputStream.close();
                    throw th7;
                } catch (Throwable th8) {
                    th7.addSuppressed(th8);
                    throw th7;
                }
            }
        } catch (EncodingException | IOException e3) {
            Log.e("TransportRuntime.".concat("CctTransportBackend"), "Couldn't encode request, returning with 400", e3);
            return new com.google.crypto.tink.shaded.protobuf.d(400, null, 0L);
        } catch (ConnectException | UnknownHostException e10) {
            Log.e("TransportRuntime.".concat("CctTransportBackend"), "Couldn't open connection, returning with 500", e10);
            return new com.google.crypto.tink.shaded.protobuf.d(Constants.STATUS_INTER_ERROR, null, 0L);
        }
    }

    @Override // w3.a
    public Object execute() {
        switch (this.f2435a) {
            case 17:
                v3.h hVar = (v3.h) ((v3.c) this.f2436b);
                long jA = hVar.f13358b.a() - hVar.d.d;
                SQLiteDatabase sQLiteDatabaseA = hVar.a();
                sQLiteDatabaseA.beginTransaction();
                try {
                    int iDelete = sQLiteDatabaseA.delete("events", "timestamp_ms < ?", new String[]{String.valueOf(jA)});
                    sQLiteDatabaseA.setTransactionSuccessful();
                    return Integer.valueOf(iDelete);
                } finally {
                    sQLiteDatabaseA.endTransaction();
                }
            default:
                u3.i iVar = (u3.i) this.f2436b;
                Iterator it = ((Iterable) ((v3.h) iVar.f13254b).c(new z(14))).iterator();
                while (it.hasNext()) {
                    iVar.c.a((q3.b) it.next(), 1, false);
                }
                return null;
        }
    }

    @Override // androidx.core.view.w
    public n1 onApplyWindowInsets(View view, n1 n1Var) {
        Object obj = this.f2436b;
        switch (this.f2435a) {
            case 9:
                int i9 = AgreementActivity.P;
                AgreementActivity agreementActivity = (AgreementActivity) obj;
                agreementActivity.getClass();
                u.c cVarF = n1Var.f1401a.f(7);
                androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) agreementActivity.J.getLayoutParams();
                ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = cVarF.d;
                agreementActivity.J.setLayoutParams(eVar);
                break;
            case 10:
                int i10 = AppointmentActivity.m0;
                AppointmentActivity appointmentActivity = (AppointmentActivity) obj;
                appointmentActivity.getClass();
                appointmentActivity.f8204e0 = n1Var.f1401a.f(7).d;
                if (g.N0(appointmentActivity.H) && !appointmentActivity.f8205f0) {
                    appointmentActivity.y0(appointmentActivity.f8204e0);
                } else {
                    appointmentActivity.y0(0);
                }
                break;
            case 11:
                int i11 = FragmentBusy.N;
                FragmentBusy fragmentBusy = (FragmentBusy) obj;
                fragmentBusy.getClass();
                fragmentBusy.I = n1Var.f1401a.f(7).d;
                if (!g.N0(fragmentBusy.f8262a) || g.y2(fragmentBusy.f8262a)) {
                    fragmentBusy.v0(0);
                } else {
                    fragmentBusy.v0(fragmentBusy.I);
                }
                fragmentBusy.f8266g.post(new kd.j(fragmentBusy, 5));
                break;
            default:
                QuestionnaireEntryActivity questionnaireEntryActivity = (QuestionnaireEntryActivity) obj;
                if (!g.N0(questionnaireEntryActivity.J)) {
                    QuestionnaireEntryActivity questionnaireEntryActivity2 = questionnaireEntryActivity.J;
                    questionnaireEntryActivity.t0(g.E(questionnaireEntryActivity2, g.T1(questionnaireEntryActivity.getResources().getDimensionPixelSize(R.dimen.button_margin_top), questionnaireEntryActivity2)));
                } else {
                    questionnaireEntryActivity.t0(n1Var.f1401a.f(7).d);
                }
                break;
        }
        return n1Var;
    }

    @Override // j1.q
    public void r(j1.d dVar, boolean z10, float f3, float f10) {
        com.coui.appcompat.poplist.o oVar;
        c0 c0Var = (c0) this.f2436b;
        if (z10) {
            ta.d dVar2 = c0Var.f3948n;
            if (dVar2 == null || (oVar = ((COUIPopupMenuRootView) dVar2.d).G) == null) {
                return;
            }
            m.c((m) ((sc.c) oVar).f13066a, false);
            return;
        }
        if (f3 != 0.0f) {
            ta.d dVar3 = c0Var.f3948n;
            if (dVar3 != null) {
                dVar3.o();
                return;
            }
            return;
        }
        c0Var.w();
        c0Var.y();
        ta.d dVar4 = c0Var.f3948n;
        if (dVar4 != null) {
            dVar4.p();
        }
    }

    @Override // com.customer.feedback.sdk.log.CustomerLogCallback
    public void startUploadCustomerLog() {
        FeedbackHelper.Companion.setCustomerLogCallback$lambda$1((FeedbackHelper.CustomerLogCallback) this.f2436b);
    }

    public /* synthetic */ c(Object obj, int i9) {
        this.f2435a = i9;
        this.f2436b = obj;
    }
}

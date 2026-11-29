package androidx.emoji2.text;

import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.RemoteException;
import android.provider.MediaStore;
import android.util.ArrayMap;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.allawn.cryptography.core.CryptoCore;
import com.allawn.cryptography.data.source.CryptoSceneDataRepository;
import com.allawn.cryptography.entity.ExceptionResponse;
import com.allawn.cryptography.entity.SceneData;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.progressbar.COUICompProgressIndicator;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.customer.feedback.sdk.activity.FeedbackActivity;
import com.customer.feedback.sdk.feedbacka;
import com.google.android.setupcompat.ISetupCompatService;
import com.heytap.nearx.tangramconfig.bean.CheckupdateInfo;
import com.heytap.nearx.tangramconfig.bean.ConfigVersionInfo;
import com.heytap.nearx.tangramconfig.impl.EntityDBProvider;
import com.heytap.nearx.tangramconfig.impl.InnerConfigUpdateListener;
import com.heytap.usercenter.accountsdk.AccountAgentWrapper;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.ota.R;
import com.oplus.otaui.activity.AppointmentActivity;
import com.oplus.otaui.activity.ContributorsListActivity;
import com.oplus.otaui.view.MaterialLoadingView;
import com.platform.usercenter.account.ams.apis.AcInnerCallbackWrapper;
import com.platform.usercenter.account.ams.clients.AcAccountScheduler;
import com.platform.usercenter.basic.core.mvvm.protocol.BaseProtocolNoTokenHandleParse;
import com.platform.usercenter.basic.core.mvvm.protocol.BaseProtocolTokenHandleParse;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import retrofit2.k0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1566b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ k(Object obj, int i9, Object obj2, Object obj3) {
        this.f1565a = i9;
        this.f1566b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // java.lang.Runnable
    public final void run() {
        String strGuessContentTypeFromStream;
        String str;
        int bottom = 0;
        switch (this.f1565a) {
            case 0:
                m mVar = (m) this.f1566b;
                kotlin.reflect.w wVar = (kotlin.reflect.w) this.c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.d;
                mVar.getClass();
                try {
                    r rVarG = hg.k.g(mVar.f1568a);
                    if (rVarG == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    q qVar = (q) ((i) rVarG.f1554b);
                    synchronized (qVar.d) {
                        qVar.f1579f = threadPoolExecutor;
                        break;
                    }
                    ((i) rVarG.f1554b).a(new l(wVar, threadPoolExecutor));
                    return;
                } catch (Throwable th) {
                    wVar.C(th);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 1:
                ((CryptoCore) this.f1566b).lambda$getApplicationKeyPairs$3((String) this.c, (ExceptionResponse) this.d);
                return;
            case 2:
                ((COUIToolbar) this.f1566b).lambda$scheduleEditModeButtonGroupSequence$4((Runnable) this.c, (Runnable) this.d);
                return;
            case 3:
                String str2 = (String) this.c;
                Bundle bundle = (Bundle) this.d;
                com.google.android.setupcompat.internal.c cVar = (com.google.android.setupcompat.internal.c) this.f1566b;
                cVar.getClass();
                try {
                    ISetupCompatService iSetupCompatServiceA = com.google.android.setupcompat.internal.g.a(cVar.f5937a, cVar.d, TimeUnit.MILLISECONDS);
                    if (iSetupCompatServiceA != null) {
                        iSetupCompatServiceA.validateActivity(str2, bundle);
                    } else {
                        Log.w("SucServiceInvoker", "BindBack failed since service reference is null. Are the permissions valid?");
                    }
                    return;
                } catch (RemoteException | InterruptedException | TimeoutException e3) {
                    Log.e("SucServiceInvoker", "Exception occurred while " + str2 + " trying bind back to SetupWizard.", e3);
                    return;
                }
            case 4:
                EntityDBProvider.onConfigChanged$lambda$1((EntityDBProvider) this.f1566b, (String) this.c, (String) this.d);
                return;
            case 5:
                InnerConfigUpdateListener.onConfigUpdateProgress$lambda$3((InnerConfigUpdateListener) this.f1566b, (CheckupdateInfo) this.c, (ConfigVersionInfo) this.d);
                return;
            case 6:
                ((AccountAgentWrapper) this.f1566b).lambda$reqReSignin$0((Context) this.c, (String) this.d);
                return;
            case 7:
                AppointmentActivity appointmentActivity = ((com.oplus.otaui.web.js.g) this.f1566b).f8344b.f8345a;
                String str3 = n8.g.f11863a;
                n8.l.c("CommonUtil", "saveAlbum");
                a8.d dVar = (a8.d) this.d;
                byte[] bArr = (byte[]) this.c;
                if (bArr == null || bArr.length == 0) {
                    n8.l.d("CommonUtil", "Received empty image data.");
                } else {
                    try {
                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                        try {
                            strGuessContentTypeFromStream = URLConnection.guessContentTypeFromStream(byteArrayInputStream);
                            byteArrayInputStream.close();
                            dc.a.p("saveAlbum  mimeType = ", strGuessContentTypeFromStream, "CommonUtil");
                            if (strGuessContentTypeFromStream == null || !strGuessContentTypeFromStream.startsWith("image/")) {
                                n8.l.i("CommonUtil", "Could not determine MIME type, defaulting to image/jpeg.");
                                strGuessContentTypeFromStream = "image/jpeg";
                            }
                            switch (strGuessContentTypeFromStream.hashCode()) {
                                case -1487394660:
                                    bottom = !strGuessContentTypeFromStream.equals("image/jpeg") ? -1 : 3;
                                    break;
                                case -1487018032:
                                    bottom = !strGuessContentTypeFromStream.equals("image/webp") ? -1 : 1;
                                    break;
                                case -879267568:
                                    bottom = !strGuessContentTypeFromStream.equals("image/gif") ? -1 : 2;
                                    break;
                                case -879258763:
                                    if (!strGuessContentTypeFromStream.equals("image/png")) {
                                        bottom = -1;
                                    }
                                    break;
                                default:
                                    bottom = -1;
                                    break;
                            }
                            if (bottom == 0) {
                                str = "png";
                            } else if (bottom != 1) {
                                str = bottom != 2 ? "jpg" : "gif";
                            } else {
                                str = "webp";
                            }
                            String string = appointmentActivity.getString(R.string.poster_file_name);
                            StringBuilder sbU = androidx.view.e.u(string, "_");
                            sbU.append(System.currentTimeMillis());
                            sbU.append(".");
                            sbU.append(str);
                            String string2 = sbU.toString();
                            n8.l.c("CommonUtil", "saveAlbum - fileName: " + string2 + ", mimeType: " + strGuessContentTypeFromStream);
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("_display_name", string2);
                            contentValues.put("mime_type", strGuessContentTypeFromStream);
                            ContentResolver contentResolver = appointmentActivity.getContentResolver();
                            try {
                                contentValues.put("relative_path", Environment.DIRECTORY_PICTURES + "/" + string);
                                Uri uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                                if (uriInsert != null) {
                                    OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
                                    try {
                                        outputStreamOpenOutputStream.write(bArr);
                                        n8.l.c("CommonUtil", "Image saved successfully to " + string2);
                                        outputStreamOpenOutputStream.close();
                                        com.oplus.otaui.web.js.h hVar = (com.oplus.otaui.web.js.h) dVar.c;
                                        hVar.f8348f.post(new com.oplus.otaui.web.js.f(dVar));
                                        ArrayMap arrayMap = (ArrayMap) dVar.f167b;
                                        arrayMap.put("isSuccess", "true");
                                        ed.a.H(hVar.f8345a, arrayMap);
                                        return;
                                    } catch (Throwable th2) {
                                        if (outputStreamOpenOutputStream != null) {
                                            try {
                                                outputStreamOpenOutputStream.close();
                                            } catch (Throwable th3) {
                                                th2.addSuppressed(th3);
                                            }
                                            break;
                                        }
                                        throw th2;
                                    }
                                }
                                n8.l.d("CommonUtil", "Failed to create media entry for the image.");
                            } catch (Exception e10) {
                                dc.a.o(e10, new StringBuilder("Error saving image: "), "CommonUtil");
                            }
                        } catch (Throwable th4) {
                            try {
                                byteArrayInputStream.close();
                                break;
                            } catch (Throwable th5) {
                                th4.addSuppressed(th5);
                            }
                            throw th4;
                        }
                    } catch (IOException unused) {
                        strGuessContentTypeFromStream = null;
                    }
                }
                dVar.w("");
                return;
            case 8:
                byte[] bArr2 = (byte[]) this.c;
                a8.d dVar2 = (a8.d) this.d;
                com.oplus.otaui.web.js.g gVar = (com.oplus.otaui.web.js.g) this.f1566b;
                com.oplus.otaui.web.js.h hVar2 = gVar.f8344b;
                try {
                    Uri uriA2 = n8.g.a2(hVar2.f8345a, bArr2);
                    if (uriA2 != null) {
                        AppointmentActivity appointmentActivity2 = hVar2.f8346b;
                        if (appointmentActivity2 == null) {
                            n8.l.d("WebAppInterface", "Activity is not an instance of AppointmentActivity.");
                            dVar2.w("Invalid activity type.");
                        } else {
                            appointmentActivity2.runOnUiThread(new k(gVar, 9, dVar2, uriA2));
                        }
                    } else {
                        dVar2.w("");
                    }
                    return;
                } catch (Exception e11) {
                    n8.l.e("Share", "Error in share thread", e11);
                    dVar2.w("");
                    return;
                }
            case 9:
                com.oplus.otaui.web.js.h hVar3 = ((com.oplus.otaui.web.js.g) this.f1566b).f8344b;
                boolean zIsDestroyed = hVar3.f8346b.isDestroyed();
                a8.d dVar3 = (a8.d) this.c;
                if (!zIsDestroyed) {
                    AppointmentActivity appointmentActivity3 = hVar3.f8346b;
                    if (!appointmentActivity3.isFinishing()) {
                        Uri uri = (Uri) this.d;
                        appointmentActivity3.f8201a0 = uri;
                        appointmentActivity3.d0 = dVar3;
                        Intent intent = new Intent("android.intent.action.SEND");
                        String type = appointmentActivity3.getContentResolver().getType(uri);
                        if (type == null) {
                            n8.l.i("AppointmentActivity", "Could not determine MIME type for URI: " + uri);
                            type = "image/*";
                        }
                        intent.setType(type);
                        intent.putExtra("android.intent.extra.STREAM", uri);
                        intent.addFlags(1);
                        intent.setClipData(ClipData.newUri(appointmentActivity3.getContentResolver(), "Shared Image", uri));
                        try {
                            appointmentActivity3.f8203c0.a(Intent.createChooser(intent, "分享图片"));
                            return;
                        } catch (ActivityNotFoundException e12) {
                            n8.l.e("AppointmentActivity", "No activity found to handle share intent.", e12);
                            dVar3.w("");
                            appointmentActivity3.s0();
                            return;
                        }
                    }
                }
                n8.l.i("WebAppInterface", "Activity is destroyed or finishing, cannot perform share.");
                dVar3.w("Activity is no longer available.");
                return;
            case 10:
                AcAccountScheduler.requestFinishImpl$lambda$5$lambda$4((AcAccountScheduler) this.f1566b, (AcInnerCallbackWrapper) this.c, this.d);
                return;
            case 11:
                AcAccountScheduler.requestFinish$lambda$3((AcAccountScheduler) this.f1566b, (String) this.c, this.d);
                return;
            case 12:
                feedbacka.feedbacka((Context) this.f1566b, (String) this.c, (feedbacka.feedbackb) this.d);
                return;
            case 13:
                p000if.e eVar = (p000if.e) this.f1566b;
                eVar.getClass();
                ((FeedbackActivity) this.c).setStatusBarAndNav(e9.a.u(), (ArrayList) this.d, eVar.f9965b);
                return;
            case 14:
                int i9 = ContributorsListActivity.V;
                ContributorsListActivity contributorsListActivity = (ContributorsListActivity) this.f1566b;
                contributorsListActivity.getClass();
                int height = ((View) this.c).getHeight();
                bottom = contributorsListActivity.K.getVisibility() == 0 ? contributorsListActivity.K.getBottom() : 0;
                if (height <= 0 || height <= bottom) {
                    return;
                }
                View view = (View) this.d;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams instanceof androidx.constraintlayout.widget.e) {
                    androidx.constraintlayout.widget.e eVar2 = (androidx.constraintlayout.widget.e) layoutParams;
                    eVar2.guideBegin = Math.round((height - bottom) * 0.45f) + bottom;
                    eVar2.guideEnd = -1;
                    eVar2.guidePercent = -1.0f;
                    view.setLayoutParams(eVar2);
                    return;
                }
                return;
            case 15:
                COUIButton.a((COUIButton) this.f1566b, (CharSequence) this.c, (TextView.BufferType) this.d);
                return;
            case 16:
                ((CryptoSceneDataRepository) this.f1566b).lambda$addSceneData$0((String) this.c, (SceneData) this.d);
                return;
            case 17:
                int i10 = MaterialLoadingView.f8305s;
                MaterialLoadingView materialLoadingView = (MaterialLoadingView) this.f1566b;
                materialLoadingView.getClass();
                EffectiveAnimationView animationView = ((COUICompProgressIndicator) this.c).getAnimationView();
                if (animationView == null) {
                    return;
                }
                animationView.setRepeatCount(-1);
                String str4 = (String) this.d;
                animationView.setAnimation(str4);
                animationView.d();
                materialLoadingView.f8311h = str4;
                return;
            case 18:
                retrofit2.k kVar = (retrofit2.k) ((a8.d) this.f1566b).c;
                boolean zM = kVar.f12873b.m();
                retrofit2.f fVar = (retrofit2.f) this.c;
                if (zM) {
                    fVar.onFailure(kVar, new IOException("Canceled"));
                    return;
                } else {
                    fVar.onResponse(kVar, (k0) this.d);
                    return;
                }
            case 19:
                ((retrofit2.f) this.c).onFailure((retrofit2.k) ((a8.d) this.f1566b).c, (Throwable) this.d);
                return;
            case 20:
                ((BaseProtocolNoTokenHandleParse) this.f1566b).lambda$handle$0(this.c, this.d);
                return;
            default:
                ((BaseProtocolTokenHandleParse) this.f1566b).lambda$handle$0(this.c, this.d);
                return;
        }
    }
}

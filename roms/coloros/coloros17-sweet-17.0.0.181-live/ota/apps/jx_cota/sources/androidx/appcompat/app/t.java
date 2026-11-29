package androidx.appcompat.app;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.os.Looper;
import android.os.UserManager;
import android.util.Log;
import android.view.View;
import androidx.profileinstaller.ProfileInstallerInitializer;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.coui.appcompat.reddot.COUIRedDotFrameLayout;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.coui.appcompat.toolbar.ToolbarTextTransitionController;
import com.google.android.material.appbar.COUICollapsingToolbarLayout;
import com.oplus.cota.CotaApplication;
import com.oplus.cota.main.activity.GuideActivity;
import com.oplus.cota.main.receiver.MainReceiver;
import com.oplus.cota.main.service.CotaService;
import java.lang.ref.WeakReference;
import java.security.KeyStoreException;
import java.util.HashSet;
import java.util.Random;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;
import org.apache.commons.io.input.ReadAheadInputStream;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f415c;

    public /* synthetic */ t(int i7, Object obj, Object obj2) {
        this.f413a = i7;
        this.f414b = obj;
        this.f415c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Call callNewCall;
        Response responseExecute;
        float f2;
        float f10;
        Object objA = null;
        switch (this.f413a) {
            case 0:
                Runnable runnable = (Runnable) this.f415c;
                u uVar = (u) this.f414b;
                uVar.getClass();
                try {
                    runnable.run();
                    return;
                } finally {
                    uVar.a();
                }
            case 1:
                COUICheckBox.a((COUICheckBox) this.f414b, (Drawable) this.f415c);
                return;
            case 2:
                COUIToolbar.lambda$scheduleEditModeButtonGroupSequence$5((int[]) this.f414b, (androidx.emoji2.text.j) this.f415c);
                return;
            case 3:
                ToolbarTextTransitionController.lambda$startCrossFade$0((int[]) this.f414b, (Runnable) this.f415c);
                return;
            case 4:
                ((COUICollapsingToolbarLayout) this.f414b).lambda$startParallelTitleExitForEditMode$4((Runnable) this.f415c);
                return;
            case 5:
                ((COUICollapsingToolbarLayout) this.f414b).lambda$performEditModeTransition$3((CharSequence) this.f415c);
                return;
            case 6:
                int i7 = MainReceiver.f5266a;
                Context contextCreateDeviceProtectedStorageContext = (Context) this.f414b;
                if (!((UserManager) r8.n0.f(contextCreateDeviceProtectedStorageContext).f8585a).isUserUnlocked()) {
                    contextCreateDeviceProtectedStorageContext = contextCreateDeviceProtectedStorageContext.createDeviceProtectedStorageContext();
                }
                r8.a.H1(contextCreateDeviceProtectedStorageContext, (f8.h) this.f415c);
                if (((Boolean) r8.a.f8515e.a(Boolean.FALSE, "pref.sim_plugin")).booleanValue()) {
                    return;
                }
                r8.a.r1(contextCreateDeviceProtectedStorageContext);
                return;
            case 7:
                String str = (String) this.f415c;
                e2.b bVar = (e2.b) this.f414b;
                bVar.getClass();
                try {
                    HashSet hashSet = new HashSet();
                    hashSet.add(str);
                    x1.d.B(bVar.f5551c, hashSet, bVar.f5556i, -1L);
                    return;
                } catch (KeyStoreException e10) {
                    t2.b.d("CryptoCore", "checkBizCert failed to store the downloaded " + str + " certificate record locally. " + e10);
                    return;
                }
            case 8:
                try {
                    ((t8.a) this.f414b).K((m2.b) this.f415c);
                    return;
                } catch (k2.c | JSONException e11) {
                    a0.c.x("fetchByVersion upgrade error. ", e11, "CryptoCore");
                    return;
                }
            case 9:
                ((e2.b) ((a8.k) this.f414b).f155c).i((HashSet) this.f415c);
                return;
            case 10:
                int i10 = CotaService.f5274g;
                CotaService cotaService = (CotaService) this.f414b;
                cotaService.getClass();
                r8.g0.a("CotaService", "delay showing notification.");
                r8.f0.j(cotaService.f5277c).o((String) this.f415c);
                return;
            case 11:
                String str2 = (String) this.f414b;
                ka.i.e(str2, "$registerId");
                String str3 = (String) this.f415c;
                Context context = CotaApplication.f5245c;
                ka.i.c(context, "null cannot be cast to non-null type com.oplus.cota.CotaApplication");
                CotaApplication cotaApplication = (CotaApplication) context;
                try {
                    String strConcat = r8.a.Z(context).concat("/cota/push/register");
                    ka.i.d(strConcat, "getPushRegisterUrl(...)");
                    Request requestB = i8.a.b(context, strConcat, str2, str3);
                    if (requestB != null) {
                        OkHttpClient okHttpClientB = cotaApplication.b();
                        if (okHttpClientB != null && (callNewCall = okHttpClientB.newCall(requestB)) != null && (responseExecute = callNewCall.execute()) != null) {
                            if (responseExecute.code() == 200) {
                                r8.g0.a("PushUtils", "push registerId to server success.");
                            } else {
                                r8.g0.a("PushUtils", "push registerId to server fail: code=" + responseExecute.code());
                            }
                            Util.closeQuietly(responseExecute);
                        }
                        objA = requestB;
                    }
                    break;
                } catch (Throwable th) {
                    objA = ra.i.a(th);
                }
                if (w9.h.a(objA) != null) {
                    r8.g0.b("PushUtils", "pushRegisterIdToServer Error");
                    return;
                }
                return;
            case 12:
                WeakReference weakReference = (WeakReference) this.f414b;
                int[] iArr = (int[]) this.f415c;
                Context context2 = (Context) weakReference.get();
                if (context2 != null) {
                    if (j5.a.d.f6459b == null) {
                        boolean z10 = j5.a.f6457c;
                        if (z10) {
                            Log.d("COUIAsyncSoundUtil", "init sound pool");
                        }
                        j5.a aVar = j5.a.d;
                        aVar.getClass();
                        if (z10) {
                            Log.d("COUIAsyncSoundUtil", "init sound pool begin");
                        }
                        SoundPool.Builder builder = new SoundPool.Builder();
                        AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setFlags(128).setLegacyStreamType(1).build();
                        builder.setMaxStreams(10);
                        builder.setAudioAttributes(audioAttributesBuild);
                        aVar.f6459b = builder.build();
                        if (z10) {
                            Log.d("COUIAsyncSoundUtil", "init sound pool end");
                        }
                    }
                    if (j5.a.f6457c) {
                        Log.d("COUIAsyncSoundUtil", "sound pool initialized, load sound file");
                    }
                    for (int i11 : iArr) {
                        j5.a aVar2 = j5.a.d;
                        boolean z11 = j5.a.f6457c;
                        if (z11) {
                            aVar2.getClass();
                            Log.d("COUIAsyncSoundUtil", "load sound file id = " + i11);
                        }
                        if (aVar2.f6458a.indexOfKey(i11) < 0 || aVar2.f6458a.get(i11) == 0) {
                            aVar2.f6458a.put(i11, aVar2.f6459b.load(context2, i11, 0));
                        } else if (z11) {
                            Log.d("COUIAsyncSoundUtil", i11 + " already loaded");
                        }
                    }
                    return;
                }
                return;
            case 13:
                ((r8.m0) this.f414b).b((Context) this.f415c);
                return;
            case 14:
                ((ReadAheadInputStream) this.f414b).lambda$readAsync$1((byte[]) this.f415c);
                return;
            case 15:
                String str4 = (String) this.f414b;
                if (str4 != null) {
                    ((Context) this.f415c).deleteSharedPreferences(str4);
                    return;
                }
                return;
            case 16:
                t.d0 d0Var = (t.d0) this.f414b;
                int i12 = d0Var.f9182p;
                View[] viewArr = (View[]) this.f415c;
                if (i12 != -1) {
                    for (View view : viewArr) {
                        view.setTag(d0Var.f9182p, Long.valueOf(System.nanoTime()));
                    }
                }
                if (d0Var.f9183q != -1) {
                    for (View view2 : viewArr) {
                        view2.setTag(d0Var.f9183q, null);
                    }
                    return;
                }
                return;
            case 17:
                w7.o oVar = (w7.o) this.f414b;
                ka.i.e(oVar, "this$0");
                String str5 = oVar.f10188o;
                View view3 = (View) this.f415c;
                pa.d.b(str5, "initProgress, realWidth: " + view3.getWidth());
                float f11 = 0.0f;
                view3.setTranslationX(0.0f);
                int i13 = oVar.f10192s;
                int i14 = oVar.f10193t;
                try {
                    if (com.bumptech.glide.c.k()) {
                        Boolean bool = oVar.f10179e;
                        Boolean bool2 = Boolean.TRUE;
                        f11 = (ka.i.a(bool, bool2) && ka.i.a(oVar.f10180f, bool2) && !oVar.H) ? oVar.f10196w - ((i13 + 1) * oVar.f10195v) : oVar.f10196w - ((i14 + 1) * oVar.f10195v);
                    } else {
                        Boolean bool3 = oVar.f10179e;
                        Boolean bool4 = Boolean.TRUE;
                        if (ka.i.a(bool3, bool4) && ka.i.a(oVar.f10180f, bool4) && !oVar.H) {
                            f2 = i13;
                            f10 = oVar.f10195v;
                        } else {
                            f2 = i14;
                            f10 = oVar.f10195v;
                        }
                        f11 = f10 * f2;
                    }
                } catch (Throwable th2) {
                    Throwable thA = w9.h.a(ra.i.a(th2));
                    if (thA != null) {
                        okio.a.p("getProgressStartX, got an exception: ", thA.getMessage(), oVar.f10188o);
                    }
                }
                float fI = com.bumptech.glide.c.i(view3);
                float f12 = f11 - fI;
                pa.d.b(oVar.f10188o, "initProgress, startX: " + f11 + ", screenX: " + fI + ", translationX: " + f12);
                view3.setTranslationX(f12);
                return;
            case 18:
                w7.o oVar2 = (w7.o) this.f414b;
                ka.i.e(oVar2, "this$0");
                pa.d.b(oVar2.f10188o, "finish activity 350 after onStop");
                oVar2.c((GuideActivity) this.f415c);
                return;
            case 19:
                ((ProfileInstallerInitializer) this.f414b).getClass();
                y0.f.a(Looper.getMainLooper()).postDelayed(new q((Context) this.f415c, 2), new Random().nextInt(Math.max(TarArchiveEntry.MILLIS_PER_SECOND, 1)) + 5000);
                return;
            case 20:
                ((z.a) this.f414b).f((Typeface) this.f415c);
                return;
            default:
                int i15 = COUIRedDotFrameLayout.f3693k;
                ((COUIRedDotFrameLayout) this.f414b).addView((COUIHintRedDot) this.f415c);
                return;
        }
    }
}

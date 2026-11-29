package p000if;

import android.app.Fragment;
import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.net.Uri;
import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import android.widget.Toast;
import androidx.view.e;
import com.accountservice.x;
import com.customer.feedback.sdk.util.LogUtil;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.heytap.usercenter.accountsdk.utils.UCAccountSDKInitProvider;
import com.oplus.ota.R;
import com.oplus.otaui.activity.AppointmentActivity;
import com.oplus.otaui.activity.EntryActivity;
import com.oplus.otaui.activity.fragment.FragmentBusy;
import com.oplus.otaui.view.LoadingTextView;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.basic.core.mvvm.CoreResponse;
import com.platform.usercenter.basic.core.mvvm.protocol.BaseProtocolNoTokenHandle;
import com.platform.usercenter.basic.core.mvvm.protocol.BaseProtocolTokenHandle;
import com.platform.usercenter.basic.core.mvvm.protocol.BaseProtocolTokenHandleBound;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import jd.d;
import jd.q;
import q2.a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9960b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c(int i9, Object obj, Object obj2) {
        this.f9959a = i9;
        this.c = obj;
        this.f9960b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = 0;
        switch (this.f9959a) {
            case 0:
                String str = (String) this.f9960b;
                e eVar = (e) this.c;
                eVar.getClass();
                try {
                    Uri uri = Uri.parse("tel:" + str);
                    Intent intent = new Intent("android.intent.action.DIAL");
                    intent.addFlags(268435456);
                    intent.addCategory("android.intent.category.DEFAULT");
                    intent.setData(uri);
                    eVar.f9964a.startActivity(intent);
                } catch (Exception e3) {
                    LogUtil.e("HeaderInterface", "callDialer error: " + e3.getMessage());
                    return;
                }
                break;
            case 1:
                WebView webView = ((AppointmentActivity) this.c).I.f13070a;
                if (webView != null) {
                    webView.evaluateJavascript(e.p(new StringBuilder("javascript:updateRecruitInfo("), (String) this.f9960b, ")"), new d(2));
                }
                break;
            case 2:
                EntryActivity entryActivity = (EntryActivity) this.c;
                entryActivity.Z = null;
                entryActivity.Y = 0L;
                ((Runnable) this.f9960b).run();
                break;
            case 3:
                AtomicBoolean atomicBoolean = EntryActivity.r0;
                ((EntryActivity) this.c).M0((Fragment) this.f9960b);
                break;
            case 4:
                AtomicBoolean atomicBoolean2 = EntryActivity.r0;
                EntryActivity entryActivity2 = (EntryActivity) this.c;
                entryActivity2.getClass();
                ((View) this.f9960b).postOnAnimation(new q(entryActivity2, i9));
                break;
            case 5:
                Toast.makeText(((FragmentBusy) this.c).f8263b, (String) this.f9960b, 0).show();
                break;
            case 6:
                x.a((x) this.c, (AcCallback) this.f9960b);
                break;
            case 7:
                WeakReference weakReference = (WeakReference) this.c;
                int[] iArr = (int[]) this.f9960b;
                Context context = (Context) weakReference.get();
                if (context != null) {
                    if (a.d.f12624b == null) {
                        boolean z10 = a.c;
                        if (z10) {
                            Log.d("COUIAsyncSoundUtil", "init sound pool");
                        }
                        a aVar = a.d;
                        aVar.getClass();
                        if (z10) {
                            Log.d("COUIAsyncSoundUtil", "init sound pool begin");
                        }
                        SoundPool.Builder builder = new SoundPool.Builder();
                        AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setFlags(128).setLegacyStreamType(1).build();
                        builder.setMaxStreams(10);
                        builder.setAudioAttributes(audioAttributesBuild);
                        aVar.f12624b = builder.build();
                        if (z10) {
                            Log.d("COUIAsyncSoundUtil", "init sound pool end");
                        }
                    }
                    if (a.c) {
                        Log.d("COUIAsyncSoundUtil", "sound pool initialized, load sound file");
                    }
                    for (int i10 : iArr) {
                        a aVar2 = a.d;
                        boolean z11 = a.c;
                        if (z11) {
                            aVar2.getClass();
                            Log.d("COUIAsyncSoundUtil", "load sound file id = " + i10);
                        }
                        if (aVar2.f12623a.indexOfKey(i10) < 0 || aVar2.f12623a.get(i10) == 0) {
                            aVar2.f12623a.put(i10, aVar2.f12624b.load(context, i10, 0));
                        } else if (z11) {
                            Log.d("COUIAsyncSoundUtil", i10 + " already loaded");
                        }
                    }
                }
                break;
            case 8:
                ((LoadingTextView) this.c).d.getAnimationView().setAnimation(((Context) this.f9960b).getString(R.string.coui_lottie_loading_large_dark_json));
                break;
            case 9:
                ((t.a) this.c).f((Typeface) this.f9960b);
                break;
            case 10:
                int i11 = JobInfoSchedulerService.f4941a;
                ((JobInfoSchedulerService) this.c).jobFinished((JobParameters) this.f9960b, false);
                break;
            case 11:
                ((UCAccountSDKInitProvider) this.c).lambda$initialization$0((Context) this.f9960b);
                break;
            case 12:
                ((BaseProtocolNoTokenHandle) this.c).lambda$handle$0(this.f9960b);
                break;
            case 13:
                ((BaseProtocolTokenHandle) this.c).lambda$handle$0(this.f9960b);
                break;
            default:
                ((BaseProtocolTokenHandleBound) this.c).lambda$fetchFromNetwork$5((CoreResponse) this.f9960b);
                break;
        }
    }
}

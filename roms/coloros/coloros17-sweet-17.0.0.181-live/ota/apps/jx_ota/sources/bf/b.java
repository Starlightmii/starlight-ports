package bf;

import a8.d;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.ArrayMap;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import androidx.core.view.f0;
import androidx.core.view.t0;
import androidx.core.view.z;
import androidx.emoji2.text.k;
import com.allawn.cryptography.core.CryptoCore;
import com.allawn.cryptography.entity.ExceptionResponse;
import com.allawn.cryptography.entity.SceneConfig;
import com.allawn.cryptography.entity.SceneData;
import com.allawn.cryptography.keymanager.CertUpgradeManager;
import com.coui.appcompat.toolbar.ToolbarGroupTransitionController;
import com.oplus.drs.core.model.OTrackEvent;
import com.oplus.drs.rom.sdk.comm.f;
import com.oplus.otaui.web.js.JSCommandMethod;
import com.oplus.otaui.web.js.g;
import com.oplus.otaui.web.js.h;
import com.platform.usercenter.account.ams.clients.AcAccountScheduler;
import com.platform.usercenter.account.ams.clients.AcAccountScheduler$executeAsyncImpl$innerCallback$1;
import com.platform.usercenter.sdk.verifysystembasic.AcIDVerifyAgent;
import com.platform.usercenter.sdk.verifysystembasic.callback.VerifySysCallBack;
import com.platform.usercenter.sdk.verifysystembasic.data.VerifyParam;
import com.support.dialog.R$dimen;
import com.support.dialog.R$id;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.logging.Logger;
import n8.l;
import o3.c;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2685b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2686e;

    public /* synthetic */ b(Object obj, Object obj2, Object obj3, Object obj4, int i9) {
        this.f2684a = i9;
        this.f2685b = obj;
        this.c = obj2;
        this.d = obj3;
        this.f2686e = obj4;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        Point pointA;
        int i9 = 1;
        boolean z10 = false;
        Object obj = this.f2686e;
        Object obj2 = this.c;
        Object obj3 = this.d;
        ?? r6 = this.f2685b;
        switch (this.f2684a) {
            case 0:
                AcIDVerifyAgent.lambda$startVerifyForResult$1((Context) r6, (VerifyParam) obj2, (Activity) obj3, (VerifySysCallBack) obj);
                break;
            case 1:
                ((CryptoCore) r6).lambda$getBizCertificate$1((CertUpgradeManager) obj2, (String) obj3, (ExceptionResponse) obj);
                break;
            case 2:
                ((CryptoCore) r6).lambda$saveSceneData$0((String) obj2, (SceneConfig) obj3, (SceneData) obj);
                break;
            case 3:
                ((ToolbarGroupTransitionController) r6).lambda$createCompletionRunnable$0((int[]) obj2, (List) obj3, (Runnable) obj);
                break;
            case 4:
                f fVar = (f) r6;
                fVar.getClass();
                ScheduledFuture scheduledFuture = ((ScheduledFuture[]) obj2)[0];
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                fVar.a((OTrackEvent) obj3, (d) obj);
                break;
            case 5:
                JSCommandMethod.lambda$isPackageInstalled$0(r6, (sd.d) obj2, (JSONObject) obj3, (com.oplus.otaui.web.js.b) obj);
                break;
            case 6:
                h hVar = (h) r6;
                hVar.getClass();
                d dVar = new d(hVar, 6, (ArrayMap) obj, z10);
                g gVar = (g) obj2;
                byte[] bArr = (byte[]) obj3;
                switch (gVar.f8343a) {
                    case 0:
                        try {
                            new Thread(new k(gVar, 7, bArr, dVar)).start();
                        } catch (Exception e3) {
                            l.d("WebAppInterface", "SaveAlbum Exception: " + e3);
                            dVar.w("");
                            return;
                        }
                        break;
                    default:
                        new Thread(new k(gVar, 8, bArr, dVar)).start();
                        break;
                }
                break;
            case 7:
                AcAccountScheduler.executeAsyncImpl$lambda$1((AcAccountScheduler) r6, (String) obj2, (sf.b) obj3, (AcAccountScheduler$executeAsyncImpl$innerCallback$1) obj);
                break;
            case 8:
                q3.b bVar = (q3.b) obj2;
                z zVar = (z) obj3;
                q3.a aVar = (q3.a) obj;
                t3.a aVar2 = (t3.a) r6;
                aVar2.getClass();
                Logger logger = t3.a.f13123f;
                try {
                    r3.f fVarA = aVar2.c.a(bVar.f12629a);
                    if (fVarA == null) {
                        String str = "Transport backend '" + bVar.f12629a + "' is not registered";
                        logger.warning(str);
                        new IllegalArgumentException(str);
                        zVar.getClass();
                    } else {
                        ((v3.h) aVar2.f13126e).d(new com.google.android.material.appbar.a(aVar2, i9, bVar, ((c) fVarA).a(aVar)));
                        zVar.getClass();
                    }
                } catch (Exception e10) {
                    logger.warning("Error scheduling event " + e10.getMessage());
                    zVar.getClass();
                    return;
                }
                break;
            default:
                Window window = (Window) r6;
                Point point = (Point) obj3;
                View view = (View) obj2;
                if (view != null || point == null) {
                    int i10 = R$dimen.coui_alert_dialog_layout_anchor_view_padding_top;
                    Resources resources = window.getDecorView().getResources();
                    int dimensionPixelOffset = (resources == null || i10 == 0) ? 0 : resources.getDimensionPixelOffset(i10);
                    View viewFindViewById = window.findViewById(R$id.parentPanel);
                    if (point == null) {
                        pointA = b3.c.a(view.getContext(), viewFindViewById.getMeasuredWidth(), viewFindViewById.getMeasuredHeight() + dimensionPixelOffset);
                        if (pointA.y < b3.c.b()) {
                            pointA.y += Math.round(TypedValue.applyDimension(1, 8.0f, view.getContext().getResources().getDisplayMetrics()));
                        }
                    } else {
                        pointA = b3.c.a(view.getContext(), viewFindViewById.getMeasuredWidth(), viewFindViewById.getMeasuredHeight() + dimensionPixelOffset);
                    }
                    int i11 = pointA.y - b3.c.f2610a.top;
                    pointA.y = i11;
                    Point point2 = (Point) obj;
                    if (point2 != null) {
                        pointA.x += point2.x;
                        pointA.y = i11 + point2.y;
                    }
                    if (viewFindViewById instanceof LinearLayout) {
                        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewFindViewById.getLayoutParams();
                        layoutParams.topMargin = pointA.y + dimensionPixelOffset;
                        Rect rect = new Rect();
                        if (b3.c.c[0] == 0) {
                            view.getWindowVisibleDisplayFrame(rect);
                        }
                        WeakHashMap weakHashMap = t0.f1408a;
                        if (f0.d(view) == 1) {
                            layoutParams.setMarginStart(((b3.c.f2610a.width() - pointA.x) - viewFindViewById.getMeasuredWidth()) + rect.left);
                        } else {
                            layoutParams.setMarginStart(pointA.x - rect.left);
                        }
                        viewFindViewById.setLayoutParams(layoutParams);
                    }
                } else {
                    int i12 = point.x;
                    int i13 = point.y;
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    attributes.x = i12;
                    attributes.y = i13;
                    window.setAttributes(attributes);
                }
                window.getDecorView().setVisibility(0);
                break;
        }
    }
}

package androidx.appcompat.app;

import android.content.ComponentName;
import android.content.Context;
import android.util.Log;
import android.util.Xml;
import com.heytap.mspsdk.core.crash.AppCrashManager;
import com.oplus.ota.amapi.OtaAmapiOemClientHooks;
import com.oplus.ota.strategy.StrategyReceiver;
import com.platform.usercenter.account.ams.broadcast.AcIDAccountOperateReceiver;
import com.platform.usercenter.tools.device.OpenIDHelper;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f489b;

    public /* synthetic */ n(Context context, int i9) {
        this.f488a = i9;
        this.f489b = context;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x00c7 A[EXC_TOP_SPLITTER, PHI: r4
      0x00c7: PHI (r4v4 java.lang.String) = (r4v1 java.lang.String), (r4v6 java.lang.String) binds: [B:57:0x00d0, B:53:0x00c5] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() {
        Object systemService;
        Context context;
        Context context2 = this.f489b;
        switch (this.f488a) {
            case 0:
                ComponentName componentName = new ComponentName(context2, "androidx.appcompat.app.AppLocalesMetadataHolderService");
                if (context2.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                    Iterator it = q.f495e.iterator();
                    while (true) {
                        k.f fVar = (k.f) it;
                        if (fVar.hasNext()) {
                            q qVar = (q) ((WeakReference) fVar.next()).get();
                            if (qVar != null && (context = ((f0) qVar).f436i) != null) {
                                systemService = context.getSystemService("locale");
                            }
                        } else {
                            systemService = null;
                        }
                    }
                    if ((systemService != null ? new androidx.core.os.f(new androidx.core.os.g(p.a(systemService))) : androidx.core.os.f.f1371b).f1372a.f1373a.isEmpty()) {
                        String attributeValue = "";
                        try {
                            FileInputStream fileInputStreamOpenFileInput = context2.openFileInput("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                            try {
                                try {
                                    XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                                    xmlPullParserNewPullParser.setInput(fileInputStreamOpenFileInput, "UTF-8");
                                    int depth = xmlPullParserNewPullParser.getDepth();
                                    while (true) {
                                        int next = xmlPullParserNewPullParser.next();
                                        if (next != 1 && (next != 3 || xmlPullParserNewPullParser.getDepth() > depth)) {
                                            if (next != 3 && next != 4 && xmlPullParserNewPullParser.getName().equals("locales")) {
                                                attributeValue = xmlPullParserNewPullParser.getAttributeValue(null, "application_locales");
                                            }
                                            break;
                                        }
                                    }
                                    if (fileInputStreamOpenFileInput != null) {
                                        try {
                                            fileInputStreamOpenFileInput.close();
                                            break;
                                        } catch (IOException unused) {
                                        }
                                    }
                                } catch (IOException | XmlPullParserException unused2) {
                                    Log.w("AppLocalesStorageHelper", "Reading app Locales : Unable to parse through file :androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                                    if (fileInputStreamOpenFileInput != null) {
                                        fileInputStreamOpenFileInput.close();
                                    }
                                    break;
                                }
                                if (attributeValue.isEmpty()) {
                                    context2.deleteFile("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                                } else {
                                    Log.d("AppLocalesStorageHelper", "Reading app Locales : Locales read from file: androidx.appcompat.app.AppCompatDelegate.application_locales_record_file , appLocales: ".concat(attributeValue));
                                }
                            } catch (Throwable th) {
                                if (fileInputStreamOpenFileInput != null) {
                                    try {
                                        fileInputStreamOpenFileInput.close();
                                        break;
                                    } catch (IOException unused3) {
                                    }
                                }
                                throw th;
                            }
                        } catch (FileNotFoundException unused4) {
                            Log.w("AppLocalesStorageHelper", "Reading app Locales : Locales record file not found: androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                        }
                        Object systemService2 = context2.getSystemService("locale");
                        if (systemService2 != null) {
                            p.b(systemService2, o.a(attributeValue));
                        }
                    }
                    context2.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                }
                q.d = true;
                return;
            case 1:
                OpenIDHelper.getOpenId(context2);
                return;
            case 2:
                AppCrashManager.lambda$removeCrashMsg$2(context2);
                return;
            case 3:
                int i9 = StrategyReceiver.f8192a;
                hd.q.l().E(context2);
                return;
            case 4:
                OtaAmapiOemClientHooks.lambda$onNewVersionDiscovered$2(context2);
                return;
            case 5:
                OtaAmapiOemClientHooks.lambda$refreshUucInstructionFromGetSystemUpdate$3(context2);
                return;
            case 6:
                hd.f.b(context2);
                return;
            default:
                AcIDAccountOperateReceiver.b(context2);
                return;
        }
    }
}

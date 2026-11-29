package androidx.appcompat.app;

import android.content.ComponentName;
import android.content.Context;
import android.util.Log;
import android.util.Xml;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f409b;

    public /* synthetic */ q(Context context, int i7) {
        this.f408a = i7;
        this.f409b = context;
    }

    /* JADX WARN: Code duplicated, block: B:84:0x00eb A[EXC_TOP_SPLITTER, PHI: r3
      0x00eb: PHI (r3v8 java.lang.String) = (r3v4 java.lang.String), (r3v10 java.lang.String) binds: [B:55:0x00f9, B:49:0x00e9] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() {
        Object systemService;
        String attributeValue;
        Context context;
        switch (this.f408a) {
            case 0:
                Context context2 = this.f409b;
                ComponentName componentName = new ComponentName(context2, "androidx.appcompat.app.AppLocalesMetadataHolderService");
                if (context2.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                    Iterator it = w.f430e.iterator();
                    while (true) {
                        l.g gVar = (l.g) it;
                        if (gVar.hasNext()) {
                            w wVar = (w) ((WeakReference) gVar.next()).get();
                            if (wVar != null && (context = ((l0) wVar).f383i) != null) {
                                systemService = context.getSystemService("locale");
                            }
                        } else {
                            systemService = null;
                        }
                    }
                    if ((systemService != null ? new e0.h(new e0.i(s.a(systemService))) : e0.h.f5535b).f5536a.f5537a.isEmpty()) {
                        synchronized (w.d.f9885a) {
                            attributeValue = "";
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
                                    }
                                } catch (Throwable th) {
                                    if (fileInputStreamOpenFileInput == null) {
                                        throw th;
                                    }
                                    try {
                                        fileInputStreamOpenFileInput.close();
                                        throw th;
                                    } catch (IOException unused3) {
                                        throw th;
                                    }
                                }
                            } catch (FileNotFoundException unused4) {
                            }
                        }
                        Object systemService2 = context2.getSystemService("locale");
                        if (systemService2 != null) {
                            s.b(systemService2, r.a(attributeValue));
                        }
                    }
                    context2.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                }
                w.d = true;
                return;
            case 1:
                File fileR = x1.d.r(this.f409b, x1.d.h("eckeypairstore"));
                if (fileR.exists()) {
                    fileR.delete();
                    return;
                }
                return;
            case 2:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new q(this.f409b, 3));
                return;
            default:
                y0.d.b(this.f409b, new y0.a(), y0.d.f10731a, false);
                return;
        }
    }
}

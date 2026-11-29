package com.oplus.systemui.plugins.r8;

import android.content.ContentResolver;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import com.oplus.coreapp.appfeature.AppFeatureProviderUtils$CACHE_MODE;
import com.oplus.os.OplusBuild;
import com.oplus.wrapper.os.SystemProperties;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferOverflow;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.kl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0324kl implements Pg {
    public static C0268il a = null;
    public static long b = 0;
    public static final C0248i0 c;
    public static final C0248i0 e;
    public static final C0248i0 f;
    public static final C0248i0 g;
    public static Float n = null;
    public static Float o = null;
    public static Float p = null;
    public static Float q = null;
    public static Interpolator r = null;
    public static final C0248i0 s;
    public static int u = -1;
    public static volatile String v = "";
    public static final int[] d = new int[0];
    public static final double[][] h = {new double[]{0.001200833568784504d, 0.002389694492170889d, 2.795742885861124E-4d}, new double[]{5.891086651375999E-4d, 0.0029785502573438758d, 3.270666104008398E-4d}, new double[]{1.0146692491640572E-4d, 5.364214359186694E-4d, 0.0032979401770712076d}};
    public static final double[][] i = {new double[]{1373.2198709594231d, -1100.4251190754821d, -7.278681089101213d}, new double[]{-271.815969077903d, 559.6580465940733d, -32.46047482791194d}, new double[]{1.9622899599665666d, -57.173814538844006d, 308.7233197812385d}};
    public static final double[] j = {0.2126d, 0.7152d, 0.0722d};
    public static final double[] k = {0.015176349177441876d, 0.045529047532325624d, 0.07588174588720938d, 0.10623444424209313d, 0.13658714259697685d, 0.16693984095186062d, 0.19729253930674434d, 0.2276452376616281d, 0.2579979360165119d, 0.28835063437139563d, 0.3188300904430532d, 0.350925934958123d, 0.3848314933096426d, 0.42057480301049466d, 0.458183274052838d, 0.4976837250274023d, 0.5391024159806381d, 0.5824650784040898d, 0.6277969426914107d, 0.6751227633498623d, 0.7244668422128921d, 0.775853049866786d, 0.829304845476233d, 0.8848452951698498d, 0.942497089126609d, 1.0022825574869039d, 1.0642236851973577d, 1.1283421258858297d, 1.1946592148522128d, 1.2631959812511864d, 1.3339731595349034d, 1.407011200216447d, 1.4823302800086415d, 1.5599503113873272d, 1.6398909516233677d, 1.7221716113234105d, 1.8068114625156377d, 1.8938294463134073d, 1.9832442801866852d, 2.075074464868551d, 2.1693382909216234d, 2.2660538449872063d, 2.36523901573795d, 2.4669114995532007d, 2.5710888059345764d, 2.6777882626779785d, 2.7870270208169257d, 2.898822059350997d, 3.0131901897720907d, 3.1301480604002863d, 3.2497121605402226d, 3.3718988244681087d, 3.4967242352587946d, 3.624204428461639d, 3.754355295633311d, 3.887192587735158d, 4.022731918402185d, 4.160988767090289d, 4.301978482107941d, 4.445716283538092d, 4.592217266055746d, 4.741496401646282d, 4.893568542229298d, 5.048448422192488d, 5.20615066083972d, 5.3666897647573375d, 5.5300801301023865d, 5.696336044816294d, 5.865471690767354d, 6.037501145825082d, 6.212438385869475d, 6.390297286737924d, 6.571091626112461d, 6.7548350853498045d, 6.941541251256611d, 7.131223617812143d, 7.323895587840543d, 7.5195704746346665d, 7.7182615035334345d, 7.919981813454504d, 8.124744458384042d, 8.332562408825165d, 8.543448553206703d, 8.757415699253682d, 8.974476575321063d, 9.194643831691977d, 9.417930041841839d, 9.644347703669503d, 9.873909240696694d, 10.106627003236781d, 10.342513269534024d, 10.58158024687427d, 10.8238400726681d, 11.069304815507364d, 11.317986476196008d, 11.569896988756009d, 11.825048221409341d, 12.083451977536606d, 12.345119996613247d, 12.610063955123938d, 12.878295467455942d, 13.149826086772048d, 13.42466730586372d, 13.702830557985108d, 13.984327217668513d, 14.269168601521828d, 14.55736596900856d, 14.848930523210871d, 15.143873411576273d, 15.44220572664832d, 15.743938506781891d, 16.04908273684337d, 16.35764934889634d, 16.66964922287304d, 16.985093187232053d, 17.30399201960269d, 17.62635644741625d, 17.95219714852476d, 18.281524751807332d, 18.614349837764564d, 18.95068293910138d, 19.290534541298456d, 19.633915083172692d, 19.98083495742689d, 20.331304511189067d, 20.685334046541502d, 21.042933821039977d, 21.404114048223256d, 21.76888489811322d, 22.137256497705877d, 22.50923893145328d, 22.884842241736916d, 23.264076429332462d, 23.6469514538663d, 24.033477234264016d, 24.42366364919083d, 24.817520537484558d, 25.21505769858089d, 25.61628489293138d, 26.021211842414342d, 26.429848230738664d, 26.842203703840827d, 27.258287870275353d, 27.678110301598522d, 28.10168053274597d, 28.529008062403893d, 28.96010235337422d, 29.39497283293396d, 29.83362889318845d, 30.276079891419332d, 30.722335150426627d, 31.172403958865512d, 31.62629557157785d, 32.08401920991837d, 32.54558406207592d, 33.010999283389665d, 33.4802739966603d, 33.953417292456834d, 34.430438229418264d, 34.911345834551085d, 35.39614910352207d, 35.88485700094671d, 36.37747846067349d, 36.87402238606382d, 37.37449765026789d, 37.87891309649659d, 38.38727753828926d, 38.89959975977785d, 39.41588851594697d, 39.93615253289054d, 40.460400508064545d, 40.98864111053629d, 41.520882981230194d, 42.05713473317016d, 42.597404951718396d, 43.141702194811224d, 43.6900349931913d, 44.24241185063697d, 44.798841244188324d, 45.35933162437017d, 45.92389141541209d, 46.49252901546552d, 47.065252796817916d, 47.64207110610409d, 48.22299226451468d, 48.808024568002054d, 49.3971762874833d, 49.9904556690408d, 50.587870934119984d, 51.189430279724725d, 51.79514187861014d, 52.40501387947288d, 53.0190544071392d, 53.637271562750364d, 54.259673423945976d, 54.88626804504493d, 55.517063457223934d, 56.15206766869424d, 56.79128866487574d, 57.43473440856916d, 58.08241284012621d, 58.734331877617365d, 59.39049941699807d, 60.05092333227251d, 60.715611475655585d, 61.38457167773311d, 62.057811747619894d, 62.7353394731159d, 63.417162620860914d, 64.10328893648692d, 64.79372614476921d, 65.48848194977529d, 66.18756403501224d, 66.89098006357258d, 67.59873767827808d, 68.31084450182222d, 69.02730813691093d, 69.74813616640164d, 70.47333615344107d, 71.20291564160104d, 71.93688215501312d, 72.67524319850172d, 73.41800625771542d, 74.16517879925733d, 74.9167682708136d, 75.67278210128072d, 76.43322770089146d, 77.1981124613393d, 77.96744375590167d, 78.74122893956174d, 79.51947534912904d, 80.30219030335869d, 81.08938110306934d, 81.88105503125999d, 82.67721935322541d, 83.4778813166706d, 84.28304815182372d, 85.09272707154808d, 85.90692527145302d, 86.72564993000343d, 87.54890820862819d, 88.3767072518277d, 89.2090541872801d, 90.04595612594655d, 90.88742016217518d, 91.73345337380438d, 92.58406282226491d, 93.43925555268066d, 94.29903859396902d, 95.16341895893969d, 96.03240364439274d, 96.9059996312159d, 97.78421388448044d, 98.6670533535366d, 99.55452497210776d};
    public static final Object l = new Object();
    public static final Object m = new Object();
    public static int t = -1;

    static {
        int i2 = 12;
        c = new C0248i0(i2, "NO_DECISION");
        e = new C0248i0(i2, "RESUME_TOKEN");
        f = new C0248i0(i2, "REMOVED_TASK");
        g = new C0248i0(i2, "CLOSED_EMPTY");
        s = new C0248i0(i2, "NO_VALUE");
    }

    public AbstractC0324kl(Class cls) {
    }

    public static List B(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        Intrinsics.checkNotNullExpressionValue(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    public static JSONObject C(Map map) {
        JSONObject jSONObject = new JSONObject();
        if (map != null && !map.isEmpty()) {
            try {
                for (String str : map.keySet()) {
                    jSONObject.put(str, map.get(str));
                }
            } catch (Exception e2) {
                AbstractC0594uc.h("CastUtil", e2.toString());
            }
        }
        return jSONObject;
    }

    public static void D(InputConnection inputConnection, EditorInfo editorInfo, TextView textView) {
        if (inputConnection == null || editorInfo.hintText != null) {
            return;
        }
        for (ViewParent parent = textView.getParent(); parent instanceof View; parent = parent.getParent()) {
        }
    }

    public static final byte[] G(InputStream inputStream) throws IOException {
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
        o(inputStream, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    public static final Object H(Object obj) {
        return obj instanceof V6 ? kotlin.b.a(((V6) obj).a) : obj;
    }

    public static final void I(File file) {
        File[] fileArrListFiles;
        Ze.b("FileUtils", Intrinsics.stringPlus("delete file, path:", file.getPath()));
        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            int length = fileArrListFiles.length;
            int i2 = 0;
            while (i2 < length) {
                File file2 = fileArrListFiles[i2];
                i2++;
                if (file2.isFile()) {
                    file2.delete();
                } else if (file2.isDirectory()) {
                    I(file2);
                }
            }
        }
        file.delete();
    }

    public static void J(C0268il c0268il) {
        if (c0268il.f != null || c0268il.g != null) {
            throw new IllegalArgumentException();
        }
        if (c0268il.d) {
            return;
        }
        synchronized (AbstractC0324kl.class) {
            try {
                long j2 = b + 8192;
                if (j2 > 65536) {
                    return;
                }
                b = j2;
                c0268il.f = a;
                c0268il.c = 0;
                c0268il.b = 0;
                a = c0268il;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final void K(C5 c5, Continuation continuation, boolean z) {
        Object obj = C5.h.get(c5);
        Throwable thD = c5.d(obj);
        Object objA = thD != null ? kotlin.b.a(thD) : c5.e(obj);
        if (!z) {
            continuation.resumeWith(objA);
            return;
        }
        Intrinsics.checkNotNull(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        O8 o8 = (O8) continuation;
        Continuation continuation2 = o8.f;
        CoroutineContext context = continuation2.getContext();
        Object objC = kotlinx.coroutines.internal.b.c(context, o8.h);
        Vo voC = objC != kotlinx.coroutines.internal.b.a ? kotlinx.coroutines.b.c(continuation2, context, objC) : null;
        try {
            o8.f.resumeWith(objA);
            Unit unit = Unit.a;
        } finally {
            if (voC == null || voC.S()) {
                kotlinx.coroutines.internal.b.a(context, objC);
            }
        }
    }

    public static String N(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        String string = stringWriter.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static C0268il O() {
        synchronized (AbstractC0324kl.class) {
            try {
                C0268il c0268il = a;
                if (c0268il == null) {
                    return new C0268il();
                }
                a = c0268il.f;
                c0268il.f = null;
                b -= 8192;
                return c0268il;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static double P(double d2) {
        double d3 = d2 / 100.0d;
        return (d3 <= 0.0031308d ? d3 * 12.92d : (Math.pow(d3, 0.4166666666666667d) * 1.055d) - 0.055d) * 255.0d;
    }

    public static kotlinx.coroutines.channels.a a(int i2, BufferOverflow bufferOverflow, int i3) {
        if ((i3 & 1) != 0) {
            i2 = 0;
        }
        int i4 = i3 & 2;
        BufferOverflow bufferOverflow2 = BufferOverflow.b;
        if (i4 != 0) {
            bufferOverflow = bufferOverflow2;
        }
        if (i2 == -2) {
            if (bufferOverflow != bufferOverflow2) {
                return new C0282j7(1, bufferOverflow);
            }
            InterfaceC0087c6.a.getClass();
            return new kotlinx.coroutines.channels.a(C0059b6.b);
        }
        if (i2 == -1) {
            if (bufferOverflow == bufferOverflow2) {
                return new C0282j7(1, BufferOverflow.c);
            }
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i2 == 0) {
            return bufferOverflow == bufferOverflow2 ? new kotlinx.coroutines.channels.a(0) : new C0282j7(1, bufferOverflow);
        }
        if (i2 != Integer.MAX_VALUE) {
            return bufferOverflow == bufferOverflow2 ? new kotlinx.coroutines.channels.a(i2) : new C0282j7(i2, bufferOverflow);
        }
        return new kotlinx.coroutines.channels.a(IntCompanionObject.MAX_VALUE);
    }

    public static float b(float f2) {
        return f2 <= 0.04045f ? f2 / 12.92f : (float) Math.pow((f2 + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static float c(float f2) {
        return f2 <= 0.0031308f ? f2 * 12.92f : (float) ((Math.pow(f2, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    public static final Object d(Object[] objArr, long j2) {
        return objArr[((int) j2) & (objArr.length - 1)];
    }

    public static final void e(Object[] objArr, long j2, Object obj) {
        objArr[((int) j2) & (objArr.length - 1)] = obj;
    }

    public static void f(Throwable cause, Throwable exception) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(cause, "<this>");
        Intrinsics.checkNotNullParameter(exception, "exception");
        if (cause != exception) {
            Intrinsics.checkNotNullParameter(cause, "cause");
            Intrinsics.checkNotNullParameter(exception, "exception");
            Integer num = Wc.a;
            if (num == null || num.intValue() >= 19) {
                cause.addSuppressed(exception);
                return;
            }
            Intrinsics.checkNotNullParameter(cause, "cause");
            Intrinsics.checkNotNullParameter(exception, "exception");
            Method method = AbstractC0293ji.a;
            if (method != null) {
                method.invoke(cause, exception);
            }
        }
    }

    public static boolean g(double d2, double d3, double d4) {
        return ((d3 - d2) + 25.132741228718345d) % 6.283185307179586d < ((d4 - d2) + 25.132741228718345d) % 6.283185307179586d;
    }

    public static ListBuilder h(ListBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.i();
    }

    public static final boolean l(int i2, int i3) {
        int i4;
        int i5 = u;
        if (i5 == -1) {
            try {
                i5 = OplusBuild.VERSION.SDK_VERSION;
            } catch (Throwable th) {
                String message = th.getMessage();
                if (message != null) {
                    Log.e("COUIEffectVersionUtil", "getOSVersionCode error: ".concat(message));
                }
                i5 = 0;
            }
            u = i5;
        }
        if (i5 <= i2) {
            if (i5 != i2) {
                return false;
            }
            try {
                i4 = OplusBuild.VERSION.SDK_SUB_VERSION;
            } catch (Throwable th2) {
                String message2 = th2.getMessage();
                if (message2 != null) {
                    Log.e("COUIEffectVersionUtil", "getSDKSubVersion error: ".concat(message2));
                }
                i4 = 0;
            }
            if (i4 < i3) {
                return false;
            }
        }
        return true;
    }

    public static double m(double d2) {
        int i2;
        double dPow = Math.pow(Math.abs(d2), 0.42d);
        if (d2 < 0.0d) {
            i2 = -1;
        } else {
            i2 = d2 == 0.0d ? 0 : 1;
        }
        return ((((double) i2) * 400.0d) * dPow) / (dPow + 27.13d);
    }

    public static final void n(AutoCloseable autoCloseable, Throwable th) {
        boolean zIsTerminated;
        if (autoCloseable != null) {
            if (th != null) {
                try {
                    com.heytap.log.a.r(autoCloseable);
                    return;
                } catch (Throwable th2) {
                    f(th, th2);
                    return;
                }
            }
            if (autoCloseable instanceof AutoCloseable) {
                autoCloseable.close();
                return;
            }
            if (!(autoCloseable instanceof ExecutorService)) {
                throw new IllegalArgumentException();
            }
            ExecutorService executorService = (ExecutorService) autoCloseable;
            if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
                return;
            }
            executorService.shutdown();
            boolean z = false;
            while (!zIsTerminated) {
                try {
                    zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        executorService.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void o(InputStream inputStream, OutputStream out) throws IOException {
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        Intrinsics.checkNotNullParameter(out, "out");
        byte[] bArr = new byte[8192];
        int i2 = inputStream.read(bArr);
        while (i2 >= 0) {
            out.write(bArr, 0, i2);
            i2 = inputStream.read(bArr);
        }
    }

    public static int p(float f2, int i2, int i3) {
        if (i2 == i3 || f2 <= 0.0f) {
            return i2;
        }
        if (f2 >= 1.0f) {
            return i3;
        }
        float f3 = ((i2 >> 24) & 255) / 255.0f;
        float f4 = ((i3 >> 24) & 255) / 255.0f;
        float fB = b(((i2 >> 16) & 255) / 255.0f);
        float fB2 = b(((i2 >> 8) & 255) / 255.0f);
        float fB3 = b((i2 & 255) / 255.0f);
        float fB4 = b(((i3 >> 16) & 255) / 255.0f);
        float fB5 = b(((i3 >> 8) & 255) / 255.0f);
        float fB6 = b((i3 & 255) / 255.0f);
        float fA = com.heytap.log.a.a(f4, f3, f2, f3);
        float fA2 = com.heytap.log.a.a(fB4, fB, f2, fB);
        float fA3 = com.heytap.log.a.a(fB5, fB2, f2, fB2);
        float fA4 = com.heytap.log.a.a(fB6, fB3, f2, fB3);
        float fC = c(fA2) * 255.0f;
        float fC2 = c(fA3) * 255.0f;
        return Math.round(c(fA4) * 255.0f) | (Math.round(fC) << 16) | (Math.round(fA * 255.0f) << 24) | (Math.round(fC2) << 8);
    }

    public static int q(Cursor cursor, String str) {
        String string;
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex < 0) {
            columnIndex = cursor.getColumnIndex("`" + str + "`");
            if (columnIndex < 0) {
                columnIndex = -1;
            }
        }
        if (columnIndex >= 0) {
            return columnIndex;
        }
        try {
            string = Arrays.toString(cursor.getColumnNames());
        } catch (Exception e2) {
            Log.d("RoomCursorUtil", "Cannot collect column names for debug purposes", e2);
            string = "";
        }
        throw new IllegalArgumentException(com.heytap.log.a.h("column '", str, "' does not exist. Available columns: ", string));
    }

    public static final long r(File dir) {
        long length;
        Intrinsics.checkNotNullParameter(dir, "dir");
        File[] fileArrListFiles = dir.listFiles();
        long j2 = 0;
        if (fileArrListFiles == null) {
            return 0L;
        }
        int length2 = fileArrListFiles.length;
        int i2 = 0;
        while (i2 < length2) {
            File file = fileArrListFiles[i2];
            i2++;
            if (file.isDirectory()) {
                Intrinsics.checkNotNullExpressionValue(file, "file");
                length = r(file);
            } else {
                length = file.length();
            }
            j2 = length + j2;
        }
        return j2;
    }

    public static final C5 t(Continuation continuation) {
        C5 c5;
        C5 c6;
        if (!(continuation instanceof O8)) {
            return new C5(1, continuation);
        }
        O8 o8 = (O8) continuation;
        o8.getClass();
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = O8.i;
            Object obj = atomicReferenceFieldUpdater.get(o8);
            C0248i0 c0248i0 = fr.g;
            c5 = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(o8, c0248i0);
                c6 = null;
                break;
            }
            if (obj instanceof C5) {
                if (atomicReferenceFieldUpdater.compareAndSet(o8, obj, c0248i0)) {
                    c6 = (C5) obj;
                    break;
                }
            } else if (obj != c0248i0 && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (c6 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C5.h;
            Object obj2 = atomicReferenceFieldUpdater2.get(c6);
            if (!(obj2 instanceof U6) || ((U6) obj2).d == null) {
                C5.g.set(c6, 536870911);
                atomicReferenceFieldUpdater2.set(c6, C0415o0.b);
                c5 = c6;
            } else {
                c6.l();
            }
            if (c5 != null) {
                return c5;
            }
        }
        return new C5(2, continuation);
    }

    public static String u(ContentResolver contentResolver, String str, String str2) {
        Cursor cursorQuery;
        int iIndexOf;
        String strSubstring = null;
        if (contentResolver == null || TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList = C0194g2.a;
        AbstractC0166f2.a.getClass();
        ArrayList arrayList2 = C0194g2.a;
        if (arrayList2 == null || arrayList2.size() != 0) {
            MatrixCursor matrixCursor = new MatrixCursor(new String[]{"_id", "featurename", "parameters", "lists"});
            synchronized (C0194g2.class) {
                try {
                    int size = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList2.get(i2);
                        i2++;
                        if (obj != null) {
                            throw new ClassCastException();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            int count = matrixCursor.getCount();
            cursorQuery = matrixCursor;
            if (count == 0) {
                matrixCursor.close();
                cursorQuery = null;
            }
        } else {
            cursorQuery = null;
        }
        if (cursorQuery == null && C0194g2.b != AppFeatureProviderUtils$CACHE_MODE.b) {
            cursorQuery = contentResolver.query(Uri.parse("content://com.oplus.customize.coreapp.configmanager.configprovider.AppFeatureProvider").buildUpon().appendPath("app_feature").build(), null, "featurename=?", new String[]{str}, null);
        }
        if (cursorQuery != null && cursorQuery.moveToFirst()) {
            do {
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("parameters"));
                if (string != null && !string.isEmpty()) {
                    String[] strArrSplit = string.split(";");
                    if (strArrSplit.length > 0) {
                        for (String str3 : strArrSplit) {
                            if (str3 != null && !str3.isEmpty() && (iIndexOf = str3.indexOf(":")) > 0 && str3.substring(0, iIndexOf).equals(str2)) {
                                strSubstring = str3.substring(iIndexOf + 1);
                                break;
                            }
                        }
                        if (strSubstring == null) {
                            break;
                        }
                        break;
                    }
                } else {
                    strSubstring = "";
                }
            } while (cursorQuery.moveToNext());
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return strSubstring;
    }

    public static final String v(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter("", "defaultValue");
        try {
            String str = SystemProperties.get(key, "");
            Intrinsics.checkNotNullExpressionValue(str, "{\n            SystemProp…, defaultValue)\n        }");
            return str;
        } catch (Exception e2) {
            Ze.a("ServiceInfoUtil", Intrinsics.stringPlus("getStringProperty: exception msg = ", e2.getMessage()));
            return "";
        }
    }

    public static double w(double[] dArr) {
        double[] dArrT = Hc.t(dArr, h);
        double dM = m(dArrT[0]);
        double dM2 = m(dArrT[1]);
        double dM3 = m(dArrT[2]);
        return Math.atan2(((dM + dM2) - (dM3 * 2.0d)) / 9.0d, ((((-12.0d) * dM2) + (dM * 11.0d)) + dM3) / 11.0d);
    }

    public static final Interpolator x(C0195g3 bezier) {
        Intrinsics.checkNotNullParameter(bezier, "bezier");
        float f2 = bezier.a;
        float f3 = bezier.b;
        float f4 = bezier.c;
        synchronized (m) {
            if (r != null && Intrinsics.areEqual(n, f2) && Intrinsics.areEqual(o, 0.0f) && Intrinsics.areEqual(p, f3) && Intrinsics.areEqual(q, f4)) {
                Interpolator interpolator = r;
                Intrinsics.checkNotNull(interpolator, "null cannot be cast to non-null type android.view.animation.Interpolator");
                return interpolator;
            }
            Interpolator interpolatorB = AbstractC0127di.b(f2, 0.0f, f3, f4);
            Intrinsics.checkNotNullExpressionValue(interpolatorB, "create(...)");
            n = Float.valueOf(f2);
            o = Float.valueOf(0.0f);
            p = Float.valueOf(f3);
            q = Float.valueOf(f4);
            r = interpolatorB;
            return interpolatorB;
        }
    }

    public static double y(double d2) {
        int i2;
        double dAbs = Math.abs(d2);
        double dMax = Math.max(0.0d, (27.13d * dAbs) / (400.0d - dAbs));
        if (d2 < 0.0d) {
            i2 = -1;
        } else {
            i2 = d2 == 0.0d ? 0 : 1;
        }
        return Math.pow(dMax, 2.380952380952381d) * ((double) i2);
    }

    public static boolean z(double d2) {
        return 0.0d <= d2 && d2 <= 100.0d;
    }

    public abstract boolean A();

    public abstract void E(C0693y c0693y, C0693y c0693y2);

    public abstract void F(C0693y c0693y, Thread thread);

    public abstract void L(boolean z);

    public abstract void M(boolean z);

    public abstract TransformationMethod Q(TransformationMethod transformationMethod);

    public abstract boolean i(AbstractFutureC0721z abstractFutureC0721z, C0609v c0609v);

    public abstract boolean j(AbstractFutureC0721z abstractFutureC0721z, Object obj, Object obj2);

    public abstract boolean k(AbstractFutureC0721z abstractFutureC0721z, C0693y c0693y, C0693y c0693y2);

    public abstract InputFilter[] s(InputFilter[] inputFilterArr);
}

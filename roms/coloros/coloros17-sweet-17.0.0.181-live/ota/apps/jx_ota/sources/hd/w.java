package hd;

import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes2.dex */
public final class w {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Uri f9699h = Uri.parse("content://com.oplus.romupdate.provider.db/update_list");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile w f9700i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9702b;
    public final long c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f9703e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public StatFs f9704f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9705g;

    /* JADX WARN: Code duplicated, block: B:67:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:83:0x00fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x010a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:? A[SYNTHETIC] */
    public w(Context context) throws Throwable {
        BufferedReader bufferedReader;
        FileReader fileReader;
        IOException e3;
        this.f9701a = context;
        if (this.f9704f == null) {
            this.f9704f = new StatFs(Environment.getDataDirectory().getAbsolutePath());
        }
        long blockSizeLong = this.f9704f.getBlockSizeLong() * this.f9704f.getBlockCountLong();
        this.c = blockSizeLong > 274877906944L ? 512L : blockSizeLong > 137438953472L ? 256L : blockSizeLong > 68719476736L ? 128L : blockSizeLong > 34359738368L ? 64L : blockSizeLong > 17179869184L ? 32L : 16L;
        String str = "/proc/devinfo/ufs";
        if (!new File("/proc/devinfo/ufs").exists()) {
            str = "/proc/devinfo/emmc";
            if (!new File("/proc/devinfo/emmc").exists()) {
                str = "";
            }
        }
        String strTrim = "default";
        if (!TextUtils.isEmpty(str)) {
            FileReader fileReader2 = null;
            try {
                try {
                    fileReader = new FileReader(str);
                    try {
                        bufferedReader = new BufferedReader(fileReader);
                        while (true) {
                            try {
                                try {
                                    String line = bufferedReader.readLine();
                                    if (line != null) {
                                        strTrim = line.split(":")[1];
                                    } else {
                                        try {
                                            break;
                                        } catch (IOException e10) {
                                            e10.printStackTrace();
                                            n8.l.e("StorageCheckUtil", "getFlashType: fr close fail ", e10);
                                        }
                                    }
                                } catch (IOException e11) {
                                    e3 = e11;
                                    e3.printStackTrace();
                                    if (fileReader != null) {
                                        try {
                                            fileReader.close();
                                        } catch (IOException e12) {
                                            e12.printStackTrace();
                                            n8.l.e("StorageCheckUtil", "getFlashType: fr close fail ", e12);
                                        }
                                    }
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    } else {
                                        strTrim = strTrim.trim();
                                        if (strTrim.equalsIgnoreCase("SKhynix")) {
                                            strTrim = "hynix";
                                        }
                                    }
                                    this.f9702b = strTrim;
                                    this.d = new ic.h(this.f9701a, 0).g("sys_flash_low_threshold", 0L);
                                    n8.l.c("StorageCheckUtil", "init mTotalDataSize: " + this.c + ", mFlashName: " + strTrim + ", mDataLowThreshold: " + n8.g.G(this.d));
                                }
                            } catch (Throwable th) {
                                th = th;
                                fileReader2 = fileReader;
                                if (fileReader2 != null) {
                                    try {
                                        fileReader2.close();
                                    } catch (IOException e13) {
                                        e13.printStackTrace();
                                        n8.l.e("StorageCheckUtil", "getFlashType: fr close fail ", e13);
                                    }
                                }
                                if (bufferedReader == null) {
                                    throw th;
                                }
                                try {
                                    bufferedReader.close();
                                    throw th;
                                } catch (IOException e14) {
                                    e14.printStackTrace();
                                    n8.l.e("StorageCheckUtil", "getFlashType: br close fail ", e14);
                                    throw th;
                                }
                            }
                        }
                        fileReader.close();
                        bufferedReader.close();
                    } catch (IOException e15) {
                        bufferedReader = null;
                        e3 = e15;
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader = null;
                        fileReader2 = fileReader;
                        if (fileReader2 != null) {
                            fileReader2.close();
                        }
                        if (bufferedReader == null) {
                            throw th;
                        }
                        bufferedReader.close();
                        throw th;
                    }
                } catch (IOException e16) {
                    e16.printStackTrace();
                    n8.l.e("StorageCheckUtil", "getFlashType: br close fail ", e16);
                }
            } catch (IOException e17) {
                fileReader = null;
                e3 = e17;
                bufferedReader = null;
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
                if (fileReader2 != null) {
                    fileReader2.close();
                }
                if (bufferedReader == null) {
                    throw th;
                }
                bufferedReader.close();
                throw th;
            }
            strTrim = strTrim.trim();
            if (strTrim.equalsIgnoreCase("SKhynix")) {
                strTrim = "hynix";
            }
        }
        this.f9702b = strTrim;
        this.d = new ic.h(this.f9701a, 0).g("sys_flash_low_threshold", 0L);
        n8.l.c("StorageCheckUtil", "init mTotalDataSize: " + this.c + ", mFlashName: " + strTrim + ", mDataLowThreshold: " + n8.g.G(this.d));
    }

    public static void a(w wVar) {
        n8.l.c("StorageCheckUtil", "checkDataLowThreshold: mDataLowThreshold: " + n8.g.G(wVar.d) + ", mDefaultLowThreshold: " + n8.g.G(wVar.f9703e));
        if (wVar.d <= 0) {
            long j2 = wVar.f9703e;
            if (j2 > 0) {
                wVar.d = j2;
            }
        }
        if (wVar.d > 0) {
            new ic.h(wVar.f9701a, 0).s("sys_flash_low_threshold", wVar.d);
        }
    }

    public static void b(w wVar, String str) {
        int next;
        String attributeValue;
        String attributeValue2;
        String str2 = wVar.f9702b;
        if (TextUtils.isEmpty(str)) {
            n8.l.d("StorageCheckUtil", "parserConfigXmlValue: xmlValue is null");
            return;
        }
        try {
            XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
            xmlPullParserNewPullParser.setInput(new StringReader(str));
            xmlPullParserNewPullParser.nextTag();
            String attributeValue3 = "";
            do {
                next = xmlPullParserNewPullParser.next();
                if (next == 2) {
                    String strTrim = xmlPullParserNewPullParser.getName().trim();
                    if ("flash".equals(strTrim)) {
                        attributeValue3 = xmlPullParserNewPullParser.getAttributeValue(null, "name");
                    } else if ("param".equals(strTrim) && (((!TextUtils.isEmpty(str2) && str2.equalsIgnoreCase(attributeValue3)) || "default".equalsIgnoreCase(attributeValue3)) && (attributeValue = xmlPullParserNewPullParser.getAttributeValue(null, "size")) != null)) {
                        if (wVar.c == Long.parseLong(attributeValue) && (attributeValue2 = xmlPullParserNewPullParser.getAttributeValue(null, "value")) != null) {
                            long j2 = Long.parseLong(attributeValue2);
                            if (!"default".equalsIgnoreCase(attributeValue3)) {
                                n8.l.c("StorageCheckUtil", "parserConfigXmlValue: find right low threshold:  " + j2 + " MB");
                                wVar.d = j2 * 1048576;
                                return;
                            }
                            wVar.f9703e = 1048576 * j2;
                            n8.l.c("StorageCheckUtil", "parserConfigXmlValue: find default low threshold:  " + j2 + " MB");
                        }
                    }
                } else if (next == 3 && "flash".equals(xmlPullParserNewPullParser.getName())) {
                    attributeValue3 = null;
                }
            } while (next != 1);
        } catch (Exception e3) {
            n8.l.e("StorageCheckUtil", "failed parsing ", e3);
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized w d(Context context) {
        try {
            if (f9700i == null) {
                synchronized (w.class) {
                    try {
                        if (f9700i == null) {
                            f9700i = new w(context.getApplicationContext());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f9700i;
    }

    public final long c() {
        long availableBlocksLong;
        if (this.f9704f == null) {
            this.f9704f = new StatFs(Environment.getDataDirectory().getAbsolutePath());
        }
        try {
            this.f9704f.restat(Environment.getDataDirectory().getAbsolutePath());
            availableBlocksLong = this.f9704f.getAvailableBlocksLong() * this.f9704f.getBlockSizeLong();
        } catch (Exception e3) {
            n8.l.e("StorageCheckUtil", "getDataFreeSpace: fail", e3);
            availableBlocksLong = -1;
        }
        if (availableBlocksLong <= 0) {
            n8.l.c("StorageCheckUtil", "getDataFreeSpace: fileStatsData is null!!!");
            availableBlocksLong = this.d + 629145600;
        }
        n8.l.c("StorageCheckUtil", "getDataFreeSpace: freeDataSpace: " + n8.g.G(availableBlocksLong));
        return availableBlocksLong;
    }
}

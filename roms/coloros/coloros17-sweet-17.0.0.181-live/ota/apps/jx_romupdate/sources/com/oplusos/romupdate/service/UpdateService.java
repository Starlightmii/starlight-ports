package com.oplusos.romupdate.service;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.RecoverySystem;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Xml;
import com.heytap.mcssdk.constant.b;
import com.oplusos.romupdate.UpdateApplication;
import com.oplusos.romupdate.utils.a;
import defpackage.a9;
import defpackage.bc;
import defpackage.eg;
import defpackage.f3;
import defpackage.g8;
import defpackage.i1;
import defpackage.j5;
import defpackage.k3;
import defpackage.nb;
import defpackage.rd;
import defpackage.yb;
import defpackage.ye;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.StringReader;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import okhttp3.Request;
import okhttp3.ResponseBody;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class UpdateService extends Service {
    public static final /* synthetic */ int h = 0;
    public boolean a;
    public UpgradeResult b;
    public UpdateService c;
    public String d;
    public boolean e;
    public bc f;
    public boolean g = false;

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static class DBRow {
        public byte[] mBinary;
        public int mIsOpen;
        public String mMd5;
        public String mName;
        public String mVersion;
        public String mXml;
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static class DecentralizeData {

        @rd("offset")
        public long mOffset;

        @rd("round")
        public long mRound;

        @rd("strategyVersion")
        public String mVer;

        public String toString() {
            StringBuilder sb = new StringBuilder("DecentralizeData{mOffset=");
            sb.append(this.mOffset);
            sb.append(", mRound=");
            sb.append(this.mRound);
            sb.append(", mVer='");
            return a9.f(sb, this.mVer, "'}");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static class DownInfo {

        @rd(b.x)
        private String mCode;

        @rd("newMd5")
        private String mNewMd5;

        @rd("oldMd5")
        private String mOldMd5;

        public void setCode(String str) {
            this.mCode = str;
        }

        public void setNewMd5(String str) {
            this.mNewMd5 = str;
        }

        public void setOldMd5(String str) {
            this.mOldMd5 = str;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static class DownResult {

        @rd("androidVersion")
        private String mAndroidVersion;

        @rd("imei")
        private String mImei;

        @rd("nvCarrier")
        private String mNvCarrier;

        @rd("osVersion")
        private String mOSVersion;

        @rd("operator")
        private String mOperator;

        @rd("otaVersion")
        private String mOtaVersion;

        @rd("productName")
        private String mProductName;

        @rd("romVersion")
        private String mRomVersion;

        @rd("size")
        private String mSize;

        @rd("sotaVersion")
        private String mSotaVersion;

        @rd("time")
        private long mTime;

        @rd("infos")
        public List<DownInfo> mInfos = new ArrayList();

        @rd("version")
        private String mVersion = "4";

        private void setInfos(Response response) {
            this.mSize = response.mSize;
            for (NewFilterInfo newFilterInfo : response.mInfos) {
                DownInfo downInfo = new DownInfo();
                downInfo.setCode(newFilterInfo.mCode);
                downInfo.setNewMd5(newFilterInfo.mMd5);
                downInfo.setOldMd5(newFilterInfo.mOldMd5);
                this.mInfos.add(downInfo);
            }
        }

        public void setProperties(Context context, Response response) {
            this.mImei = g8.l(context);
            this.mOtaVersion = g8.t();
            try {
                if (f3.c(context).e()) {
                    nb.a("UpdateService", "version = ".concat(eg.c(this.mOtaVersion)));
                } else {
                    nb.a("UpdateService", "OTA version = " + this.mOtaVersion);
                }
            } catch (Exception e) {
                nb.b("UpdateService", "get features failed: " + e);
            }
            this.mProductName = g8.x();
            this.mOSVersion = g8.s(context);
            this.mAndroidVersion = g8.i();
            this.mRomVersion = g8.g("ro.build.display.id", "");
            this.mOperator = g8.g("ro.oplus.pipeline.carrier", "");
            this.mTime = System.currentTimeMillis();
            this.mNvCarrier = g8.g("ro.build.oplus_nv_id", "");
            this.mSotaVersion = g8.g("persist.sys.oplus.sota_ver_curr", "");
            setInfos(response);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static class FilterInfo {

        @rd(b.x)
        private String mCode;

        @rd("md5")
        private String mMd5;

        public String getCode() {
            return this.mCode;
        }

        public String getMd5() {
            return this.mMd5;
        }

        public void setCode(String str) {
            this.mCode = str;
        }

        public void setMd5(String str) {
            this.mMd5 = str;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static class NewFilterInfo {

        @rd(b.x)
        public String mCode;

        @rd("fileName")
        public String mFileName;

        @rd("isTxt")
        public String mIsTxt;

        @rd("lastFileName")
        public String mLastFileName;

        @rd("md5")
        public String mMd5;

        @rd(b.b)
        public String mType;

        @rd("version")
        public String mVersion = "197001010000";

        @rd("pkgNames")
        public List<String> mPkgNames = new ArrayList();
        public boolean mIsInsert = true;
        public boolean mIsPatchSucess = true;
        public boolean mIsChecked = false;
        public String mOldMd5 = null;
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static class ReqList {

        @rd("androidVersion")
        private String mAndroidVersion;

        @rd("imei")
        private String mImei;

        @rd("language")
        private String mLanguage;

        @rd("mode")
        private String mMode;

        @rd("msgCode")
        private String mMsgCode;

        @rd("nvCarrier")
        private String mNvCarrier;

        @rd("osVersion")
        private String mOSVersion;

        @rd("operator")
        private String mOperator;

        @rd("otaVersion")
        private String mOtaVersion;

        @rd("productName")
        private String mProductName;

        @rd("pushVersion")
        private String mPushVersion;

        @rd("registrationId")
        private String mRegistrationId;

        @rd("romVersion")
        private String mRomVersion;

        @rd("sotaVersion")
        private String mSotaVersion;

        @rd("strategyVersion")
        private String mStrategyVersion;

        @rd("time")
        private long mTime;

        @rd(b.b)
        private String mType;

        @rd("infos")
        public List<FilterInfo> mInfos = new ArrayList();

        @rd("version")
        private String mVersion = "4";

        @rd("decentra")
        private String mDecentra = "1";

        @SuppressLint({"Range"})
        private void setInfos(Context context) {
            try {
                Cursor cursorQuery = context.getContentResolver().query(j5.a, new String[]{"filterName", "md5"}, null, null, null);
                while (cursorQuery != null) {
                    try {
                        if (!cursorQuery.moveToNext()) {
                            break;
                        }
                        FilterInfo filterInfo = new FilterInfo();
                        filterInfo.setCode(cursorQuery.getString(cursorQuery.getColumnIndex("filterName")));
                        filterInfo.setMd5(cursorQuery.getString(cursorQuery.getColumnIndex("md5")));
                        this.mInfos.add(filterInfo);
                    } catch (Throwable th) {
                        try {
                            cursorQuery.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                    nb.b("UpdateService", "database error" + e);
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Exception e) {
                nb.b("UpdateService", "database error" + e);
            }
        }

        public void setRequestProperties(Context context, String str) {
            this.mImei = g8.l(context);
            this.mOtaVersion = g8.t();
            try {
                if (f3.c(context).e()) {
                    nb.a("UpdateService", "version = ".concat(eg.c(this.mOtaVersion)));
                } else {
                    nb.a("UpdateService", "OTA version = " + this.mOtaVersion);
                }
            } catch (Exception e) {
                nb.b("UpdateService", "get request feature failed:" + e);
            }
            this.mProductName = g8.x();
            this.mOSVersion = g8.s(context);
            this.mAndroidVersion = g8.i();
            this.mRomVersion = g8.g("ro.build.display.id", "");
            this.mTime = System.currentTimeMillis();
            this.mOperator = g8.g("ro.oplus.pipeline.carrier", "");
            this.mRegistrationId = g8.A(context).getString("pref.register_id", "UNKNOWN");
            this.mType = "0";
            this.mMode = g8.r();
            this.mLanguage = Locale.getDefault().toLanguageTag();
            this.mNvCarrier = g8.g("ro.build.oplus_nv_id", "");
            setInfos(context);
            this.mStrategyVersion = g8.A(context).getString("check_cycle_strategy_version", null);
            this.mSotaVersion = g8.g("persist.sys.oplus.sota_ver_curr", "");
            this.mPushVersion = "1";
            this.mMsgCode = str;
        }

        public void setType(String str) {
            this.mType = str;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static class Response {

        @rd("decentralizeData")
        public DecentralizeData decentralizeData;

        @rd("infos")
        public List<NewFilterInfo> mInfos = new ArrayList();

        @rd("msg")
        public String mMsg;
        public byte[] mRar;

        @rd("size")
        public String mSize;

        @rd("url")
        public String mUrl;

        @rd("zipMd5")
        public String mZipMd5;

        @SuppressLint({"Range"})
        public void fillInfosFromDataBase(Context context) {
            try {
                Cursor cursorQuery = context.getContentResolver().query(j5.a, new String[]{"filterName", "md5"}, null, null, null);
                while (cursorQuery != null) {
                    try {
                        if (!cursorQuery.moveToNext()) {
                            break;
                        }
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex("filterName"));
                        List<NewFilterInfo> list = this.mInfos;
                        if (list != null) {
                            for (NewFilterInfo newFilterInfo : list) {
                                if (string != null && string.equals(newFilterInfo.mCode)) {
                                    newFilterInfo.mIsInsert = false;
                                    newFilterInfo.mOldMd5 = cursorQuery.getString(cursorQuery.getColumnIndex("md5"));
                                }
                            }
                        }
                    } catch (Throwable th) {
                        try {
                            cursorQuery.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                    nb.a("UpdateService", "query db error when fill infos to response:" + e);
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Exception e) {
                nb.a("UpdateService", "query db error when fill infos to response:" + e);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static class UpgradeInfo {

        @rd(b.x)
        private String mCode;

        @rd("newMd5")
        private String mNewMd5;

        @rd("oldMd5")
        private String mOldMd5;

        @rd("patchType")
        private String mPatchType;

        @rd("result")
        private int mResult = 1;

        @rd("errorType")
        private int mErrorType = 0;

        @rd("errorKey")
        private String mErrorKey = "default_error_key";

        public void setCode(String str) {
            this.mCode = str;
        }

        public void setErrorKey(String str) {
            this.mErrorKey = str;
        }

        public void setErrorType(int i) {
            this.mErrorType = i;
        }

        public void setNewMd5(String str) {
            this.mNewMd5 = str;
        }

        public void setOldMd5(String str) {
            this.mOldMd5 = str;
        }

        public void setResult(int i) {
            this.mResult = i;
        }

        public void setmPatchType(String str) {
            this.mPatchType = str;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static class UpgradeResult {

        @rd("androidVersion")
        private String mAndroidVersion;

        @rd("imei")
        private String mImei;

        @rd("nvCarrier")
        private String mNvCarrier;

        @rd("osVersion")
        private String mOSVersion;

        @rd("operator")
        private String mOperator;

        @rd("otaVersion")
        private String mOtaVersion;

        @rd("productName")
        private String mProductName;

        @rd("romVersion")
        private String mRomVersion;

        @rd("size")
        private String mSize;

        @rd("sotaVersion")
        private String mSotaVersion;

        @rd("time")
        private long mTime;

        @rd("infos")
        public List<UpgradeInfo> mInfos = new ArrayList();

        @rd("version")
        private String mVersion = "4";

        @rd("result")
        private int mResult = 1;

        @rd("errorType")
        private int mErrorType = 0;

        @rd("errorKey")
        private String mErrorKey = "default_error_key";

        private void setInfos(Response response) {
            List<NewFilterInfo> list;
            if (response == null || (list = response.mInfos) == null) {
                return;
            }
            this.mSize = response.mSize;
            for (NewFilterInfo newFilterInfo : list) {
                UpgradeInfo upgradeInfo = new UpgradeInfo();
                upgradeInfo.setCode(newFilterInfo.mCode);
                upgradeInfo.setNewMd5(newFilterInfo.mMd5);
                upgradeInfo.setOldMd5(newFilterInfo.mOldMd5);
                if ("1".equals(newFilterInfo.mType)) {
                    upgradeInfo.setmPatchType("ALL");
                } else if ("0".equals(newFilterInfo.mType)) {
                    upgradeInfo.setmPatchType("PATCH");
                }
                this.mInfos.add(upgradeInfo);
            }
        }

        public void clearInfos() {
            this.mInfos.clear();
        }

        public void setErrorKey(String str) {
            this.mErrorKey = str;
        }

        public void setErrorType(int i) {
            this.mErrorType = i;
        }

        public void setProperties(Context context, Response response) {
            this.mImei = g8.l(context);
            this.mOtaVersion = g8.t();
            try {
                if (f3.c(context).e()) {
                    nb.a("UpdateService", "version = ".concat(eg.c(this.mOtaVersion)));
                } else {
                    nb.a("UpdateService", "OTA version = " + this.mOtaVersion);
                }
            } catch (Exception e) {
                nb.b("UpdateService", "get feature failed:" + e);
            }
            this.mProductName = g8.x();
            this.mOSVersion = g8.s(context);
            this.mAndroidVersion = g8.i();
            this.mRomVersion = g8.g("ro.build.display.id", "");
            this.mOperator = g8.g("ro.oplus.pipeline.carrier", "");
            this.mTime = System.currentTimeMillis();
            this.mNvCarrier = g8.g("ro.build.oplus_nv_id", "");
            this.mSotaVersion = g8.g("persist.sys.oplus.sota_ver_curr", "");
            setInfos(response);
        }

        public void setResult(int i) {
            this.mResult = i;
        }
    }

    public static byte[] a(UpdateService updateService, File file) {
        updateService.getClass();
        byte[] byteArray = null;
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = fileInputStream.read(bArr);
                        if (i == -1) {
                            byteArray = byteArrayOutputStream.toByteArray();
                            byteArrayOutputStream.close();
                            fileInputStream.close();
                            return byteArray;
                        }
                        byteArrayOutputStream.write(bArr, 0, i);
                        try {
                            fileInputStream.close();
                        } catch (Throwable th) {
                            th.addSuppressed(th);
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                fileInputStream.close();
                throw th4;
            }
        } catch (IOException e) {
            nb.a("UpdateService", "file to byte failed:" + e);
            return byteArray;
        }
    }

    public static ArrayList b(UpdateService updateService, UpdateService updateService2, String str) {
        int next;
        updateService.getClass();
        if (str != null && !str.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            NewFilterInfo newFilterInfo = new NewFilterInfo();
            try {
                XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
                xmlPullParserNewPullParser.setInput(new StringReader(str));
                xmlPullParserNewPullParser.nextTag();
                boolean z = false;
                do {
                    next = xmlPullParserNewPullParser.next();
                    if (next == 2) {
                        String name = xmlPullParserNewPullParser.getName();
                        if ("zip_md5".equals(name)) {
                            String strNextText = xmlPullParserNewPullParser.nextText();
                            if (strNextText != null) {
                                updateService.d = strNextText;
                            }
                        } else if ("android_version".equals(name)) {
                            String strNextText2 = xmlPullParserNewPullParser.nextText();
                            if (strNextText2 != null && g8.i().equals(strNextText2)) {
                            }
                        } else if ("os_version".equals(name)) {
                            String strNextText3 = xmlPullParserNewPullParser.nextText();
                            if (strNextText3 != null && g8.s(updateService2).startsWith(strNextText3)) {
                            }
                        } else if ("ota_prefix".equals(name)) {
                            String strNextText4 = xmlPullParserNewPullParser.nextText();
                            if (strNextText4 != null && g8.t().startsWith(strNextText4)) {
                            }
                        } else if ("product_name".equals(name)) {
                            String strNextText5 = xmlPullParserNewPullParser.nextText();
                            if (strNextText5 != null && strNextText5.equals("ALL")) {
                                z = true;
                                break;
                                break;
                            }
                            String str2 = null;
                            while (strNextText5 != null && strNextText5 != "" && str2 != strNextText5) {
                                int iIndexOf = strNextText5.indexOf(44);
                                String strSubstring = iIndexOf > -1 ? strNextText5.substring(0, iIndexOf) : strNextText5;
                                strNextText5 = strNextText5.substring(iIndexOf + 1);
                                if (g8.x().equals(strSubstring)) {
                                    z = true;
                                    break;
                                }
                                str2 = strSubstring;
                            }
                        } else if ("code_name".equals(name)) {
                            String strNextText6 = xmlPullParserNewPullParser.nextText();
                            if (strNextText6 != null) {
                                newFilterInfo.mCode = strNextText6;
                            }
                        } else if ("code_md5".equals(name)) {
                            String strNextText7 = xmlPullParserNewPullParser.nextText();
                            if (strNextText7 != null) {
                                newFilterInfo.mMd5 = strNextText7;
                            }
                        } else if ("code_filename".equals(name)) {
                            String strNextText8 = xmlPullParserNewPullParser.nextText();
                            if (strNextText8 != null) {
                                newFilterInfo.mFileName = strNextText8;
                            }
                        } else if ("code_version".equals(name)) {
                            String strNextText9 = xmlPullParserNewPullParser.nextText();
                            if (strNextText9 != null) {
                                newFilterInfo.mVersion = strNextText9;
                            }
                        } else if ("code_is_text".equals(name)) {
                            String strNextText10 = xmlPullParserNewPullParser.nextText();
                            if (strNextText10 != null) {
                                newFilterInfo.mIsTxt = strNextText10;
                            }
                        } else if ("code_info".equals(name)) {
                            newFilterInfo.mType = "1";
                            if (newFilterInfo.mCode != null && z) {
                                arrayList.add(newFilterInfo);
                            }
                            newFilterInfo = new NewFilterInfo();
                            z = false;
                        }
                    }
                } while (next != 1);
                newFilterInfo.mType = "1";
                if (newFilterInfo.mCode != null && z) {
                    arrayList.add(newFilterInfo);
                }
                return arrayList;
            } catch (Exception e) {
                nb.d("UpdateService", "failed parsing " + e);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:84:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:88:0x0227  */
    /* JADX WARN: Code duplicated, block: B:90:0x022e  */
    /* JADX WARN: Instruction removed from duplicated block: B:84:0x01d2, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:87:0x01f2, please report this as an issue */
    public static boolean c(UpdateService updateService, List list, List list2) {
        boolean z;
        String string;
        String str;
        String str2;
        updateService.getClass();
        try {
            Cursor cursorQuery = updateService.c.getContentResolver().query(j5.a, new String[]{"filterName", "xml"}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        while (cursorQuery.moveToNext()) {
                            String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("filterName"));
                            if (list != null) {
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    NewFilterInfo newFilterInfo = (NewFilterInfo) it.next();
                                    if (string2 != null && string2.equals(newFilterInfo.mCode) && "0".equals(newFilterInfo.mType)) {
                                        String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("xml"));
                                        if (string3 == null) {
                                            nb.a("UpdateService", "acquire old xml from DB, result is null");
                                        }
                                        updateService.q(string3, newFilterInfo.mCode);
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    try {
                        cursorQuery.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Exception e) {
            nb.a("UpdateService", "exception occurs in gererateFileLists " + e.getMessage());
        }
        boolean z2 = true;
        for (int i = 0; i < list.size(); i++) {
            NewFilterInfo newFilterInfo2 = (NewFilterInfo) list.get(i);
            if (newFilterInfo2 != null && "0".equals(newFilterInfo2.mType) && newFilterInfo2.mLastFileName != null) {
                String str3 = newFilterInfo2.mCode;
                String str4 = newFilterInfo2.mFileName;
                if (str4 == null || str3 == null) {
                    z = false;
                } else {
                    String absolutePath = updateService.j().getAbsolutePath();
                    String strConcat = str4.concat("_new");
                    try {
                        StringBuilder sb = new StringBuilder();
                        sb.append(absolutePath);
                        String str5 = File.separator;
                        sb.append(str5);
                        sb.append(str3);
                        yb.p(sb.toString(), absolutePath + str5 + strConcat, absolutePath + str5 + str4);
                        z = true;
                    } catch (Exception e2) {
                        nb.b("UpdateService", "patch single list failed:" + e2);
                        z = false;
                    }
                    nb.a("UpdateService", "patch result=" + z + ", -- " + str3 + ", " + strConcat + ", " + str4);
                }
                newFilterInfo2.mIsPatchSucess = z;
                if (!z) {
                    nb.a("UpdateService", newFilterInfo2.mCode + " patch error");
                    UpgradeInfo upgradeInfo = (UpgradeInfo) list2.get(i);
                    upgradeInfo.mResult = 0;
                    upgradeInfo.setErrorType(2);
                    try {
                        Cursor cursorQuery2 = updateService.c.getContentResolver().query(j5.a, new String[]{"xml"}, "filterName=?", new String[]{newFilterInfo2.mCode}, null);
                        if (cursorQuery2 != null) {
                            try {
                                if (cursorQuery2.getCount() > 0) {
                                    cursorQuery2.moveToFirst();
                                    string = cursorQuery2.getString(cursorQuery2.getColumnIndex("xml"));
                                    cursorQuery2.close();
                                }
                                str = newFilterInfo2.mCode;
                                if (string == null) {
                                    updateService.i(str);
                                    nb.a("UpdateService", "delete " + newFilterInfo2.mCode + " from db");
                                    str2 = "patch error, it  returns null when read xml from db";
                                } else if (updateService.l(str)) {
                                    str2 = "patch error";
                                } else {
                                    str2 = "patch error, calMd5: " + updateService.b.mErrorKey;
                                    updateService.b.mErrorKey = "default_error_key";
                                    updateService.i(newFilterInfo2.mCode);
                                    nb.a("UpdateService", "delete " + newFilterInfo2.mCode + " from db");
                                }
                                upgradeInfo.setErrorKey(str2);
                                z2 = false;
                            } catch (Throwable th3) {
                                try {
                                    cursorQuery2.close();
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                }
                                throw th3;
                            }
                        }
                        if (cursorQuery2 != null) {
                            cursorQuery2.close();
                        }
                    } catch (Exception e3) {
                        nb.a("UpdateService", "query db xml content error:" + e3);
                    }
                    string = null;
                    str = newFilterInfo2.mCode;
                    if (string == null) {
                        updateService.i(str);
                        nb.a("UpdateService", "delete " + newFilterInfo2.mCode + " from db");
                        str2 = "patch error, it  returns null when read xml from db";
                    } else if (updateService.l(str)) {
                        str2 = "patch error, calMd5: " + updateService.b.mErrorKey;
                        updateService.b.mErrorKey = "default_error_key";
                        updateService.i(newFilterInfo2.mCode);
                        nb.a("UpdateService", "delete " + newFilterInfo2.mCode + " from db");
                    } else {
                        str2 = "patch error";
                    }
                    upgradeInfo.setErrorKey(str2);
                    z2 = false;
                }
            }
        }
        return z2;
    }

    public static void d(UpdateService updateService, Response response) {
        PackageManager packageManager;
        Bundle bundle;
        updateService.getClass();
        Intent intent = new Intent("oplus.intent.action.ROM_UPDATE_CONFIG_SUCCESS");
        ArrayList<String> arrayList = new ArrayList<>();
        for (NewFilterInfo newFilterInfo : response.mInfos) {
            String str = newFilterInfo.mCode;
            if (str != null && newFilterInfo.mIsPatchSucess && newFilterInfo.mIsChecked) {
                arrayList.add(str);
            }
        }
        intent.putStringArrayListExtra("ROM_UPDATE_CONFIG_LIST", arrayList);
        intent.setFlags(1073741824);
        if (!arrayList.isEmpty()) {
            updateService.getApplicationContext().sendBroadcast(intent, "oplus.permission.OPLUS_COMPONENT_SAFE");
            nb.a("UpdateService", "send the romupdate broadcast");
        }
        try {
            Thread.sleep(1000L);
        } catch (Exception unused) {
        }
        UpdateService updateService2 = updateService.c;
        List<NewFilterInfo> list = response.mInfos;
        if (updateService2 == null || list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        PackageManager packageManager2 = updateService2.getPackageManager();
        for (NewFilterInfo newFilterInfo2 : list) {
            if (!TextUtils.isEmpty(newFilterInfo2.mCode) && newFilterInfo2.mIsPatchSucess && newFilterInfo2.mIsChecked) {
                arrayList3.add(newFilterInfo2.mCode);
                List<String> list2 = newFilterInfo2.mPkgNames;
                if (list2 != null && !list2.isEmpty()) {
                    for (String str2 : newFilterInfo2.mPkgNames) {
                        if (!TextUtils.isEmpty(str2) && !"default".equals(str2) && !"android".equals(str2) && !arrayList2.contains(str2)) {
                            try {
                                ApplicationInfo applicationInfo = packageManager2.getApplicationInfo(str2, CpioConstants.C_IWUSR);
                                if (applicationInfo != null && (bundle = applicationInfo.metaData) != null) {
                                    String string = bundle.getString("rus_static_broadcast_biz_list");
                                    if (!TextUtils.isEmpty(string)) {
                                        String[] strArrSplit = string.split(",");
                                        if (strArrSplit.length != 0) {
                                            int length = strArrSplit.length;
                                            int i = 0;
                                            while (true) {
                                                if (i < length) {
                                                    packageManager = packageManager2;
                                                    try {
                                                        if (newFilterInfo2.mCode.equals(strArrSplit[i].trim()) && !arrayList2.contains(str2)) {
                                                            arrayList2.add(str2);
                                                            break;
                                                        } else {
                                                            i++;
                                                            packageManager2 = packageManager;
                                                        }
                                                    } catch (PackageManager.NameNotFoundException unused2) {
                                                    } catch (Exception e) {
                                                        e = e;
                                                        nb.b("UpdateService", "send static broadcast error:" + e.getMessage());
                                                    }
                                                }
                                            }
                                            packageManager2 = packageManager;
                                        }
                                    }
                                }
                            } catch (PackageManager.NameNotFoundException unused3) {
                            } catch (Exception e2) {
                                e = e2;
                                packageManager = packageManager2;
                            }
                            packageManager = packageManager2;
                            packageManager2 = packageManager;
                        }
                    }
                }
            }
        }
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            String str3 = (String) obj;
            ArrayList<String> arrayList4 = new ArrayList<>(arrayList3);
            Intent intent2 = new Intent("oplus.intent.action.ROM_UPDATE_CONFIG_SUCCESS");
            intent2.putStringArrayListExtra("ROM_UPDATE_CONFIG_LIST", arrayList4);
            intent2.setPackage(str3);
            updateService2.sendBroadcast(intent2, "oplus.permission.OPLUS_COMPONENT_SAFE");
            nb.a("UpdateService", "sendStaticBroadcastWithPkg: pkg:" + str3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0075  */
    /* JADX WARN: Code duplicated, block: B:78:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:93:0x024d  */
    /* JADX WARN: Instruction removed from duplicated block: B:78:0x01b8, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    public static boolean e(UpdateService updateService, List list, List list2) throws Throwable {
        int i;
        int i2;
        Throwable th;
        boolean z;
        updateService.getClass();
        int i3 = 1;
        boolean z2 = true;
        for (int i4 = 0; i4 < list.size(); i4 = i + 1) {
            NewFilterInfo newFilterInfo = (NewFilterInfo) list.get(i4);
            UpgradeInfo upgradeInfo = (UpgradeInfo) list2.get(i4);
            if (upgradeInfo.mResult == i3) {
                ContentValues contentValues = new ContentValues();
                if (newFilterInfo != null) {
                    if ("0".equals(newFilterInfo.mType)) {
                        newFilterInfo.mFileName = a9.f(new StringBuilder(), newFilterInfo.mFileName, "_new");
                    }
                    try {
                        i2 = i3;
                        try {
                            FileInputStream fileInputStream = new FileInputStream(new File(updateService.j(), newFilterInfo.mFileName));
                            try {
                                int iAvailable = fileInputStream.available();
                                byte[] bArr = new byte[iAvailable];
                                if (iAvailable == fileInputStream.read(bArr)) {
                                    try {
                                        if (updateService.m(bArr, newFilterInfo)) {
                                            z = i2;
                                        } else {
                                            z = 0;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        i = i4;
                                        try {
                                            fileInputStream.close();
                                        } catch (Throwable th3) {
                                            th.addSuppressed(th3);
                                        }
                                        throw th;
                                    }
                                } else {
                                    z = 0;
                                }
                                newFilterInfo.mIsChecked = z;
                                if (z == 0) {
                                    String str = "check md5 failed, calMd5 is: " + updateService.b.mErrorKey;
                                    nb.a("UpdateService", newFilterInfo.mCode + " : " + str);
                                    if (!"0".equals(newFilterInfo.mIsTxt) && !updateService.l(newFilterInfo.mCode)) {
                                        updateService.i(newFilterInfo.mCode);
                                        nb.a("UpdateService", "delete " + newFilterInfo.mCode + " from database");
                                    }
                                    updateService.b.mErrorKey = str;
                                    fileInputStream.close();
                                    i = i4;
                                } else {
                                    if ("sys_romupdate_frequency_config".equals(newFilterInfo.mCode)) {
                                        i = i4;
                                        try {
                                            FileInputStream fileInputStream2 = new FileInputStream(new File(updateService.j(), newFilterInfo.mFileName));
                                            try {
                                                updateService.n(fileInputStream2);
                                                fileInputStream2.close();
                                            } catch (Throwable th4) {
                                                try {
                                                    fileInputStream2.close();
                                                } catch (Throwable th5) {
                                                    th4.addSuppressed(th5);
                                                }
                                                throw th4;
                                            }
                                        } catch (Throwable th6) {
                                            th = th6;
                                            th = th;
                                            fileInputStream.close();
                                            throw th;
                                        }
                                    } else {
                                        i = i4;
                                    }
                                    String str2 = !"0".equals(newFilterInfo.mIsTxt) ? new String(bArr, "UTF-8") : null;
                                    try {
                                        fileInputStream.close();
                                        if (newFilterInfo.mIsPatchSucess) {
                                            String[] strArr = {newFilterInfo.mCode};
                                            contentValues.put("version", newFilterInfo.mVersion);
                                            contentValues.put("md5", newFilterInfo.mMd5);
                                            contentValues.put("filterName", newFilterInfo.mCode);
                                            if ("0".equals(newFilterInfo.mIsTxt)) {
                                                contentValues.put("binary", bArr);
                                            } else {
                                                contentValues.put("xml", str2);
                                            }
                                            if (newFilterInfo.mIsInsert) {
                                                contentValues.put("isOpen", Integer.valueOf(i2));
                                                try {
                                                    updateService.c.getContentResolver().insert(j5.a, contentValues);
                                                    if (!g8.c(updateService.c, newFilterInfo.mCode, bArr)) {
                                                        updateService.b.mErrorKey = "new xml not match file content in database";
                                                        String str3 = updateService.b.mErrorKey;
                                                        updateService.i(newFilterInfo.mCode);
                                                        nb.a("UpdateService", str3);
                                                        nb.a("UpdateService", "delete " + newFilterInfo.mCode + " from database");
                                                    }
                                                } catch (Exception e) {
                                                    nb.a("UpdateService", "insert databases error " + newFilterInfo.mCode + " :" + e);
                                                    updateService.b.mErrorKey = "insert databases error ";
                                                }
                                            } else {
                                                try {
                                                    updateService.c.getContentResolver().update(j5.a, contentValues, "filterName=?", strArr);
                                                    if (!g8.c(updateService.c, newFilterInfo.mCode, bArr)) {
                                                        updateService.b.mErrorKey = "new xml not match file content in database";
                                                        String str4 = updateService.b.mErrorKey;
                                                        updateService.i(newFilterInfo.mCode);
                                                        nb.a("UpdateService", str4);
                                                        nb.a("UpdateService", "delete " + newFilterInfo.mCode + " from database");
                                                    }
                                                } catch (Exception e2) {
                                                    nb.a("UpdateService", "update databases error " + newFilterInfo.mCode + "  :" + e2);
                                                    updateService.b.mErrorKey = "update databases error ";
                                                }
                                            }
                                        }
                                        i3 = i2;
                                    } catch (IOException e3) {
                                        e = e3;
                                        nb.a("UpdateService", "update item io exception: " + newFilterInfo.mCode + "  reason:" + e);
                                    }
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                i = i4;
                            }
                        } catch (IOException e4) {
                            e = e4;
                            i = i4;
                            nb.a("UpdateService", "update item io exception: " + newFilterInfo.mCode + "  reason:" + e);
                            String str5 = updateService.b.mErrorKey;
                            upgradeInfo.mResult = 0;
                            i3 = i2;
                            upgradeInfo.setErrorType(i3);
                            upgradeInfo.setErrorKey(str5);
                            updateService.b.mErrorKey = "default_error_key";
                            z2 = false;
                        }
                    } catch (IOException e5) {
                        e = e5;
                        i2 = i3;
                    }
                    String str6 = updateService.b.mErrorKey;
                    upgradeInfo.mResult = 0;
                    i3 = i2;
                    upgradeInfo.setErrorType(i3);
                    upgradeInfo.setErrorKey(str6);
                    updateService.b.mErrorKey = "default_error_key";
                    z2 = false;
                } else {
                    z2 = z2;
                    i = i4;
                }
                z2 = z2;
            } else {
                z2 = z2;
                i = i4;
                z2 = z2;
            }
        }
        return z2;
    }

    public static void f(UpdateService updateService) {
        updateService.getClass();
        if ("1".equals(g8.r())) {
            return;
        }
        String strJ = eg.j(updateService.b);
        eg.f(strJ);
        String strB = a.b(updateService.c, f3.c(updateService.c).d("com.oplus.romupdate.url") + "Upgrade_Result", strJ, "NOT_QUERY");
        StringBuilder sb = new StringBuilder("upgrade upload response: ");
        sb.append(strB);
        nb.a("UpdateService", sb.toString());
        if (TextUtils.isEmpty(strB) || !strB.contains("SUCCEED")) {
            g8.J(updateService.c, "pref.history_update_result_a", strJ);
        }
    }

    public static boolean g(UpdateService updateService, File file) {
        updateService.getClass();
        boolean z = false;
        if (!file.exists()) {
            nb.d("UpdateService", "verifyZipPacakge fail for non-exist file " + file);
            return false;
        }
        File file2 = new File("/system_ext/etc/security/orescerts.zip");
        if (!file2.exists()) {
            nb.a("UpdateService", "verifyZipPacakge success for non-exist file");
            return true;
        }
        try {
            RecoverySystem.verifyPackage(file, null, file2);
            z = true;
        } catch (IOException e) {
            nb.b("UpdateService", "verifyPackage failed:" + e);
        } catch (GeneralSecurityException e2) {
            nb.b("UpdateService", "verifyPackage security failed:" + e2);
        }
        nb.a("UpdateService", "verifyZipPacakge result = " + z);
        return z;
    }

    public static boolean h(File file) {
        boolean z;
        if (file != null) {
            if (file.isDirectory()) {
                z = true;
                for (File file2 : file.listFiles()) {
                    z = z && h(file2);
                }
            } else {
                z = true;
            }
            if (!z || !file.delete()) {
                return false;
            }
        }
        return true;
    }

    public final void i(String str) {
        try {
            this.c.getContentResolver().delete(j5.a, "filterName=?", new String[]{str});
        } catch (Exception e) {
            nb.a("UpdateService", "delete database item error during deleteDatabaseItem:" + e);
        }
    }

    public final File j() {
        return this.c.getDir("updatezip", 0);
    }

    public final boolean k(byte[] bArr, String str) {
        if (bArr == null || str == null) {
            return false;
        }
        String strB = eg.b(bArr);
        boolean zEquals = str.equals(strB);
        nb.a("UpdateService", "zipMd5 is : ".concat(str));
        nb.a("UpdateService", "calMd5 is : " + strB);
        if (!zEquals) {
            this.b.mErrorKey = "" + strB;
        }
        return zEquals;
    }

    public final boolean l(String str) {
        try {
            Cursor cursorQuery = this.c.getContentResolver().query(j5.a, new String[]{"xml", "md5"}, "filterName=?", new String[]{str}, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        cursorQuery.moveToFirst();
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex("xml"));
                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("md5"));
                        String strB = null;
                        if (string != null) {
                            try {
                                strB = eg.b(string.getBytes("utf-8"));
                            } catch (UnsupportedEncodingException e) {
                                nb.a("Utils", "encoding wong in calBufMd5");
                                e.printStackTrace();
                            }
                        }
                        if (string != null) {
                            if (string2 != null) {
                                if (!string2.equals(strB)) {
                                }
                            }
                        }
                        this.b.mErrorKey = strB;
                        cursorQuery.close();
                        return false;
                    }
                } catch (Throwable th) {
                    try {
                        cursorQuery.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            if (cursorQuery == null) {
                return true;
            }
            cursorQuery.close();
            return true;
        } catch (Exception e2) {
            nb.a("UpdateService", "query error when check old database item:" + e2);
            return true;
        }
    }

    public final boolean m(byte[] bArr, NewFilterInfo newFilterInfo) {
        if (newFilterInfo.mMd5 == null) {
            return false;
        }
        String strB = eg.b(bArr);
        boolean zEquals = newFilterInfo.mMd5.equals(strB);
        nb.a("UpdateService", "filetername: " + newFilterInfo.mCode + " romote md5: " + newFilterInfo.mMd5);
        nb.a("UpdateService", "filetername: " + newFilterInfo.mCode + " local  md5: " + strB);
        if (!zEquals) {
            nb.b("UpdateService", "code: " + newFilterInfo.mCode + " md5 check failed! remote: " + newFilterInfo.mMd5 + " local: " + strB);
            UpgradeResult upgradeResult = this.b;
            StringBuilder sb = new StringBuilder("");
            sb.append(strB);
            upgradeResult.mErrorKey = sb.toString();
        }
        return zEquals;
    }

    public final void n(FileInputStream fileInputStream) {
        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
        try {
            xmlPullParserNewPullParser.setInput(fileInputStream, "UTF-8");
            int eventType = xmlPullParserNewPullParser.getEventType();
            while (true) {
                int i = 1;
                if (eventType == 1) {
                    return;
                }
                if (eventType == 2) {
                    String name = xmlPullParserNewPullParser.getName();
                    if ("frequency_per_day".equals(name)) {
                        String strNextText = xmlPullParserNewPullParser.nextText();
                        if (strNextText != null) {
                            UpdateService updateService = this.c;
                            int i2 = Integer.parseInt(strNextText);
                            if (i2 >= 1 && i2 <= 24) {
                                i = i2;
                            }
                            g8.A(updateService).edit().putInt("pref.update_frequency", i).apply();
                        }
                        nb.c("UpdateService", "config frequency: " + strNextText);
                    } else if ("ShortSelfKillSwitch".equals(name)) {
                        String strNextText2 = xmlPullParserNewPullParser.nextText();
                        if (!TextUtils.isEmpty(strNextText2)) {
                            p(strNextText2);
                        }
                    }
                }
                eventType = xmlPullParserNewPullParser.next();
            }
        } catch (Exception e) {
            nb.b("UpdateService", "xml parser error" + e);
        }
    }

    public final boolean o(byte[] bArr) {
        try {
            String canonicalPath = j().getCanonicalPath();
            if (canonicalPath == null || bArr == null) {
                return true;
            }
            try {
                ZipInputStream zipInputStream = new ZipInputStream(new ByteArrayInputStream(bArr));
                while (true) {
                    try {
                        ZipEntry nextEntry = zipInputStream.getNextEntry();
                        if (nextEntry == null) {
                            zipInputStream.close();
                            return true;
                        }
                        if (nextEntry.isDirectory()) {
                            zipInputStream.closeEntry();
                        } else {
                            String name = new File(nextEntry.getName()).getName();
                            StringBuilder sb = new StringBuilder();
                            sb.append(canonicalPath);
                            String str = File.separator;
                            sb.append(str);
                            File file = new File(sb.toString());
                            if (!file.exists() && !file.mkdirs()) {
                                zipInputStream.close();
                                return false;
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream(new File(canonicalPath + str + name));
                            try {
                                byte[] bArr2 = new byte[4096];
                                while (true) {
                                    int i = zipInputStream.read(bArr2, 0, 4096);
                                    if (i == -1) {
                                        break;
                                    }
                                    fileOutputStream.write(bArr2, 0, i);
                                    try {
                                        zipInputStream.close();
                                    } catch (Throwable th) {
                                        th.addSuppressed(th);
                                    }
                                    throw th;
                                }
                                fileOutputStream.close();
                                zipInputStream.closeEntry();
                            } catch (Throwable th2) {
                                try {
                                    fileOutputStream.close();
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                }
                                throw th2;
                            }
                        }
                    } catch (Throwable th4) {
                        zipInputStream.close();
                        throw th4;
                    }
                    nb.b("UpdateService", "unzip failed:" + e);
                    return false;
                }
            } catch (IOException e) {
                nb.b("UpdateService", "unzip failed:" + e);
                return false;
            }
        } catch (IOException e2) {
            nb.a("UpdateService", "IO exception" + e2);
            return false;
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        nb.a("UpdateService", "updateservice oncreate");
        this.c = this;
        this.b = new UpgradeResult();
        this.f = bc.f(this.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        String stringExtra;
        String stringExtra2;
        ye.k(this.c);
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (intent != null && !this.g) {
            this.g = intent.getBooleanExtra("limit_rus_update", false);
        }
        if (this.g) {
            nb.a("UpdateService", "sota update, not self update now.");
            ye.e("com.oplus.romupdate.broadcast.rom_update_filter_check", false);
            ye.e("com.oplusos.romupdate.post_romupdate", false);
            return 2;
        }
        if (intent != null) {
            this.a = intent.getBooleanExtra("force_update", false);
            nb.a("UpdateService", "onStartCommand action:" + intent.getAction());
        }
        if (intent != null) {
            if ("oplus.intent.action.RUS_OTA_UPGRADE_WORK".equals(intent.getAction())) {
                ye.b(this.c, "oplus.intent.action.RUS_OTA_UPGRADE_WORK");
                ye.e("oplus.intent.action.RUS_OTA_UPGRADE_WORK", true);
                try {
                    eg.g(this.c);
                    return 2;
                } finally {
                    ye.e("oplus.intent.action.RUS_OTA_UPGRADE_WORK", false);
                }
            }
        }
        if (intent != null && "com.oplusos.romupdate.pre_romupdate".equals(intent.getAction())) {
            UpdateApplication.a(this.c, "RomUpdatePreromTask");
            new RomUpdatePreromTask(this, objArr2 == true ? 1 : 0).execute(new Void[0]);
            return 2;
        }
        if (intent != null) {
            stringExtra = intent.getStringExtra("query_mode");
            stringExtra2 = intent.getStringExtra("msg_code");
        } else {
            stringExtra = "";
            stringExtra2 = "";
        }
        if (TextUtils.isEmpty(stringExtra)) {
            stringExtra = "unknown";
        }
        if (intent != null && "com.oplusos.romupdate.post_romupdate".equals(intent.getAction())) {
            this.e = true;
            stringExtra = "pre_post";
        }
        if (!this.a && !this.e) {
            UpdateService updateService = this.c;
            boolean z2 = System.currentTimeMillis() - g8.q(updateService, "pref.rom_update_filter_task_time") <= 1200000;
            g8.I(updateService, "pref.rom_update_filter_task_time", System.currentTimeMillis());
            if (z2) {
                nb.a("UpdateService", "change too frequent while not force! return in a interval");
                ye.e("com.oplus.romupdate.broadcast.rom_update_filter_check", false);
                return 2;
            }
        }
        UpdateApplication.a(this.c, "RomUpdateFilterTask");
        new RomUpdateFilterTask(this, objArr == true ? 1 : 0).execute(stringExtra, stringExtra2);
        return 2;
    }

    public final void p(String str) {
        boolean z = true;
        boolean z2 = g8.A(this.c).getBoolean("short_self_kill_switch", true);
        nb.a("Utils", "get short delay: return=" + z2);
        if (!TextUtils.isEmpty(str)) {
            try {
                if (Integer.parseInt(str) == 0) {
                    z = false;
                }
            } catch (NumberFormatException e) {
                nb.b("UpdateService", "parse ShortSelfKillSwitch value error: " + e);
                return;
            }
        }
        nb.c("UpdateService", "config short delay: " + z + " (value: " + str + ")");
        if (z2 != z) {
            g8.A(this.c).edit().putBoolean("short_self_kill_switch", z).apply();
            ye.k(this.c);
        }
    }

    public final void q(String str, String str2) {
        File file = new File(getDir("updatezip", 0), str2);
        if (str == null) {
            return;
        }
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), "UTF-8"));
            try {
                bufferedWriter.write(str, 0, str.length());
                bufferedWriter.close();
            } catch (Throwable th) {
                try {
                    bufferedWriter.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            nb.a("UpdateService", "write file error occurs when writing " + str2 + " :" + e);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public class RomUpdatePreromTask extends AsyncTask<Void, Void, Void> {
        private RomUpdatePreromTask() {
        }

        private boolean compatEncrypt() {
            try {
                i1 i1VarJ = i1.j();
                UpdateService updateService = UpdateService.this;
                int i = UpdateService.h;
                String path = updateService.j().getPath();
                i1VarJ.getClass();
                if (!i1.g(path, "AES/CBC/PKCS5Padding")) {
                    nb.a("UpdateService", "decrypt error");
                    UpdateService.this.b.mErrorKey = "decrypt error";
                    return false;
                }
                if (UpdateService.g(UpdateService.this, new File(UpdateService.this.j(), "temp_res"))) {
                    return true;
                }
                nb.a("UpdateService", "src zip verification fail");
                UpdateService.this.b.mErrorKey = "verification fail";
                return false;
            } catch (Exception e) {
                nb.b("UpdateService", "compat encrypt failed:" + e.getMessage());
                return false;
            }
        }

        @Override // android.os.AsyncTask
        public Void doInBackground(Void... voidArr) {
            Response response = new Response();
            UpdateService updateService = UpdateService.this;
            updateService.b.setProperties(updateService.c, response);
            if (!eg.d(UpdateService.this.c)) {
                nb.a("UpdateService", "db is not empty, return");
                UpdateService.this.b.mErrorKey = "RUS already update";
                return null;
            }
            i1 i1VarJ = i1.j();
            String path = UpdateService.this.j().getPath();
            i1VarJ.getClass();
            if (!i1.g(path, "AES/CTR/NoPadding")) {
                nb.a("UpdateService", "decrypt error");
                UpdateService.this.b.mErrorKey = "decrypt error";
                return null;
            }
            try {
                File file = new File(UpdateService.this.j(), "temp_res");
                if (!UpdateService.g(UpdateService.this, file)) {
                    nb.a("UpdateService", "try to compat encrypt.");
                    if (!compatEncrypt()) {
                        nb.a("UpdateService", "src zip verification fail");
                        UpdateService.this.b.mErrorKey = "verification fail";
                        return null;
                    }
                }
                if (!UpdateService.this.o(UpdateService.a(UpdateService.this, file))) {
                    nb.a("UpdateService", "preset zip: unzip error");
                    UpdateService.this.b.mErrorKey = "pre_zip unzip error";
                    UpdateService.h(UpdateService.this.j());
                    return null;
                }
                byte[] bArrA = UpdateService.a(UpdateService.this, new File(UpdateService.this.j(), "infos.xml"));
                String str = bArrA != null ? new String(bArrA) : null;
                UpdateService updateService2 = UpdateService.this;
                ArrayList arrayListB = UpdateService.b(updateService2, updateService2.c, str);
                if (arrayListB == null) {
                    nb.a("UpdateService", "version does not match");
                    UpdateService.this.b.mErrorKey = "version does not match";
                    UpdateService.h(UpdateService.this.j());
                    return null;
                }
                File[] fileArrListFiles = new File(UpdateService.this.j(), "").listFiles();
                if (fileArrListFiles != null) {
                    for (File file2 : fileArrListFiles) {
                        if (file2.getName().contains(ArchiveStreamFactory.ZIP)) {
                            byte[] bArrA2 = UpdateService.a(UpdateService.this, file2);
                            String str2 = UpdateService.this.d;
                            if (str2 != null && str2.equals(eg.b(bArrA2))) {
                                if (!UpdateService.this.o(bArrA2)) {
                                    nb.a("UpdateService", "target zip: unzip error");
                                    UpdateService.this.b.mErrorKey = "target_zip unzip error";
                                    UpdateService.h(UpdateService.this.j());
                                    return null;
                                }
                            }
                            nb.a("UpdateService", "zip md5 does not match");
                            UpdateService.this.b.mErrorKey = "zip_md5 does not match";
                            UpdateService.h(UpdateService.this.j());
                            return null;
                        }
                    }
                }
                response.mInfos = arrayListB;
                UpdateService updateService3 = UpdateService.this;
                updateService3.b.setProperties(updateService3.c, response);
                UpdateService updateService4 = UpdateService.this;
                if (!UpdateService.e(updateService4, arrayListB, updateService4.b.mInfos)) {
                    nb.a("UpdateService", "pre_rom update database error occurs");
                    UpdateService.this.b.mErrorKey = "update database error occurs";
                }
                UpdateService.h(UpdateService.this.j());
                UpdateService.d(UpdateService.this, response);
                ye.f(UpdateService.this.c, 0);
                g8.A(UpdateService.this.c).edit().putInt("wait_times", 0).apply();
                return null;
            } catch (Exception e) {
                nb.b("UpdateService", "unzip prerom file failed:" + e);
                return null;
            }
        }

        @Override // android.os.AsyncTask
        public void onCancelled(Void r3) {
            nb.a("UpdateService", "RomUpdatePreromTask cancelled");
            UpdateService.this.b.clearInfos();
            UpdateApplication.b(UpdateService.this.c);
            UpdateService updateService = UpdateService.this.c;
            ye.e("com.oplus.romupdate.pre_romupdate", false);
            super.onCancelled(r3);
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Void r7) {
            super.onPostExecute(r7);
            if (!"default_error_key".equals(UpdateService.this.b.mErrorKey)) {
                UpdateService.this.b.mResult = 0;
                UpdateService.this.b.mErrorType |= 8;
            }
            if (!"RUS already update".equals(UpdateService.this.b.mErrorKey)) {
                UpdateService updateService = UpdateService.this;
                String str = updateService.b.mErrorKey;
                List<UpgradeInfo> list = updateService.b.mInfos;
                if (list == null || list.size() == 0) {
                    updateService.b.mResult = 2;
                    UpgradeInfo upgradeInfo = new UpgradeInfo();
                    upgradeInfo.setCode("pre_rom_error");
                    upgradeInfo.setResult(2);
                    upgradeInfo.setmPatchType("ALL");
                    upgradeInfo.setErrorKey(str);
                    upgradeInfo.setErrorType(8);
                    updateService.b.mInfos.add(upgradeInfo);
                } else {
                    Iterator<UpgradeInfo> it = updateService.b.mInfos.iterator();
                    while (it.hasNext()) {
                        it.next().mResult += 2;
                    }
                    updateService.b.mResult += 2;
                }
                String strJ = eg.j(UpdateService.this.b);
                eg.f(strJ);
                g8.J(UpdateService.this.c, "pref.prerom_update_result", strJ);
            }
            UpdateService.this.b.clearInfos();
            UpdateApplication.b(UpdateService.this.c);
            UpdateService updateService2 = UpdateService.this.c;
            ye.e("com.oplus.romupdate.pre_romupdate", false);
        }

        public /* synthetic */ RomUpdatePreromTask(UpdateService updateService, int i) {
            this();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public class RomUpdateFilterTask extends AsyncTask<String, String, Void> {
        boolean mSetAlarm;

        private RomUpdateFilterTask() {
            this.mSetAlarm = false;
        }

        /* JADX WARN: Code duplicated, block: B:101:0x0367  */
        /* JADX WARN: Code duplicated, block: B:105:0x0380  */
        /* JADX WARN: Code duplicated, block: B:107:0x0387  */
        /* JADX WARN: Code duplicated, block: B:109:0x038c  */
        /* JADX WARN: Code duplicated, block: B:112:0x03bf A[Catch: Exception -> 0x03c7, TryCatch #12 {Exception -> 0x03c7, blocks: (B:110:0x039c, B:112:0x03bf, B:115:0x03cb), top: B:292:0x039c }] */
        /* JADX WARN: Code duplicated, block: B:115:0x03cb A[Catch: Exception -> 0x03c7, TRY_LEAVE, TryCatch #12 {Exception -> 0x03c7, blocks: (B:110:0x039c, B:112:0x03bf, B:115:0x03cb), top: B:292:0x039c }] */
        /* JADX WARN: Code duplicated, block: B:121:0x040d  */
        /* JADX WARN: Code duplicated, block: B:124:0x0415  */
        /* JADX WARN: Code duplicated, block: B:126:0x041d  */
        /* JADX WARN: Code duplicated, block: B:128:0x0436  */
        /* JADX WARN: Code duplicated, block: B:130:0x0462  */
        /* JADX WARN: Code duplicated, block: B:132:0x0467  */
        /* JADX WARN: Code duplicated, block: B:133:0x047c  */
        /* JADX WARN: Code duplicated, block: B:136:0x048c  */
        /* JADX WARN: Code duplicated, block: B:138:0x0498  */
        /* JADX WARN: Code duplicated, block: B:146:0x04ae  */
        /* JADX WARN: Code duplicated, block: B:158:0x04fa A[Catch: Exception -> 0x0535, TryCatch #6 {Exception -> 0x0535, blocks: (B:156:0x04f2, B:158:0x04fa, B:161:0x0501, B:162:0x0507, B:164:0x050d, B:166:0x051b), top: B:280:0x04f2 }] */
        /* JADX WARN: Code duplicated, block: B:164:0x050d A[Catch: Exception -> 0x0535, TryCatch #6 {Exception -> 0x0535, blocks: (B:156:0x04f2, B:158:0x04fa, B:161:0x0501, B:162:0x0507, B:164:0x050d, B:166:0x051b), top: B:280:0x04f2 }] */
        /* JADX WARN: Code duplicated, block: B:172:0x054b  */
        /* JADX WARN: Code duplicated, block: B:187:0x05c2  */
        /* JADX WARN: Code duplicated, block: B:195:0x05f8 A[Catch: all -> 0x0609, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x0609, blocks: (B:195:0x05f8, B:203:0x060d, B:205:0x0613, B:206:0x0619, B:208:0x0634, B:209:0x0646, B:211:0x064e, B:218:0x0659, B:247:0x0765, B:248:0x077c), top: B:279:0x05f6, outer: #14 }] */
        /* JADX WARN: Code duplicated, block: B:197:0x0601 A[Catch: Exception -> 0x0606, TRY_ENTER, TRY_LEAVE, TryCatch #14 {Exception -> 0x0606, blocks: (B:185:0x05be, B:197:0x0601, B:219:0x0662, B:255:0x078d, B:254:0x078a, B:192:0x05ea, B:188:0x05c4, B:190:0x05d2, B:251:0x0785, B:195:0x05f8, B:203:0x060d, B:205:0x0613, B:206:0x0619, B:208:0x0634, B:209:0x0646, B:211:0x064e, B:218:0x0659, B:247:0x0765, B:248:0x077c), top: B:296:0x05be, inners: #3, #4, #5 }] */
        /* JADX WARN: Code duplicated, block: B:203:0x060d A[Catch: all -> 0x0609, TRY_ENTER, TryCatch #5 {all -> 0x0609, blocks: (B:195:0x05f8, B:203:0x060d, B:205:0x0613, B:206:0x0619, B:208:0x0634, B:209:0x0646, B:211:0x064e, B:218:0x0659, B:247:0x0765, B:248:0x077c), top: B:279:0x05f6, outer: #14 }] */
        /* JADX WARN: Code duplicated, block: B:205:0x0613 A[Catch: all -> 0x0609, TryCatch #5 {all -> 0x0609, blocks: (B:195:0x05f8, B:203:0x060d, B:205:0x0613, B:206:0x0619, B:208:0x0634, B:209:0x0646, B:211:0x064e, B:218:0x0659, B:247:0x0765, B:248:0x077c), top: B:279:0x05f6, outer: #14 }] */
        /* JADX WARN: Code duplicated, block: B:206:0x0619 A[Catch: all -> 0x0609, TryCatch #5 {all -> 0x0609, blocks: (B:195:0x05f8, B:203:0x060d, B:205:0x0613, B:206:0x0619, B:208:0x0634, B:209:0x0646, B:211:0x064e, B:218:0x0659, B:247:0x0765, B:248:0x077c), top: B:279:0x05f6, outer: #14 }] */
        /* JADX WARN: Code duplicated, block: B:208:0x0634 A[Catch: all -> 0x0609, TryCatch #5 {all -> 0x0609, blocks: (B:195:0x05f8, B:203:0x060d, B:205:0x0613, B:206:0x0619, B:208:0x0634, B:209:0x0646, B:211:0x064e, B:218:0x0659, B:247:0x0765, B:248:0x077c), top: B:279:0x05f6, outer: #14 }] */
        /* JADX WARN: Code duplicated, block: B:209:0x0646 A[Catch: all -> 0x0609, TryCatch #5 {all -> 0x0609, blocks: (B:195:0x05f8, B:203:0x060d, B:205:0x0613, B:206:0x0619, B:208:0x0634, B:209:0x0646, B:211:0x064e, B:218:0x0659, B:247:0x0765, B:248:0x077c), top: B:279:0x05f6, outer: #14 }] */
        /* JADX WARN: Code duplicated, block: B:215:0x0654  */
        /* JADX WARN: Code duplicated, block: B:247:0x0765 A[Catch: all -> 0x0609, TRY_ENTER, TryCatch #5 {all -> 0x0609, blocks: (B:195:0x05f8, B:203:0x060d, B:205:0x0613, B:206:0x0619, B:208:0x0634, B:209:0x0646, B:211:0x064e, B:218:0x0659, B:247:0x0765, B:248:0x077c), top: B:279:0x05f6, outer: #14 }] */
        /* JADX WARN: Code duplicated, block: B:248:0x077c A[Catch: all -> 0x0609, TRY_LEAVE, TryCatch #5 {all -> 0x0609, blocks: (B:195:0x05f8, B:203:0x060d, B:205:0x0613, B:206:0x0619, B:208:0x0634, B:209:0x0646, B:211:0x064e, B:218:0x0659, B:247:0x0765, B:248:0x077c), top: B:279:0x05f6, outer: #14 }] */
        /* JADX WARN: Code duplicated, block: B:294:0x036f A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:305:0x051b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:307:0x0507 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:43:0x0117 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:47:0x0145 A[Catch: Exception -> 0x0183, TRY_LEAVE, TryCatch #16 {Exception -> 0x0183, blocks: (B:44:0x0119, B:45:0x013f, B:47:0x0145), top: B:299:0x0119 }] */
        /* JADX WARN: Code duplicated, block: B:53:0x01ad  */
        /* JADX WARN: Code duplicated, block: B:54:0x01b1  */
        /* JADX WARN: Code duplicated, block: B:56:0x01d7  */
        /* JADX WARN: Code duplicated, block: B:59:0x01fc  */
        /* JADX WARN: Code duplicated, block: B:61:0x021e  */
        /* JADX WARN: Code duplicated, block: B:63:0x0224  */
        /* JADX WARN: Code duplicated, block: B:66:0x0234  */
        /* JADX WARN: Code duplicated, block: B:68:0x0244  */
        /* JADX WARN: Code duplicated, block: B:69:0x024a  */
        /* JADX WARN: Code duplicated, block: B:71:0x0265  */
        /* JADX WARN: Code duplicated, block: B:75:0x0274  */
        /* JADX WARN: Code duplicated, block: B:78:0x02ab  */
        /* JADX WARN: Code duplicated, block: B:81:0x02d2  */
        /* JADX WARN: Code duplicated, block: B:83:0x02f4  */
        /* JADX WARN: Code duplicated, block: B:85:0x02fa  */
        /* JADX WARN: Code duplicated, block: B:88:0x0306  */
        /* JADX WARN: Code duplicated, block: B:91:0x030e  */
        /* JADX WARN: Code duplicated, block: B:93:0x0312  */
        /* JADX WARN: Code duplicated, block: B:96:0x0351  */
        /* JADX WARN: Code duplicated, block: B:98:0x035e  */
        /* JADX WARN: Instruction removed from duplicated block: B:128:0x0436, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:206:0x0619, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:208:0x0634, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:247:0x0765, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:54:0x01b1, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:56:0x01d7, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:59:0x01fc, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:69:0x024a, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:78:0x02ab, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:81:0x02d2, please report this as an issue */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v10 */
        /* JADX WARN: Type inference failed for: r11v11 */
        /* JADX WARN: Type inference failed for: r11v12 */
        /* JADX WARN: Type inference failed for: r11v13 */
        /* JADX WARN: Type inference failed for: r11v2 */
        /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r11v4 */
        /* JADX WARN: Type inference failed for: r11v5 */
        /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r4v38 */
        /* JADX WARN: Type inference failed for: r4v42 */
        /* JADX WARN: Type inference failed for: r4v43 */
        /* JADX WARN: Type inference failed for: r4v44 */
        /* JADX WARN: Type inference failed for: r7v32, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r7v33 */
        /* JADX WARN: Type inference failed for: r7v34, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r7v35 */
        /* JADX WARN: Type inference failed for: r7v36 */
        /* JADX WARN: Type inference failed for: r7v44 */
        @Override // android.os.AsyncTask
        public Void doInBackground(String... strArr) throws Throwable {
            int i;
            int i2;
            boolean z;
            int i3;
            int size;
            UpdateService updateService;
            String str;
            String strB;
            String strB2;
            String strB3;
            String str2;
            String strB4;
            String str3;
            String strB5;
            String strB6;
            int i4;
            UpdateService updateService2;
            String strB7;
            String strB8;
            String str4;
            UpdateService updateService3;
            String strB9;
            Response response;
            DecentralizeData decentralizeData;
            CharSequence charSequence;
            ?? r11;
            String str5;
            long j;
            UpdateService updateService4;
            List<NewFilterInfo> list;
            okhttp3.Response responseExecute;
            ResponseBody responseBodyBody;
            byte[] bArrBytes;
            int iCode;
            boolean zK;
            boolean z2;
            UpgradeResult upgradeResult;
            ArrayList arrayListC;
            Iterator<NewFilterInfo> it;
            NewFilterInfo next;
            NetworkInfo networkInfo;
            UpdateService updateService5;
            boolean z3;
            int i5;
            int i6;
            UpdateService updateService6;
            UpdateService updateService7;
            ?? r7;
            String strB10;
            Iterator it2;
            ContentValues contentValues;
            ?? r4 = "NOT_QUERY";
            String str6 = "pref.history_download_result_a";
            bc bcVar = UpdateService.this.f;
            synchronized (bcVar.e) {
                bcVar.b = true;
            }
            eg.i(UpdateService.this.c, "update");
            UpdateService updateService8 = UpdateService.this;
            updateService8.getClass();
            str6 = "xml";
            String[] strArr2 = {"filterName", "isOpen", "version", "xml", "binary", "md5"};
            HashMap map = new HashMap();
            try {
                i = 0;
                try {
                    Cursor cursorQuery = updateService8.c.getContentResolver().query(j5.a, strArr2, null, null, null);
                    i2 = 0;
                    while (cursorQuery != null) {
                        try {
                            try {
                                if (!cursorQuery.moveToNext()) {
                                    break;
                                }
                                DBRow dBRow = new DBRow();
                                str6 = str6;
                                try {
                                    dBRow.mName = cursorQuery.getString(cursorQuery.getColumnIndex("filterName"));
                                    dBRow.mVersion = cursorQuery.getString(cursorQuery.getColumnIndex("version"));
                                    dBRow.mXml = cursorQuery.getString(cursorQuery.getColumnIndex("xml"));
                                    dBRow.mIsOpen = cursorQuery.getInt(cursorQuery.getColumnIndex("isOpen"));
                                    dBRow.mBinary = cursorQuery.getBlob(cursorQuery.getColumnIndex("binary"));
                                    dBRow.mMd5 = cursorQuery.getString(cursorQuery.getColumnIndex("md5"));
                                    i2++;
                                    map.put(dBRow.mName, dBRow);
                                    str6 = str6;
                                } catch (Throwable th) {
                                    th = th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                str6 = str6;
                            }
                            Throwable th3 = th;
                            try {
                                cursorQuery.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        } catch (Exception e) {
                            e = e;
                            nb.a("UpdateService", "query db error when removing duplicated rows:" + e);
                            z = true;
                            i3 = i2;
                            size = map.size();
                            boolean z4 = z;
                            nb.a("UpdateService", "parseDb while cursorCount:" + i3 + " mapCount:" + size);
                            if (size != i3) {
                                try {
                                    updateService8.c.getContentResolver().delete(j5.a, null, null);
                                    new ContentValues().put("seq", Integer.valueOf(i));
                                    it2 = map.entrySet().iterator();
                                    contentValues = new ContentValues();
                                    while (it2.hasNext()) {
                                        DBRow dBRow2 = (DBRow) ((Map.Entry) it2.next()).getValue();
                                        contentValues.put("filterName", dBRow2.mName);
                                        contentValues.put("version", dBRow2.mVersion);
                                        contentValues.put("isOpen", Integer.valueOf(dBRow2.mIsOpen));
                                        contentValues.put("xml", dBRow2.mXml);
                                        contentValues.put("binary", dBRow2.mBinary);
                                        contentValues.put("md5", dBRow2.mMd5);
                                        updateService8.c.getContentResolver().insert(j5.a, contentValues);
                                        contentValues.clear();
                                    }
                                } catch (Exception e2) {
                                    nb.a("UpdateService", "delete db data error:" + e2);
                                }
                            }
                            updateService = UpdateService.this;
                            updateService.getClass();
                            if ("1".equals(g8.r())) {
                                str3 = str6;
                            } else {
                                str = f3.c(updateService.c).d("com.oplus.romupdate.url") + "Upgrade_Result";
                                strB = g8.B(updateService.c, "pref.history_update_result_b", null);
                                if (strB != null) {
                                    nb.a("UpdateService", "history_result_B upgrade upload response: " + a.b(updateService.c, str, strB, "NOT_QUERY"));
                                    g8.E(updateService.c, "pref.history_update_result_b");
                                }
                                strB2 = g8.B(updateService.c, "pref.history_update_result_a", null);
                                if (strB2 != null) {
                                    strB8 = a.b(updateService.c, str, strB2, "NOT_QUERY");
                                    nb.a("UpdateService", "history_result_A upgrade upload response: " + strB8);
                                    g8.E(updateService.c, "pref.history_update_result_a");
                                    if (TextUtils.isEmpty(strB8)) {
                                        g8.J(updateService.c, "pref.history_update_result_b", strB2);
                                    } else {
                                        g8.J(updateService.c, "pref.history_update_result_b", strB2);
                                    }
                                }
                                strB3 = g8.B(updateService.c, "pref.prerom_update_result", null);
                                if (strB3 != null) {
                                    i4 = g8.A(updateService.c).getInt("pref.prerom_flag_upload_times", i);
                                    updateService2 = updateService.c;
                                    if (i4 > 2) {
                                        g8.E(updateService2, "pref.prerom_update_result");
                                    } else {
                                        strB7 = a.b(updateService2, str, strB3, "NOT_QUERY");
                                        nb.a("UpdateService", "pre_rom upgrade upload response: " + strB7);
                                        if (TextUtils.isEmpty(strB7)) {
                                            g8.A(updateService.c).edit().putInt("pref.prerom_flag_upload_times", i4).apply();
                                        } else {
                                            g8.A(updateService.c).edit().putInt("pref.prerom_flag_upload_times", i4).apply();
                                        }
                                    }
                                }
                                str2 = f3.c(updateService.c).d("com.oplus.romupdate.url") + "Download_Result";
                                strB4 = g8.B(updateService.c, "pref.history_download_result_b", null);
                                if (strB4 != null) {
                                    nb.a("UpdateService", "history_result_B download upload response: " + a.b(updateService.c, str2, strB4, "NOT_QUERY"));
                                    g8.E(updateService.c, "pref.history_download_result_b");
                                }
                                str3 = str6;
                                strB5 = g8.B(updateService.c, str3, null);
                                if (strB5 != null) {
                                    strB6 = a.b(updateService.c, str2, strB5, "NOT_QUERY");
                                    nb.a("UpdateService", "history_result_A download upload response: " + strB6);
                                    g8.E(updateService.c, str3);
                                    if (TextUtils.isEmpty(strB6)) {
                                        g8.J(updateService.c, "pref.history_download_result_b", strB5);
                                    } else {
                                        g8.J(updateService.c, "pref.history_download_result_b", strB5);
                                    }
                                }
                            }
                            String str7 = strArr.length > 0 ? strArr[0] : "unknown";
                            if (strArr.length > 1) {
                                str4 = "";
                            } else {
                                str4 = "";
                            }
                            updateService3 = UpdateService.this;
                            updateService3.getClass();
                            ReqList reqList = new ReqList();
                            reqList.setRequestProperties(updateService3.c, str4);
                            String strJ = eg.j(reqList);
                            eg.f(strJ);
                            strB9 = a.b(updateService3.c, f3.c(updateService3.c).d("com.oplus.romupdate.url") + "Query_Update", strJ, str7);
                            if (!updateService3.a) {
                                g8.H(updateService3.getApplicationContext(), System.currentTimeMillis());
                            }
                            if (strB9 != null) {
                                eg.f(strB9);
                            }
                            if (TextUtils.isEmpty(strB9)) {
                                nb.a("UpdateService", "update query response str is null");
                                return null;
                            }
                            try {
                                response = (Response) new bc(1).d(strB9, Response.class);
                                if (response == null) {
                                    nb.c("UpdateService", "parser error gson when parsing update query response from server");
                                    return null;
                                }
                                decentralizeData = response.decentralizeData;
                                if (decentralizeData != null) {
                                    updateService7 = UpdateService.this.c;
                                    r7 = "check_cycle_round";
                                    try {
                                        strB10 = g8.B(updateService7, "check_cycle_strategy_version", null);
                                        nb.a("Utils", "decentralizeData=" + decentralizeData + ", curVer=" + strB10);
                                        if (decentralizeData.mVer.equals(strB10)) {
                                            nb.a("Utils", "save ver, not update");
                                            r11 = "NOT_QUERY";
                                            charSequence = "SUCCEED";
                                            r4 = r4;
                                            r7 = r7;
                                        } else {
                                            nb.a("Utils", "saveServerCheckCycleData: update cycle check");
                                            g8.J(updateService7, "check_cycle_strategy_version", decentralizeData.mVer);
                                            r11 = "NOT_QUERY";
                                            charSequence = "SUCCEED";
                                            try {
                                                g8.I(updateService7, "check_cycle_offset", decentralizeData.mOffset);
                                                long j2 = decentralizeData.mRound;
                                                g8.I(updateService7, "check_cycle_round", j2);
                                                r7 = 1;
                                                ye.i(UpdateService.this.c, true);
                                                r4 = j2;
                                                r11 = r11;
                                            } catch (Exception e3) {
                                                e = e3;
                                                e.printStackTrace();
                                                nb.b("Utils", "saveServerCheckCycleData: " + e.getMessage());
                                                g8.F(updateService7, "check_cycle_strategy_version");
                                                g8.F(updateService7, "check_cycle_offset");
                                                g8.F(updateService7, r7);
                                            }
                                        }
                                    } catch (Exception e4) {
                                        e = e4;
                                        r11 = r4;
                                        charSequence = "SUCCEED";
                                    }
                                } else {
                                    charSequence = "SUCCEED";
                                    r11 = "NOT_QUERY";
                                }
                                str5 = response.mMsg;
                                if (str5 != null) {
                                    if (str5.equals("wait to zip")) {
                                        nb.a("UpdateService", "server is ziping");
                                        updateService5 = UpdateService.this;
                                        z3 = updateService5.e;
                                        i5 = g8.A(updateService5.c).getInt("wait_times", 0);
                                        if (i5 < 3) {
                                            i6 = i5 + 1;
                                            nb.a("UpdateService", "try for waitzip:" + i6);
                                            g8.A(updateService5.c).edit().putInt("wait_times", i6).apply();
                                            updateService6 = updateService5.c;
                                            if (z3) {
                                                ye.f(updateService6, i6);
                                            } else {
                                                ye.g(updateService6, System.currentTimeMillis() + 1800000, "client_auto", "");
                                                nb.a("UpdateService", "set next parser alarm in 30 mins");
                                            }
                                        } else {
                                            nb.a("UpdateService", "had try too many times for waitzip! set NextAlarm");
                                            ye.j(updateService5.c);
                                        }
                                        this.mSetAlarm = true;
                                        return null;
                                    }
                                    if (response.mMsg.equals("no new version")) {
                                        nb.a("UpdateService", "no new version, don't need to update");
                                        return null;
                                    }
                                }
                                try {
                                    j = Long.parseLong(response.mSize);
                                } catch (NumberFormatException unused) {
                                    j = 102401;
                                }
                                updateService4 = UpdateService.this;
                                if (!updateService4.e) {
                                }
                                UpdateService updateService9 = UpdateService.this;
                                updateService9.e = false;
                                g8.A(updateService9.c).edit().putInt("wait_times", 0).apply();
                                UpdateService updateService10 = UpdateService.this;
                                updateService10.getClass();
                                try {
                                    arrayListC = updateService10.f.c();
                                    if (arrayListC != null) {
                                        it = response.mInfos.iterator();
                                        while (it.hasNext()) {
                                            next = it.next();
                                            if (arrayListC.contains(next.mCode)) {
                                                it.remove();
                                                nb.a("UpdateService", "remove it update:" + next.mCode);
                                            }
                                        }
                                    }
                                } catch (Exception e5) {
                                    nb.b("UpdateService", "filter has ex:" + e5);
                                }
                                list = response.mInfos;
                                if (list != null) {
                                }
                                nb.a("UpdateService", "filter sota config and other infos not need update, return.");
                                return null;
                            } catch (Exception e6) {
                                nb.c("UpdateService", "parser error gson when parsing update query response from server:" + e6);
                                return null;
                            }
                        }
                    }
                    str6 = str6;
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    z = false;
                } catch (Exception e7) {
                    e = e7;
                    i2 = i;
                    nb.a("UpdateService", "query db error when removing duplicated rows:" + e);
                    z = true;
                    i3 = i2;
                    size = map.size();
                    boolean z5 = z;
                    nb.a("UpdateService", "parseDb while cursorCount:" + i3 + " mapCount:" + size);
                    if (size != i3) {
                        updateService8.c.getContentResolver().delete(j5.a, null, null);
                        new ContentValues().put("seq", Integer.valueOf(i));
                        it2 = map.entrySet().iterator();
                        contentValues = new ContentValues();
                        while (it2.hasNext()) {
                            DBRow dBRow3 = (DBRow) ((Map.Entry) it2.next()).getValue();
                            contentValues.put("filterName", dBRow3.mName);
                            contentValues.put("version", dBRow3.mVersion);
                            contentValues.put("isOpen", Integer.valueOf(dBRow3.mIsOpen));
                            contentValues.put("xml", dBRow3.mXml);
                            contentValues.put("binary", dBRow3.mBinary);
                            contentValues.put("md5", dBRow3.mMd5);
                            updateService8.c.getContentResolver().insert(j5.a, contentValues);
                            contentValues.clear();
                        }
                    }
                    updateService = UpdateService.this;
                    updateService.getClass();
                    if ("1".equals(g8.r())) {
                        str3 = str6;
                    } else {
                        str = f3.c(updateService.c).d("com.oplus.romupdate.url") + "Upgrade_Result";
                        strB = g8.B(updateService.c, "pref.history_update_result_b", null);
                        if (strB != null) {
                            nb.a("UpdateService", "history_result_B upgrade upload response: " + a.b(updateService.c, str, strB, "NOT_QUERY"));
                            g8.E(updateService.c, "pref.history_update_result_b");
                        }
                        strB2 = g8.B(updateService.c, "pref.history_update_result_a", null);
                        if (strB2 != null) {
                            strB8 = a.b(updateService.c, str, strB2, "NOT_QUERY");
                            nb.a("UpdateService", "history_result_A upgrade upload response: " + strB8);
                            g8.E(updateService.c, "pref.history_update_result_a");
                            if (TextUtils.isEmpty(strB8)) {
                                g8.J(updateService.c, "pref.history_update_result_b", strB2);
                            } else {
                                g8.J(updateService.c, "pref.history_update_result_b", strB2);
                            }
                        }
                        strB3 = g8.B(updateService.c, "pref.prerom_update_result", null);
                        if (strB3 != null) {
                            i4 = g8.A(updateService.c).getInt("pref.prerom_flag_upload_times", i);
                            updateService2 = updateService.c;
                            if (i4 > 2) {
                                g8.E(updateService2, "pref.prerom_update_result");
                            } else {
                                strB7 = a.b(updateService2, str, strB3, "NOT_QUERY");
                                nb.a("UpdateService", "pre_rom upgrade upload response: " + strB7);
                                if (TextUtils.isEmpty(strB7)) {
                                    g8.A(updateService.c).edit().putInt("pref.prerom_flag_upload_times", i4).apply();
                                } else {
                                    g8.A(updateService.c).edit().putInt("pref.prerom_flag_upload_times", i4).apply();
                                }
                            }
                        }
                        str2 = f3.c(updateService.c).d("com.oplus.romupdate.url") + "Download_Result";
                        strB4 = g8.B(updateService.c, "pref.history_download_result_b", null);
                        if (strB4 != null) {
                            nb.a("UpdateService", "history_result_B download upload response: " + a.b(updateService.c, str2, strB4, "NOT_QUERY"));
                            g8.E(updateService.c, "pref.history_download_result_b");
                        }
                        str3 = str6;
                        strB5 = g8.B(updateService.c, str3, null);
                        if (strB5 != null) {
                            strB6 = a.b(updateService.c, str2, strB5, "NOT_QUERY");
                            nb.a("UpdateService", "history_result_A download upload response: " + strB6);
                            g8.E(updateService.c, str3);
                            if (TextUtils.isEmpty(strB6)) {
                                g8.J(updateService.c, "pref.history_download_result_b", strB5);
                            } else {
                                g8.J(updateService.c, "pref.history_download_result_b", strB5);
                            }
                        }
                    }
                    if (strArr.length > 0) {
                    }
                    if (strArr.length > 1) {
                        str4 = "";
                    } else {
                        str4 = "";
                    }
                    updateService3 = UpdateService.this;
                    updateService3.getClass();
                    ReqList reqList2 = new ReqList();
                    reqList2.setRequestProperties(updateService3.c, str4);
                    String strJ2 = eg.j(reqList2);
                    eg.f(strJ2);
                    strB9 = a.b(updateService3.c, f3.c(updateService3.c).d("com.oplus.romupdate.url") + "Query_Update", strJ2, str7);
                    if (!updateService3.a) {
                        g8.H(updateService3.getApplicationContext(), System.currentTimeMillis());
                    }
                    if (strB9 != null) {
                        eg.f(strB9);
                    }
                    if (TextUtils.isEmpty(strB9)) {
                        nb.a("UpdateService", "update query response str is null");
                        return null;
                    }
                    response = (Response) new bc(1).d(strB9, Response.class);
                    if (response == null) {
                        nb.c("UpdateService", "parser error gson when parsing update query response from server");
                        return null;
                    }
                    decentralizeData = response.decentralizeData;
                    if (decentralizeData != null) {
                        updateService7 = UpdateService.this.c;
                        r7 = "check_cycle_round";
                        strB10 = g8.B(updateService7, "check_cycle_strategy_version", null);
                        nb.a("Utils", "decentralizeData=" + decentralizeData + ", curVer=" + strB10);
                        if (decentralizeData.mVer.equals(strB10)) {
                            nb.a("Utils", "save ver, not update");
                            r11 = "NOT_QUERY";
                            charSequence = "SUCCEED";
                            r4 = r4;
                            r7 = r7;
                        } else {
                            nb.a("Utils", "saveServerCheckCycleData: update cycle check");
                            g8.J(updateService7, "check_cycle_strategy_version", decentralizeData.mVer);
                            r11 = "NOT_QUERY";
                            charSequence = "SUCCEED";
                            g8.I(updateService7, "check_cycle_offset", decentralizeData.mOffset);
                            long j3 = decentralizeData.mRound;
                            g8.I(updateService7, "check_cycle_round", j3);
                            r7 = 1;
                            ye.i(UpdateService.this.c, true);
                            r4 = j3;
                            r11 = r11;
                        }
                    } else {
                        charSequence = "SUCCEED";
                        r11 = "NOT_QUERY";
                    }
                    str5 = response.mMsg;
                    if (str5 != null) {
                        if (str5.equals("wait to zip")) {
                            nb.a("UpdateService", "server is ziping");
                            updateService5 = UpdateService.this;
                            z3 = updateService5.e;
                            i5 = g8.A(updateService5.c).getInt("wait_times", 0);
                            if (i5 < 3) {
                                i6 = i5 + 1;
                                nb.a("UpdateService", "try for waitzip:" + i6);
                                g8.A(updateService5.c).edit().putInt("wait_times", i6).apply();
                                updateService6 = updateService5.c;
                                if (z3) {
                                    ye.f(updateService6, i6);
                                } else {
                                    ye.g(updateService6, System.currentTimeMillis() + 1800000, "client_auto", "");
                                    nb.a("UpdateService", "set next parser alarm in 30 mins");
                                }
                            } else {
                                nb.a("UpdateService", "had try too many times for waitzip! set NextAlarm");
                                ye.j(updateService5.c);
                            }
                            this.mSetAlarm = true;
                            return null;
                        }
                        if (response.mMsg.equals("no new version")) {
                            nb.a("UpdateService", "no new version, don't need to update");
                            return null;
                        }
                    }
                    j = Long.parseLong(response.mSize);
                    updateService4 = UpdateService.this;
                    if (!updateService4.e) {
                    }
                    UpdateService updateService11 = UpdateService.this;
                    updateService11.e = false;
                    g8.A(updateService11.c).edit().putInt("wait_times", 0).apply();
                    UpdateService updateService12 = UpdateService.this;
                    updateService12.getClass();
                    arrayListC = updateService12.f.c();
                    if (arrayListC != null) {
                        it = response.mInfos.iterator();
                        while (it.hasNext()) {
                            next = it.next();
                            if (arrayListC.contains(next.mCode)) {
                                it.remove();
                                nb.a("UpdateService", "remove it update:" + next.mCode);
                            }
                        }
                    }
                    list = response.mInfos;
                    if (list != null) {
                    }
                    nb.a("UpdateService", "filter sota config and other infos not need update, return.");
                    return null;
                }
            } catch (Exception e8) {
                e = e8;
                i = 0;
            }
            i3 = i2;
            size = map.size();
            boolean z6 = z;
            nb.a("UpdateService", "parseDb while cursorCount:" + i3 + " mapCount:" + size);
            if (size != i3 && !z6) {
                updateService8.c.getContentResolver().delete(j5.a, null, null);
                new ContentValues().put("seq", Integer.valueOf(i));
                it2 = map.entrySet().iterator();
                contentValues = new ContentValues();
                while (it2.hasNext()) {
                    DBRow dBRow4 = (DBRow) ((Map.Entry) it2.next()).getValue();
                    contentValues.put("filterName", dBRow4.mName);
                    contentValues.put("version", dBRow4.mVersion);
                    contentValues.put("isOpen", Integer.valueOf(dBRow4.mIsOpen));
                    contentValues.put("xml", dBRow4.mXml);
                    contentValues.put("binary", dBRow4.mBinary);
                    contentValues.put("md5", dBRow4.mMd5);
                    updateService8.c.getContentResolver().insert(j5.a, contentValues);
                    contentValues.clear();
                }
            }
            updateService = UpdateService.this;
            updateService.getClass();
            if ("1".equals(g8.r())) {
                str3 = str6;
            } else {
                str = f3.c(updateService.c).d("com.oplus.romupdate.url") + "Upgrade_Result";
                strB = g8.B(updateService.c, "pref.history_update_result_b", null);
                if (strB != null) {
                    nb.a("UpdateService", "history_result_B upgrade upload response: " + a.b(updateService.c, str, strB, "NOT_QUERY"));
                    g8.E(updateService.c, "pref.history_update_result_b");
                }
                strB2 = g8.B(updateService.c, "pref.history_update_result_a", null);
                if (strB2 != null) {
                    strB8 = a.b(updateService.c, str, strB2, "NOT_QUERY");
                    nb.a("UpdateService", "history_result_A upgrade upload response: " + strB8);
                    g8.E(updateService.c, "pref.history_update_result_a");
                    if (TextUtils.isEmpty(strB8) || !strB8.contains("SUCCEED")) {
                        g8.J(updateService.c, "pref.history_update_result_b", strB2);
                    }
                }
                strB3 = g8.B(updateService.c, "pref.prerom_update_result", null);
                if (strB3 != null) {
                    i4 = g8.A(updateService.c).getInt("pref.prerom_flag_upload_times", i);
                    updateService2 = updateService.c;
                    if (i4 > 2) {
                        g8.E(updateService2, "pref.prerom_update_result");
                    } else {
                        strB7 = a.b(updateService2, str, strB3, "NOT_QUERY");
                        nb.a("UpdateService", "pre_rom upgrade upload response: " + strB7);
                        if (TextUtils.isEmpty(strB7) || !strB7.contains("SUCCEED")) {
                            g8.A(updateService.c).edit().putInt("pref.prerom_flag_upload_times", i4).apply();
                        } else {
                            g8.E(updateService.c, "pref.prerom_update_result");
                        }
                    }
                }
                str2 = f3.c(updateService.c).d("com.oplus.romupdate.url") + "Download_Result";
                strB4 = g8.B(updateService.c, "pref.history_download_result_b", null);
                if (strB4 != null) {
                    nb.a("UpdateService", "history_result_B download upload response: " + a.b(updateService.c, str2, strB4, "NOT_QUERY"));
                    g8.E(updateService.c, "pref.history_download_result_b");
                }
                str3 = str6;
                strB5 = g8.B(updateService.c, str3, null);
                if (strB5 != null) {
                    strB6 = a.b(updateService.c, str2, strB5, "NOT_QUERY");
                    nb.a("UpdateService", "history_result_A download upload response: " + strB6);
                    g8.E(updateService.c, str3);
                    if (TextUtils.isEmpty(strB6) || !strB6.contains("SUCCEED")) {
                        g8.J(updateService.c, "pref.history_download_result_b", strB5);
                    }
                }
            }
            if (strArr.length > 0) {
            }
            if (strArr.length > 1 || (str4 = strArr[1]) == null) {
                str4 = "";
            }
            updateService3 = UpdateService.this;
            updateService3.getClass();
            ReqList reqList3 = new ReqList();
            reqList3.setRequestProperties(updateService3.c, str4);
            String strJ3 = eg.j(reqList3);
            eg.f(strJ3);
            strB9 = a.b(updateService3.c, f3.c(updateService3.c).d("com.oplus.romupdate.url") + "Query_Update", strJ3, str7);
            if (!updateService3.a) {
                g8.H(updateService3.getApplicationContext(), System.currentTimeMillis());
            }
            if (strB9 != null) {
                eg.f(strB9);
            }
            if (TextUtils.isEmpty(strB9)) {
                nb.a("UpdateService", "update query response str is null");
                return null;
            }
            response = (Response) new bc(1).d(strB9, Response.class);
            if (response == null) {
                nb.c("UpdateService", "parser error gson when parsing update query response from server");
                return null;
            }
            decentralizeData = response.decentralizeData;
            if (decentralizeData != null) {
                updateService7 = UpdateService.this.c;
                r7 = "check_cycle_round";
                strB10 = g8.B(updateService7, "check_cycle_strategy_version", null);
                nb.a("Utils", "decentralizeData=" + decentralizeData + ", curVer=" + strB10);
                if (decentralizeData.mVer.equals(strB10)) {
                    nb.a("Utils", "save ver, not update");
                    r11 = "NOT_QUERY";
                    charSequence = "SUCCEED";
                    r4 = r4;
                    r7 = r7;
                } else {
                    nb.a("Utils", "saveServerCheckCycleData: update cycle check");
                    g8.J(updateService7, "check_cycle_strategy_version", decentralizeData.mVer);
                    r11 = "NOT_QUERY";
                    charSequence = "SUCCEED";
                    g8.I(updateService7, "check_cycle_offset", decentralizeData.mOffset);
                    long j4 = decentralizeData.mRound;
                    g8.I(updateService7, "check_cycle_round", j4);
                    r7 = 1;
                    ye.i(UpdateService.this.c, true);
                    r4 = j4;
                    r11 = r11;
                }
            } else {
                charSequence = "SUCCEED";
                r11 = "NOT_QUERY";
            }
            str5 = response.mMsg;
            if (str5 != null) {
                if (str5.equals("wait to zip")) {
                    nb.a("UpdateService", "server is ziping");
                    updateService5 = UpdateService.this;
                    z3 = updateService5.e;
                    i5 = g8.A(updateService5.c).getInt("wait_times", 0);
                    if (i5 < 3) {
                        i6 = i5 + 1;
                        nb.a("UpdateService", "try for waitzip:" + i6);
                        g8.A(updateService5.c).edit().putInt("wait_times", i6).apply();
                        updateService6 = updateService5.c;
                        if (z3) {
                            ye.f(updateService6, i6);
                        } else {
                            ye.g(updateService6, System.currentTimeMillis() + 1800000, "client_auto", "");
                            nb.a("UpdateService", "set next parser alarm in 30 mins");
                        }
                    } else {
                        nb.a("UpdateService", "had try too many times for waitzip! set NextAlarm");
                        ye.j(updateService5.c);
                    }
                    this.mSetAlarm = true;
                    return null;
                }
                if (response.mMsg.equals("no new version")) {
                    nb.a("UpdateService", "no new version, don't need to update");
                    return null;
                }
            }
            j = Long.parseLong(response.mSize);
            updateService4 = UpdateService.this;
            if (!updateService4.e && (((networkInfo = ((ConnectivityManager) updateService4.c.getSystemService("connectivity")).getNetworkInfo(1)) == null || !networkInfo.isConnected()) && j > 102400)) {
                nb.d("UpdateService", "post romupdate can't download due to limiting download size not wifi");
                return null;
            }
            UpdateService updateService13 = UpdateService.this;
            updateService13.e = false;
            g8.A(updateService13.c).edit().putInt("wait_times", 0).apply();
            UpdateService updateService14 = UpdateService.this;
            updateService14.getClass();
            arrayListC = updateService14.f.c();
            if (arrayListC != null && !arrayListC.isEmpty()) {
                it = response.mInfos.iterator();
                while (it.hasNext()) {
                    next = it.next();
                    if (arrayListC.contains(next.mCode)) {
                        it.remove();
                        nb.a("UpdateService", "remove it update:" + next.mCode);
                    }
                }
            }
            list = response.mInfos;
            if (list != null || list.isEmpty()) {
                nb.a("UpdateService", "filter sota config and other infos not need update, return.");
                return null;
            }
            response.fillInfosFromDataBase(UpdateService.this.c);
            UpdateService updateService15 = UpdateService.this;
            updateService15.b.setProperties(updateService15.c, response);
            UpdateService updateService16 = UpdateService.this;
            updateService16.getClass();
            if (response.mUrl == null) {
                nb.a("UpdateService", "response is null or url is null");
            } else {
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    k3.k("This method should not be called from the main/UI thread.");
                    return null;
                }
                nb.a("UpdateService", "http url is : " + response.mUrl);
                String strReplace = response.mUrl.length() > 5 ? response.mUrl.replace("http:", "https:") : null;
                nb.a("UpdateService", "https url is : " + strReplace);
                try {
                    UpdateService updateService17 = updateService16.c;
                    if (strReplace == null) {
                        responseExecute = null;
                        try {
                            if (responseExecute == null) {
                                updateService16.b.mErrorKey = "the net response is null";
                                if (responseExecute != null) {
                                    responseExecute.close();
                                }
                            } else {
                                responseBodyBody = responseExecute.body();
                                if (responseBodyBody == null) {
                                    nb.a("UpdateService", "response body is null.");
                                } else {
                                    bArrBytes = responseBodyBody.bytes();
                                    iCode = responseExecute.code();
                                    nb.a("UpdateService", "server response code " + iCode);
                                    if (iCode != 200) {
                                        updateService16.b.mErrorKey = "response code is " + iCode;
                                    } else {
                                        zK = updateService16.k(bArrBytes, response.mZipMd5);
                                        if (bArrBytes != null || bArrBytes.length == 0) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        if (z2 && zK) {
                                            response.mRar = bArrBytes;
                                            updateService16.b.mErrorKey = "default_error_key";
                                            responseExecute.close();
                                            if (updateService16.o(bArrBytes)) {
                                                if (!updateService16.a) {
                                                    g8.H(updateService16.getApplicationContext(), System.currentTimeMillis());
                                                }
                                                UpdateService updateService18 = UpdateService.this;
                                                updateService18.getClass();
                                                if (!"1".equals(g8.r())) {
                                                    DownResult downResult = new DownResult();
                                                    downResult.setProperties(updateService18.c, response);
                                                    String strJ4 = eg.j(downResult);
                                                    eg.f(strJ4);
                                                    String strB11 = a.b(updateService18.c, f3.c(updateService18.c).d("com.oplus.romupdate.url") + "Download_Result", strJ4, r11);
                                                    StringBuilder sb = new StringBuilder("downzip upload response: ");
                                                    sb.append(strB11);
                                                    nb.a("UpdateService", sb.toString());
                                                    if (TextUtils.isEmpty(strB11) || !strB11.contains(charSequence)) {
                                                        g8.J(updateService18.c, str3, strJ4);
                                                    }
                                                }
                                                List<NewFilterInfo> list2 = response.mInfos;
                                                UpdateService updateService19 = UpdateService.this;
                                                List<UpgradeInfo> list3 = updateService19.b.mInfos;
                                                if (!UpdateService.c(updateService19, list2, list3)) {
                                                    nb.a("UpdateService", "patch error occurs");
                                                    UpdateService.this.b.mResult = 0;
                                                    UpdateService.this.b.mErrorType |= 2;
                                                }
                                                UpdateService updateService20 = UpdateService.this;
                                                if (updateService20.g) {
                                                    nb.a("UpdateService", "sota update, not self update.");
                                                    return null;
                                                }
                                                if (!UpdateService.e(updateService20, list2, list3)) {
                                                    nb.a("UpdateService", "update database error occurs");
                                                    UpdateService.this.b.mResult = 0;
                                                    UpdateService.this.b.mErrorType |= 1;
                                                }
                                                UpdateService.f(UpdateService.this);
                                                UpdateService.h(UpdateService.this.j());
                                                UpdateService.d(UpdateService.this, response);
                                                g8.H(UpdateService.this.c, System.currentTimeMillis());
                                                return null;
                                            }
                                            updateService16.b.mErrorKey = "unzip error";
                                        } else {
                                            upgradeResult = updateService16.b;
                                            if (zK) {
                                                upgradeResult.mErrorKey = "response code is 200, buf has no content";
                                            } else {
                                                upgradeResult.mErrorKey = "zip mad5 check failed,  calMd5 is: " + updateService16.b.mErrorKey;
                                            }
                                        }
                                    }
                                }
                                responseExecute.close();
                            }
                        } catch (Throwable th5) {
                            if (responseExecute == null) {
                                throw th5;
                            }
                            try {
                                responseExecute.close();
                                throw th5;
                            } catch (Throwable th6) {
                                th5.addSuppressed(th6);
                                throw th5;
                            }
                            nb.a("UpdateService", "download error occurs, " + UpdateService.this.b.mErrorKey);
                            UpdateService.this.b.mResult = 0;
                            UpdateService.this.b.mErrorType = 4;
                            UpdateService.f(UpdateService.this);
                            UpdateService.h(UpdateService.this.j());
                            return null;
                        }
                    } else {
                        try {
                            if (Settings.Secure.getInt(updateService17.getContentResolver(), "user_setup_complete", 0) == 1) {
                                responseExecute = UpdateApplication.b.newCall(new Request.Builder().url(strReplace).build()).execute();
                            } else {
                                responseExecute = null;
                            }
                        } catch (Exception unused2) {
                            nb.a("HttpUtils", "net get error: ".concat(strReplace));
                        }
                        if (responseExecute == null) {
                            updateService16.b.mErrorKey = "the net response is null";
                            if (responseExecute != null) {
                                responseExecute.close();
                            }
                        } else {
                            responseBodyBody = responseExecute.body();
                            if (responseBodyBody == null) {
                                nb.a("UpdateService", "response body is null.");
                            } else {
                                bArrBytes = responseBodyBody.bytes();
                                iCode = responseExecute.code();
                                nb.a("UpdateService", "server response code " + iCode);
                                if (iCode != 200) {
                                    updateService16.b.mErrorKey = "response code is " + iCode;
                                } else {
                                    zK = updateService16.k(bArrBytes, response.mZipMd5);
                                    if (bArrBytes != null) {
                                        z2 = true;
                                    } else {
                                        z2 = true;
                                    }
                                    if (z2) {
                                    }
                                    upgradeResult = updateService16.b;
                                    if (zK) {
                                        upgradeResult.mErrorKey = "zip mad5 check failed,  calMd5 is: " + updateService16.b.mErrorKey;
                                    } else {
                                        upgradeResult.mErrorKey = "response code is 200, buf has no content";
                                    }
                                }
                            }
                            responseExecute.close();
                        }
                    }
                } catch (Exception e9) {
                    nb.a("UpdateService", "request failed:" + e9);
                }
            }
            nb.a("UpdateService", "download error occurs, " + UpdateService.this.b.mErrorKey);
            UpdateService.this.b.mResult = 0;
            UpdateService.this.b.mErrorType = 4;
            UpdateService.f(UpdateService.this);
            UpdateService.h(UpdateService.this.j());
            return null;
        }

        @Override // android.os.AsyncTask
        public void onCancelled(Void r4) {
            nb.a("UpdateService", "RomUpdateFilterTask cancelled");
            eg.h(UpdateService.this.c, "update");
            UpdateService.this.b.clearInfos();
            UpdateApplication.b(UpdateService.this.c);
            bc bcVar = UpdateService.this.f;
            synchronized (bcVar.e) {
                bcVar.b = false;
            }
            UpdateService updateService = UpdateService.this.c;
            ye.e("com.oplus.romupdate.broadcast.rom_update_filter_check", false);
            UpdateService updateService2 = UpdateService.this.c;
            ye.e("com.oplusos.romupdate.post_romupdate", false);
            super.onCancelled(r4);
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Void r3) {
            super.onPostExecute(r3);
            if (!this.mSetAlarm) {
                nb.c("UpdateService", "set next parser alarm and exitApplication");
            }
            eg.h(UpdateService.this.c, "update");
            UpdateService.this.b.clearInfos();
            UpdateApplication.b(UpdateService.this.c);
            bc bcVar = UpdateService.this.f;
            synchronized (bcVar.e) {
                bcVar.b = false;
            }
            UpdateService updateService = UpdateService.this.c;
            ye.e("com.oplus.romupdate.broadcast.rom_update_filter_check", false);
            UpdateService updateService2 = UpdateService.this.c;
            ye.e("com.oplusos.romupdate.post_romupdate", false);
        }

        public /* synthetic */ RomUpdateFilterTask(UpdateService updateService, int i) {
            this();
        }
    }
}

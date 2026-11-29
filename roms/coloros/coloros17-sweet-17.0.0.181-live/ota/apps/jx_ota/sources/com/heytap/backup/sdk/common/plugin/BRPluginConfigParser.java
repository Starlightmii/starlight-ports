package com.heytap.backup.sdk.common.plugin;

import android.os.Bundle;
import com.google.gson.d;
import com.google.gson.f;
import com.google.gson.h;
import com.google.gson.i;
import com.heytap.backup.sdk.common.utils.BRLog;
import com.heytap.backup.sdk.common.utils.Constants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Map;
import o9.e;

/* JADX INFO: loaded from: classes.dex */
public class BRPluginConfigParser {
    public static final String JSON_ENCODE = "json";
    private static final String TAG = "BRPluginConfigParser";

    private static Bundle fromJson(f fVar) {
        Bundle bundle = new Bundle();
        fVar.getClass();
        if (!(fVar instanceof h)) {
            return null;
        }
        for (Map.Entry entry : ((h) fVar).f6959a.entrySet()) {
            String str = (String) entry.getKey();
            f fVar2 = (f) entry.getValue();
            fVar2.getClass();
            d dVar = fVar2 instanceof d ? (d) fVar2 : null;
            i iVar = fVar2 instanceof i ? (i) fVar2 : null;
            if (dVar == null || dVar.f6957a.size() > 0) {
                if (dVar != null) {
                    ArrayList arrayList = dVar.f6957a;
                    f fVar3 = (f) arrayList.get(0);
                    fVar3.getClass();
                    if (fVar3 instanceof i) {
                        int size = arrayList.size();
                        String[] strArr = new String[size];
                        for (int i9 = 0; i9 < size; i9++) {
                            i iVar2 = (i) ((f) arrayList.get(i9));
                            if (iVar2.f6960a instanceof String) {
                                strArr[i9] = iVar2.b();
                            }
                        }
                        bundle.putStringArray(str, strArr);
                    }
                }
                if (iVar != null) {
                    Serializable serializable = iVar.f6960a;
                    if (serializable instanceof Boolean) {
                        bundle.putBoolean(str, iVar.h());
                    } else if (serializable instanceof Number) {
                        bundle.putDouble(str, iVar.i().doubleValue());
                    } else if (serializable instanceof String) {
                        bundle.putString(str, iVar.b());
                    } else {
                        BRLog.d(TAG, "unable to transform json to bundle " + str);
                    }
                }
            } else {
                bundle.putStringArray(str, new String[0]);
            }
        }
        return bundle;
    }

    private static String getValue(String str, String str2) {
        int iIndexOf = str.indexOf(str2);
        if (iIndexOf == -1) {
            return null;
        }
        int iIndexOf2 = str.indexOf("=", iIndexOf) + 1;
        int iIndexOf3 = str.indexOf(Constants.DataMigration.SPLIT_TAG, iIndexOf2);
        if (iIndexOf3 == -1) {
            iIndexOf3 = str.length();
        }
        return str.substring(iIndexOf2, iIndexOf3);
    }

    public static BRPluginConfig parse(InputStream inputStream) {
        String inputStream2 = readInputStream(inputStream);
        String value = getValue(inputStream2, "encode");
        String value2 = getValue(inputStream2, BRPluginConfig.VERSION);
        String value3 = getValue(inputStream2, "context");
        if (value3 != null) {
            value3 = value3.replaceAll("\r|\n", "");
        }
        return parse(value, value2, value3);
    }

    private static String readFile(File file) {
        FileInputStream fileInputStream = null;
        if (file == null) {
            return null;
        }
        try {
            fileInputStream = new FileInputStream(file);
        } catch (FileNotFoundException e3) {
            BRLog.e(TAG, "new FileInputStream failed, " + e3);
        }
        return readInputStream(fileInputStream);
    }

    private static String readInputStream(InputStream inputStream) {
        StringBuilder sb2;
        if (inputStream == null) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            try {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    stringBuffer.append(line);
                } catch (Throwable th) {
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (Exception e3) {
                            BRLog.w(TAG, "close failed, " + e3);
                            throw th;
                        }
                    }
                    bufferedReader.close();
                    throw th;
                }
            } catch (IOException e10) {
                e10.printStackTrace();
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Exception e11) {
                        e = e11;
                        sb2 = new StringBuilder("close failed, ");
                        sb2.append(e);
                        BRLog.w(TAG, sb2.toString());
                    }
                }
                bufferedReader.close();
            }
        }
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Exception e12) {
                e = e12;
                sb2 = new StringBuilder("close failed, ");
                sb2.append(e);
                BRLog.w(TAG, sb2.toString());
            }
        }
        bufferedReader.close();
        return stringBuffer.toString();
    }

    public static BRPluginConfig parse(File file) {
        String file2 = readFile(file);
        String value = getValue(file2, "encode");
        String value2 = getValue(file2, BRPluginConfig.VERSION);
        String value3 = getValue(file2, "context");
        if (value3 != null) {
            return parse(value, value2, value3.replaceAll("\r|\n", ""));
        }
        return null;
    }

    public static BRPluginConfig parse(String str, String str2, String str3) {
        Bundle bundleFromJson;
        BRLog.d(TAG, str + ", " + str2 + ", " + str3);
        if (!JSON_ENCODE.equals(str)) {
            return null;
        }
        try {
            bundleFromJson = fromJson(e.L(str3));
        } catch (Exception e3) {
            BRLog.w(TAG, "parse failed: " + e3);
            bundleFromJson = null;
        }
        if (bundleFromJson != null) {
            return new BRPluginConfig(bundleFromJson);
        }
        return null;
    }
}

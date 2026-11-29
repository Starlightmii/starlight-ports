package com.heytap.service.accountsdk;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.platform.usercenter.basic.provider.UCCommonXor8Provider;
import com.platform.usercenter.tools.ApkInfoHelper;

/* JADX INFO: loaded from: classes.dex */
class AuthTokenProvider {
    public static int getAccountSize(Context context) {
        if (AccountService.getUCServiceVersionCode(context) < 230) {
            return isLogin(context) ? 1 : 0;
        }
        try {
            Context contextCreatePackageContext = context.createPackageContext(UCCommonXor8Provider.getUCServicePackageName(), 2);
            if (contextCreatePackageContext != null) {
                return contextCreatePackageContext.getSharedPreferences("APP_LOGIN_RECORD_INFO", 4).getInt("AccountNumber", 0);
            }
            return 0;
        } catch (PackageManager.NameNotFoundException e3) {
            e3.printStackTrace();
            return 0;
        }
    }

    public static String getName(Context context) {
        Cursor cursorQuery = null;
        Context contextCreatePackageContext = null;
        cursorQuery = null;
        if (isNewUCServiceVersion(context)) {
            try {
                contextCreatePackageContext = context.createPackageContext(UCCommonXor8Provider.getUCServicePackageName(), 2);
            } catch (PackageManager.NameNotFoundException e3) {
                e3.printStackTrace();
            }
            return contextCreatePackageContext != null ? contextCreatePackageContext.getSharedPreferences("USER_INFO", 4).getString("USER_INFO_UNAME", "") : "";
        }
        try {
            try {
                cursorQuery = context.getContentResolver().query(Uri.parse(UCServiceConstant.getServiceTokenProvider()), null, null, null, null);
                cursorQuery.moveToFirst();
                String string = cursorQuery.getString(1);
                try {
                    cursorQuery.close();
                    return string;
                } catch (Exception unused) {
                    return string;
                }
            } catch (Exception unused2) {
                return "";
            }
        } catch (Exception unused3) {
            cursorQuery.close();
            return "";
        } catch (Throwable th) {
            try {
                cursorQuery.close();
            } catch (Exception unused4) {
            }
            throw th;
        }
    }

    public static String getOVName(Context context) {
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = context.getContentResolver().query(Uri.parse(UCServiceConstant.getUCAccountInfo()), null, null, null, null);
                cursorQuery.moveToFirst();
                String string = cursorQuery.getString(0);
                if (TextUtils.isEmpty(string)) {
                    try {
                        cursorQuery.close();
                    } catch (Exception unused) {
                    }
                    return "";
                }
                try {
                    cursorQuery.close();
                } catch (Exception unused2) {
                }
                return string;
            } catch (Exception unused3) {
                return "";
            }
        } catch (Exception unused4) {
            cursorQuery.close();
            return "";
        } catch (Throwable th) {
            try {
                cursorQuery.close();
            } catch (Exception unused5) {
            }
            throw th;
        }
    }

    public static String getToken(Context context) {
        Cursor cursorQuery = null;
        Context contextCreatePackageContext = null;
        cursorQuery = null;
        if (isNewUCServiceVersion(context)) {
            try {
                contextCreatePackageContext = context.createPackageContext(UCCommonXor8Provider.getUCServicePackageName(), 2);
            } catch (PackageManager.NameNotFoundException e3) {
                e3.printStackTrace();
            }
            return contextCreatePackageContext != null ? contextCreatePackageContext.getSharedPreferences("USER_INFO", 4).getString("USER_INFO_TOKEN", "") : "";
        }
        try {
            try {
                cursorQuery = context.getContentResolver().query(Uri.parse(UCServiceConstant.getServiceTokenProvider()), null, null, null, null);
                cursorQuery.moveToFirst();
                String string = cursorQuery.getString(0);
                try {
                    cursorQuery.close();
                    return string;
                } catch (Exception unused) {
                    return string;
                }
            } catch (Exception unused2) {
                return "";
            }
        } catch (Exception unused3) {
            cursorQuery.close();
            return "";
        } catch (Throwable th) {
            try {
                cursorQuery.close();
            } catch (Exception unused4) {
            }
            throw th;
        }
    }

    public static String getUid(Context context) {
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = context.getContentResolver().query(Uri.parse(UCServiceConstant.getUCAccountInfo()), null, null, null, null);
                cursorQuery.moveToFirst();
                String string = cursorQuery.getString(1);
                if (TextUtils.isEmpty(string)) {
                    try {
                        cursorQuery.close();
                    } catch (Exception unused) {
                    }
                    return "0";
                }
                if (string.equals("-1")) {
                    try {
                        cursorQuery.close();
                    } catch (Exception unused2) {
                    }
                    return "0";
                }
                try {
                    cursorQuery.close();
                } catch (Exception unused3) {
                }
                return string;
            } catch (Exception unused4) {
            }
        } catch (Exception unused5) {
            cursorQuery.close();
            return "0";
        } catch (Throwable th) {
            try {
                cursorQuery.close();
            } catch (Exception unused6) {
            }
            throw th;
        }
        return "0";
    }

    public static boolean isAppFirstLogin(Context context, String str) {
        try {
            Context contextCreatePackageContext = context.createPackageContext(UCCommonXor8Provider.getUCServicePackageName(), 2);
            if (contextCreatePackageContext != null) {
                return contextCreatePackageContext.getSharedPreferences("APP_LOGIN_RECORD_INFO", 4).getBoolean(str, true);
            }
            return true;
        } catch (PackageManager.NameNotFoundException e3) {
            e3.printStackTrace();
            return true;
        }
    }

    public static boolean isBefLogin(Context context) {
        String uid = getUid(context);
        return (uid == null || uid.equals("0") || uid.equals("")) ? false : true;
    }

    public static boolean isLogin(Context context) {
        String token = getToken(context);
        return (token == null || token.equals("")) ? false : true;
    }

    private static boolean isNewUCServiceVersion(Context context) {
        int versionCode;
        try {
            versionCode = ApkInfoHelper.getVersionCode(context, UCCommonXor8Provider.getUCServicePackageName());
        } catch (Exception e3) {
            e3.printStackTrace();
            versionCode = 0;
        }
        return versionCode >= 210;
    }

    public static boolean isOneAccount(Context context) {
        try {
            Context contextCreatePackageContext = context.createPackageContext(UCCommonXor8Provider.getUCServicePackageName(), 2);
            if (contextCreatePackageContext != null) {
                return contextCreatePackageContext.getSharedPreferences("APP_LOGIN_RECORD_INFO", 4).getBoolean("IsOneAccount", false);
            }
            return false;
        } catch (PackageManager.NameNotFoundException e3) {
            e3.printStackTrace();
            return false;
        }
    }

    public static boolean isLogin(Context context, String str) {
        if (isOneAccount(context) && isAppFirstLogin(context, str)) {
            Intent intent = new Intent(UCServiceConstant.updateAccountInfoBroadCast());
            intent.putExtra(UCServiceConstant.getProviderAppCodeXor8(), str);
            intent.setPackage(UCCommonXor8Provider.getUCServicePackageName());
            context.sendBroadcast(intent);
            return true;
        }
        String token = getToken(context, str);
        return (token == null || token.equals("")) ? false : true;
    }

    public static String getName(Context context, String str) {
        if (isOneAccount(context) && isAppFirstLogin(context, str)) {
            try {
                Context contextCreatePackageContext = context.createPackageContext(UCCommonXor8Provider.getUCServicePackageName(), 2);
                return contextCreatePackageContext != null ? contextCreatePackageContext.getSharedPreferences("APP_LOGIN_RECORD_INFO", 4).getString("NameWhenOneAccount", "") : "";
            } catch (PackageManager.NameNotFoundException e3) {
                e3.printStackTrace();
                return "";
            }
        }
        try {
            Context contextCreatePackageContext2 = context.createPackageContext(UCCommonXor8Provider.getUCServicePackageName(), 2);
            return contextCreatePackageContext2 != null ? contextCreatePackageContext2.getSharedPreferences("USER_NAME_INFO", 4).getString(str, "") : "";
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            return "";
        }
    }

    public static String getToken(Context context, String str) {
        if (isOneAccount(context) && isAppFirstLogin(context, str)) {
            try {
                Context contextCreatePackageContext = context.createPackageContext(UCCommonXor8Provider.getUCServicePackageName(), 2);
                return contextCreatePackageContext != null ? contextCreatePackageContext.getSharedPreferences("APP_LOGIN_RECORD_INFO", 4).getString("TokenWhenOneAccount", "") : "";
            } catch (PackageManager.NameNotFoundException e3) {
                e3.printStackTrace();
                return "";
            }
        }
        try {
            Context contextCreatePackageContext2 = context.createPackageContext(UCCommonXor8Provider.getUCServicePackageName(), 2);
            return contextCreatePackageContext2 != null ? contextCreatePackageContext2.getSharedPreferences("USER_TOKEN_INFO", 4).getString(str, "") : "";
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            return "";
        }
    }
}

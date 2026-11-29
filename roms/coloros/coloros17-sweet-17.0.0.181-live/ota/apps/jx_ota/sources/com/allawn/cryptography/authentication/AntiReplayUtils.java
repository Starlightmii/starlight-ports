package com.allawn.cryptography.authentication;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.view.e;
import com.allawn.cryptography.util.DateUtil;
import com.allawn.cryptography.util.HexStringUtils;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class AntiReplayUtils {
    private static final int CHALLENGE_LENGTH = 32;
    private static final String SP_NAME = "pki_otci_counter";
    private static final Map<String, Challenge> sLocalChallenge = new HashMap();
    private static final Map<String, Long> sLocalCheckCounter = new HashMap();
    private static final Map<String, Long> sLocalCheckTimestamp = new HashMap();

    public static class Challenge {
        private final String mChallengeValue;
        private final long mExpireTimestamp;

        public Challenge(String str, int i9) {
            this.mChallengeValue = str;
            this.mExpireTimestamp = TimeUnit.SECONDS.toMillis(i9) + DateUtil.now();
        }

        public String getChallengeValue() {
            return this.mChallengeValue;
        }

        public boolean isExpired() {
            return DateUtil.now() > this.mExpireTimestamp;
        }
    }

    public static boolean checkChallenge(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("the id must be non-null");
        }
        if (str2 == null) {
            throw new NullPointerException("the currentChallenge must be non-null");
        }
        Map<String, Challenge> map = sLocalChallenge;
        if (!map.containsKey(str)) {
            return false;
        }
        Challenge challenge = map.get(str);
        if (challenge == null || challenge.isExpired()) {
            map.remove(str);
            return false;
        }
        if (!str2.equals(challenge.getChallengeValue())) {
            return false;
        }
        map.remove(str);
        return true;
    }

    public static boolean checkCounter(String str, long j2) {
        if (str == null) {
            throw new NullPointerException("the id must be non-null");
        }
        Map<String, Long> map = sLocalCheckCounter;
        return !map.containsKey(str) || j2 > map.get(str).longValue();
    }

    public static boolean checkTimestamp(String str, long j2) {
        if (str == null) {
            throw new NullPointerException("the id must be non-null");
        }
        Map<String, Long> map = sLocalCheckTimestamp;
        return !map.containsKey(str) || j2 > map.get(str).longValue();
    }

    public static String generateChallenge(String str, int i9) {
        if (str == null) {
            throw new NullPointerException("the id must be non-null");
        }
        if (i9 <= 0) {
            throw new IllegalArgumentException(e.f(i9, "invalid validSeconds value: "));
        }
        byte[] bArr = new byte[32];
        new SecureRandom().nextBytes(bArr);
        String strBytesToHexString = HexStringUtils.bytesToHexString(bArr);
        sLocalChallenge.put(str, new Challenge(strBytesToHexString, i9));
        return strBytesToHexString;
    }

    public static long getCounter(String str, Context context) {
        if (str == null) {
            throw new NullPointerException("the id must be non-null");
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences(SP_NAME, 0);
        long j2 = (sharedPreferences.contains(str) ? sharedPreferences.getLong(str, DateUtil.now()) : DateUtil.now()) + 1;
        sharedPreferences.edit().putLong(str, j2).apply();
        return j2;
    }

    public static void recordCounter(String str, long j2) {
        if (str == null) {
            throw new NullPointerException("the id must be non-null");
        }
        sLocalCheckCounter.put(str, Long.valueOf(j2));
    }

    public static void recordTimestamp(String str, long j2) {
        if (str == null) {
            throw new NullPointerException("the id must be non-null");
        }
        sLocalCheckTimestamp.put(str, Long.valueOf(j2));
    }

    public static void removeCounter(String str, Context context) {
        if (str == null) {
            throw new NullPointerException("the id must be non-null");
        }
        context.getSharedPreferences(SP_NAME, 0).edit().remove(str).apply();
    }
}

package android.telephony;

public final class TelephonyBaseUtilsStub {
    private TelephonyBaseUtilsStub() {
    }

    public static boolean isMiuiRom() {
        StackTraceElement[] stack = new Throwable().getStackTrace();
        for (StackTraceElement element : stack) {
            if ("org.codeaurora.ims.ImsServiceStateReceiver".equals(element.getClassName())) {
                return true;
            }
        }
        return false;
    }
}

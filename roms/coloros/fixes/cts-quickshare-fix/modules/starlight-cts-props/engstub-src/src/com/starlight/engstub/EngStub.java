package com.starlight.engstub;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;

/**
 * Stub AIDL service for vendor.oplus.hardware.engineer.IEngineer/default.
 *
 * Why: OplusEngineerServiceUtils.isRootVersion() is !ro.adb.secure. When
 * ro.adb.secure=1, OplusEngineerFwService.onBootPhase(480) calls
 * ServiceManager.waitForService("vendor.oplus.hardware.engineer.IEngineer/default")
 * which blocks forever because that vendor HAL does not exist on sweetin.
 * Registering a harmless binder under that exact name makes waitForService
 * return immediately; the subsequent readEngineerData() gets a null result and
 * is ignored (the back-cover colour id is not set).
 *
 * The process must service binder transactions, so we join the binder thread
 * pool (hidden com.android.internal.os.BinderInternal.joinThreadPool()).
 *
 * Build: javac + d8, zip classes.dex into engstub.jar, run with
 *   CLASSPATH=engstub.jar app_process64 /system/bin com.starlight.engstub.EngStub
 */
public final class EngStub {
    private static final String HAL_NAME =
            "vendor.oplus.hardware.engineer.IEngineer/default";
    private static volatile IBinder sBinder;

    private EngStub() {}

    public static void main(String[] args) {
        try {
            sBinder = new Binder() {
                @Override
                protected boolean onTransact(int code, Parcel data, Parcel reply, int flags) {
                    // Reply with "no exception" + an empty int so any generated
                    // AIDL proxy reads a harmless null byte[] result.
                    if (reply != null) {
                        try {
                            reply.writeNoException();
                            reply.writeInt(0);
                        } catch (Throwable ignored) {
                            // reply may be read-only; a failed reply is caught
                            // by the framework caller anyway.
                        }
                    }
                    return true;
                }
            };

            Class<?> sm = Class.forName("android.os.ServiceManager");
            sm.getMethod("addService", String.class, IBinder.class)
                    .invoke(null, HAL_NAME, sBinder);
            System.out.println("engstub: registered " + HAL_NAME);

            // Keep servicing binder calls.
            Class<?> bi = Class.forName("com.android.internal.os.BinderInternal");
            bi.getMethod("joinThreadPool").invoke(null);
        } catch (Throwable t) {
            t.printStackTrace();
            // Fallback: stay alive so the binder registration is not torn down
            // even if the thread-pool join was unavailable.
            try {
                while (true) {
                    Thread.sleep(3600000L);
                }
            } catch (InterruptedException ignored) {
                // exit
            }
            System.exit(1);
        }
    }
}

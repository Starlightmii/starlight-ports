#!/system/bin/sh
# Expose the auxiliary cameras to MiuiCamera (com.android.camera).
# Runs at the post-fs-data stage, before the vendor camera provider starts,
# so the HAL picks up the updated package allow-lists.
setprop vendor.camera.aux.packagelist "android,com.android.camera,com.oneplus.camera,com.oppo.camera,com.oplus.engineercamera,com.oplus.camera"
setprop persist.vendor.camera.privapp.list "com.android.camera,com.oneplus.camera,com.oppo.camera,com.oplus.engineercamera,com.oplus.camera"
exit 0

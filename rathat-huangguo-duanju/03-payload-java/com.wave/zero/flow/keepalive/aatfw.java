package com.wave.zero.flow.keepalive;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.conscrypt.BuildConfig;
import z.Hb;
import z.dgfqxwcseg;
import z.rdhgeljl;

/* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003R\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/wave/zero/flow/keepalive/aatfw;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "acgpossk", "(Landroid/content/Context;)V", "adwzbugqk", BuildConfig.FLAVOR, "abwuff", "Ljava/lang/String;", "TAG", BuildConfig.FLAVOR, "J", "POLL_INTERVAL_MS", "Landroid/os/Handler;", "Landroid/os/Handler;", "mainHandler", "afiwz", "Landroid/content/Context;", "appContext", "Ljava/lang/Runnable;", "afsjusblk", "Ljava/lang/Runnable;", "pollingRunnable", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class aatfw {

    /* JADX INFO: renamed from: abwuff, reason: from kotlin metadata */
    private static final String TAG = "AdminKeepAlive";

    /* JADX INFO: renamed from: acgpossk, reason: from kotlin metadata */
    private static final long POLL_INTERVAL_MS = 60000;

    /* JADX INFO: renamed from: afiwz, reason: from kotlin metadata */
    private static Context appContext;

    /* JADX INFO: renamed from: afsjusblk, reason: from kotlin metadata */
    private static Runnable pollingRunnable;
    public static final aatfw aatfw = new aatfw();

    /* JADX INFO: renamed from: adwzbugqk, reason: from kotlin metadata */
    private static final Handler mainHandler = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.wave.zero.flow.keepalive.aatfw$aatfw, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/wave/zero/flow/keepalive/aatfw$aatfw", "Ljava/lang/Runnable;", BuildConfig.FLAVOR, "run", "()V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class RunnableC0019aatfw implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            Context context = aatfw.appContext;
            if (context != null) {
                try {
                    if (!dgfqxwcseg.aatfw.abwuff(context)) {
                        Hb.aatfw.afsjusblk(aatfw.TAG, "定时检测: 无障碍未运行 触发恢复");
                        acgpossk.aatfw.abwuff(context);
                    }
                } catch (Exception e) {
                    rdhgeljl.awabjxeyau("定时检测异常: ", e.getMessage(), Hb.aatfw, aatfw.TAG);
                }
            }
            aatfw.mainHandler.postDelayed(this, aatfw.POLL_INTERVAL_MS);
        }
    }

    private aatfw() {
    }

    public final void acgpossk(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (AdminEventReceiver.INSTANCE.adwzbugqk(context) && pollingRunnable == null) {
            appContext = context.getApplicationContext();
            RunnableC0019aatfw runnableC0019aatfw = new RunnableC0019aatfw();
            pollingRunnable = runnableC0019aatfw;
            mainHandler.postDelayed(runnableC0019aatfw, POLL_INTERVAL_MS);
        }
    }

    public final void adwzbugqk() {
        Runnable runnable = pollingRunnable;
        if (runnable != null) {
            mainHandler.removeCallbacks(runnable);
        }
        pollingRunnable = null;
        appContext = null;
    }
}

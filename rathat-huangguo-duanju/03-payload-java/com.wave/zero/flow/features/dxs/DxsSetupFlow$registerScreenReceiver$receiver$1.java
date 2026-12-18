package com.wave.zero.flow.features.dxs;

import android.accessibilityservice.AccessibilityService;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.wave.zero.flow.service.PlatformAssistDaemon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.conscrypt.BuildConfig;
import z.pvausieyi;
import z.uxtbqvaye;

/* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"com/wave/zero/flow/features/dxs/DxsSetupFlow$registerScreenReceiver$receiver$1", "Landroid/content/BroadcastReceiver;", "onReceive", BuildConfig.FLAVOR, "ctx", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DxsSetupFlow$registerScreenReceiver$receiver$1 extends BroadcastReceiver {
    final /* synthetic */ DxsSetupFlow aatfw;

    public DxsSetupFlow$registerScreenReceiver$receiver$1(DxsSetupFlow dxsSetupFlow) {
        this.aatfw = dxsSetupFlow;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context ctx, Intent intent) {
        PlatformAssistDaemon platformAssistDaemon;
        String action = intent != null ? intent.getAction() : null;
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode == -2128145023) {
                if (action.equals("android.intent.action.SCREEN_OFF")) {
                    this.aatfw.screenStepRestartRequested.set(true);
                    AccessibilityService accessibilityService = this.aatfw.androidx.core.app.NotificationCompat.CATEGORY_SERVICE java.lang.String;
                    platformAssistDaemon = accessibilityService instanceof PlatformAssistDaemon ? (PlatformAssistDaemon) accessibilityService : null;
                    if (platformAssistDaemon == null || !platformAssistDaemon.kviuxawlfn()) {
                        this.aatfw.eyn();
                        return;
                    }
                    return;
                }
                return;
            }
            if (iHashCode == 823795052 && action.equals("android.intent.action.USER_PRESENT") && this.aatfw.running.get() && !this.aatfw.aborted.get()) {
                AccessibilityService accessibilityService2 = this.aatfw.androidx.core.app.NotificationCompat.CATEGORY_SERVICE java.lang.String;
                platformAssistDaemon = accessibilityService2 instanceof PlatformAssistDaemon ? (PlatformAssistDaemon) accessibilityService2 : null;
                if (platformAssistDaemon == null || !platformAssistDaemon.kviuxawlfn()) {
                    uxtbqvaye uxtbqvayeVar = uxtbqvaye.aatfw;
                    Context applicationContext = this.aatfw.androidx.core.app.NotificationCompat.CATEGORY_SERVICE java.lang.String.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    if (uxtbqvayeVar.aitdjevuve(applicationContext)) {
                        pvausieyi.dtpkomnrf(pvausieyi.aatfw, this.aatfw.androidx.core.app.NotificationCompat.CATEGORY_SERVICE java.lang.String, true, 0L, 4, null);
                    }
                }
            }
        }
    }
}

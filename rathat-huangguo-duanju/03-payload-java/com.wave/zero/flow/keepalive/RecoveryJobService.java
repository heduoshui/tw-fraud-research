package com.wave.zero.flow.keepalive;

import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobService;
import android.content.ComponentName;
import android.content.Context;
import com.nmmedit.protect.NativeUtil;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.conscrypt.BuildConfig;
import z.Hb;
import z.Nj;
import z.rdhgeljl;

/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\t\u0010\b¨\u0006\f"}, d2 = {"Lcom/wave/zero/flow/keepalive/RecoveryJobService;", "Landroid/app/job/JobService;", "<init>", "()V", "Landroid/app/job/JobParameters;", Nj.KEY_PARAMS, BuildConfig.FLAVOR, "onStartJob", "(Landroid/app/job/JobParameters;)Z", "onStopJob", "ffxhxfettt", "aatfw", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RecoveryJobService extends JobService {

    /* JADX INFO: renamed from: ffxhxfettt, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final String fgxivodr = "恢复任务";
    private static final int fpekqu = 10001;
    private static final int fpistwzdj = 10002;

    /* JADX INFO: renamed from: com.wave.zero.flow.keepalive.RecoveryJobService$aatfw, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/wave/zero/flow/keepalive/RecoveryJobService$aatfw;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "aatfw", "(Landroid/content/Context;)V", BuildConfig.FLAVOR, "TAG", "Ljava/lang/String;", BuildConfig.FLAVOR, "JOB_ID_PERIODIC", "I", "JOB_ID_IMMEDIATE", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void aatfw(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                Object systemService = context.getSystemService("jobscheduler");
                JobScheduler jobScheduler = systemService instanceof JobScheduler ? (JobScheduler) systemService : null;
                if (jobScheduler == null) {
                    return;
                }
                jobScheduler.schedule(new JobInfo.Builder(RecoveryJobService.fpistwzdj, new ComponentName(context, (Class<?>) RecoveryJobService.class)).setMinimumLatency(0L).setOverrideDeadline(1500L).setRequiredNetworkType(0).build());
            } catch (Exception e) {
                rdhgeljl.awabjxeyau("调度立即重启Job失败: ", e.getMessage(), Hb.aatfw, RecoveryJobService.fgxivodr);
            }
        }

        private Companion() {
        }
    }

    static {
        NativeUtil.classesInit0(44);
        INSTANCE = new Companion(null);
    }

    @JvmStatic
    public static final native void aatfw(Context context);

    @Override // android.app.job.JobService
    public native boolean onStartJob(JobParameters params);

    @Override // android.app.job.JobService
    public native boolean onStopJob(JobParameters params);
}

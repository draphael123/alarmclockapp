import { Metadata } from 'next'
import { DownloadButton } from '@/components/DownloadButton'

export const metadata: Metadata = {
  title: 'How It Works — Basic Alarm',
  description: 'Learn how to use Basic Alarm effectively. Understand exact alarm permissions, battery optimization, and troubleshooting tips.',
}

export default function HowItWorksPage() {
  return (
    <div className="py-16 sm:py-24">
      <div className="mx-auto max-w-4xl px-4 sm:px-6 lg:px-8">
        {/* Header */}
        <div className="text-center mb-16">
          <h1 className="text-4xl sm:text-5xl font-display font-bold text-slate-900 dark:text-white mb-6">
            How Basic Alarm Works
          </h1>
          <p className="text-lg text-slate-600 dark:text-slate-400 max-w-2xl mx-auto">
            A simple guide to setting up and using Basic Alarm for reliable wake-ups.
          </p>
        </div>

        {/* Getting Started */}
        <section className="mb-16">
          <h2 className="text-2xl font-display font-bold text-slate-900 dark:text-white mb-6">
            Getting Started
          </h2>
          
          <div className="space-y-8">
            {/* Step 1 */}
            <div className="flex gap-6">
              <div className="flex-shrink-0 w-10 h-10 rounded-full bg-brand-500 text-white font-bold flex items-center justify-center">
                1
              </div>
              <div>
                <h3 className="text-lg font-semibold text-slate-900 dark:text-white mb-2">
                  Grant Permissions
                </h3>
                <p className="text-slate-600 dark:text-slate-400 mb-4">
                  When you first open Basic Alarm, you&apos;ll be asked to grant a few permissions:
                </p>
                <ul className="list-disc list-inside text-slate-600 dark:text-slate-400 space-y-2 ml-4">
                  <li><strong>Notifications</strong> — To show alarm alerts when your alarm fires</li>
                  <li><strong>Exact Alarms</strong> — To ensure your alarm rings at the precise time</li>
                </ul>
              </div>
            </div>

            {/* Step 2 */}
            <div className="flex gap-6">
              <div className="flex-shrink-0 w-10 h-10 rounded-full bg-brand-500 text-white font-bold flex items-center justify-center">
                2
              </div>
              <div>
                <h3 className="text-lg font-semibold text-slate-900 dark:text-white mb-2">
                  Create Your First Alarm
                </h3>
                <p className="text-slate-600 dark:text-slate-400 mb-4">
                  Tap the <strong>+</strong> button in the bottom right corner. You&apos;ll see the alarm editor where you can:
                </p>
                <ul className="list-disc list-inside text-slate-600 dark:text-slate-400 space-y-2 ml-4">
                  <li>Pick the alarm time using the time picker</li>
                  <li>Add a label (optional) to remind you what the alarm is for</li>
                  <li>Select repeat days (Mon-Sun) for recurring alarms</li>
                  <li>Toggle vibration on or off</li>
                  <li>Enable or disable the snooze option</li>
                </ul>
              </div>
            </div>

            {/* Step 3 */}
            <div className="flex gap-6">
              <div className="flex-shrink-0 w-10 h-10 rounded-full bg-brand-500 text-white font-bold flex items-center justify-center">
                3
              </div>
              <div>
                <h3 className="text-lg font-semibold text-slate-900 dark:text-white mb-2">
                  Save and Enable
                </h3>
                <p className="text-slate-600 dark:text-slate-400">
                  Tap the checkmark to save your alarm. It&apos;s automatically enabled. You&apos;ll see the next alarm time 
                  displayed at the top of the home screen. Use the toggle switch to enable or disable alarms at any time.
                </p>
              </div>
            </div>

            {/* Step 4 */}
            <div className="flex gap-6">
              <div className="flex-shrink-0 w-10 h-10 rounded-full bg-brand-500 text-white font-bold flex items-center justify-center">
                4
              </div>
              <div>
                <h3 className="text-lg font-semibold text-slate-900 dark:text-white mb-2">
                  When the Alarm Fires
                </h3>
                <p className="text-slate-600 dark:text-slate-400">
                  At the scheduled time, your alarm will ring with the default system alarm sound. A full-screen 
                  notification appears with two options: <strong>Dismiss</strong> to stop the alarm, or <strong>Snooze</strong> 
                  (if enabled) to postpone it for 9 minutes.
                </p>
              </div>
            </div>
          </div>
        </section>

        {/* Screenshot Placeholders */}
        <section className="mb-16">
          <h2 className="text-2xl font-display font-bold text-slate-900 dark:text-white mb-6">
            App Screens
          </h2>
          
          <div className="grid grid-cols-1 sm:grid-cols-3 gap-6">
            {/* Placeholder 1 */}
            <div className="aspect-[9/16] bg-slate-100 dark:bg-slate-800 rounded-2xl flex items-center justify-center">
              <div className="text-center p-4">
                <div className="w-12 h-12 mx-auto mb-3 rounded-xl bg-slate-200 dark:bg-slate-700 flex items-center justify-center">
                  <svg className="w-6 h-6 text-slate-400" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                    <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M4 16l4.586-4.586a2 2 0 012.828 0L16 16m-2-2l1.586-1.586a2 2 0 012.828 0L20 14m-6-6h.01M6 20h12a2 2 0 002-2V6a2 2 0 00-2-2H6a2 2 0 00-2 2v12a2 2 0 002 2z" />
                  </svg>
                </div>
                <p className="text-sm text-slate-500 dark:text-slate-400">Home Screen</p>
                <p className="text-xs text-slate-400 dark:text-slate-500 mt-1">Screenshot placeholder</p>
              </div>
            </div>

            {/* Placeholder 2 */}
            <div className="aspect-[9/16] bg-slate-100 dark:bg-slate-800 rounded-2xl flex items-center justify-center">
              <div className="text-center p-4">
                <div className="w-12 h-12 mx-auto mb-3 rounded-xl bg-slate-200 dark:bg-slate-700 flex items-center justify-center">
                  <svg className="w-6 h-6 text-slate-400" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                    <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M4 16l4.586-4.586a2 2 0 012.828 0L16 16m-2-2l1.586-1.586a2 2 0 012.828 0L20 14m-6-6h.01M6 20h12a2 2 0 002-2V6a2 2 0 00-2-2H6a2 2 0 00-2 2v12a2 2 0 002 2z" />
                  </svg>
                </div>
                <p className="text-sm text-slate-500 dark:text-slate-400">Edit Alarm</p>
                <p className="text-xs text-slate-400 dark:text-slate-500 mt-1">Screenshot placeholder</p>
              </div>
            </div>

            {/* Placeholder 3 */}
            <div className="aspect-[9/16] bg-slate-100 dark:bg-slate-800 rounded-2xl flex items-center justify-center">
              <div className="text-center p-4">
                <div className="w-12 h-12 mx-auto mb-3 rounded-xl bg-slate-200 dark:bg-slate-700 flex items-center justify-center">
                  <svg className="w-6 h-6 text-slate-400" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                    <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M4 16l4.586-4.586a2 2 0 012.828 0L16 16m-2-2l1.586-1.586a2 2 0 012.828 0L20 14m-6-6h.01M6 20h12a2 2 0 002-2V6a2 2 0 00-2-2H6a2 2 0 00-2 2v12a2 2 0 002 2z" />
                  </svg>
                </div>
                <p className="text-sm text-slate-500 dark:text-slate-400">Alarm Ringing</p>
                <p className="text-xs text-slate-400 dark:text-slate-500 mt-1">Screenshot placeholder</p>
              </div>
            </div>
          </div>
        </section>

        {/* Exact Alarm Permission */}
        <section className="mb-16">
          <div className="p-6 sm:p-8 rounded-2xl bg-amber-50 dark:bg-amber-900/20 border border-amber-200 dark:border-amber-800">
            <div className="flex gap-4">
              <div className="flex-shrink-0">
                <svg className="w-6 h-6 text-amber-500" fill="none" viewBox="0 0 24 24" stroke="currentColor" strokeWidth={2}>
                  <path strokeLinecap="round" strokeLinejoin="round" d="M12 9v2m0 4h.01m-6.938 4h13.856c1.54 0 2.502-1.667 1.732-3L13.732 4c-.77-1.333-2.694-1.333-3.464 0L3.34 16c-.77 1.333.192 3 1.732 3z" />
                </svg>
              </div>
              <div>
                <h3 className="text-lg font-semibold text-amber-900 dark:text-amber-100 mb-2">
                  Why is the Exact Alarm Permission Important?
                </h3>
                <p className="text-amber-800 dark:text-amber-200 mb-4">
                  Starting with Android 12, apps need explicit permission to schedule alarms at exact times. 
                  Without this permission, Android batches alarms together to save battery, which can delay 
                  your alarm by several minutes.
                </p>
                <p className="text-amber-800 dark:text-amber-200 mb-4">
                  <strong>To enable:</strong> If you see a warning banner in the app, tap &quot;Open Settings&quot; and 
                  enable &quot;Alarms & Reminders&quot; for Basic Alarm.
                </p>
                <p className="text-amber-700 dark:text-amber-300 text-sm">
                  We only use this permission for alarms — nothing else.
                </p>
              </div>
            </div>
          </div>
        </section>

        {/* Troubleshooting */}
        <section className="mb-16">
          <h2 className="text-2xl font-display font-bold text-slate-900 dark:text-white mb-6">
            Troubleshooting
          </h2>
          
          <div className="space-y-6">
            <div className="p-6 rounded-2xl bg-slate-50 dark:bg-slate-900">
              <h3 className="text-lg font-semibold text-slate-900 dark:text-white mb-2">
                Alarms not firing or delayed
              </h3>
              <p className="text-slate-600 dark:text-slate-400 mb-4">
                Many Android manufacturers (Samsung, Xiaomi, Huawei, OnePlus, etc.) have aggressive battery 
                optimization that can kill alarm apps. Here&apos;s how to fix it:
              </p>
              <ol className="list-decimal list-inside text-slate-600 dark:text-slate-400 space-y-2 ml-4">
                <li>Go to <strong>Settings → Apps → Basic Alarm → Battery</strong></li>
                <li>Select <strong>&quot;Unrestricted&quot;</strong> or <strong>&quot;Don&apos;t optimize&quot;</strong></li>
                <li>On some devices, also check <strong>Settings → Battery → Battery optimization</strong></li>
                <li>For Xiaomi/MIUI: Enable <strong>&quot;Auto-start&quot;</strong> in app settings</li>
                <li>For Samsung: Disable <strong>&quot;Put app to sleep&quot;</strong></li>
              </ol>
            </div>

            <div className="p-6 rounded-2xl bg-slate-50 dark:bg-slate-900">
              <h3 className="text-lg font-semibold text-slate-900 dark:text-white mb-2">
                No sound when alarm fires
              </h3>
              <p className="text-slate-600 dark:text-slate-400">
                Make sure your device&apos;s alarm volume is turned up. Basic Alarm uses the system&apos;s default 
                alarm sound. Check <strong>Settings → Sound → Alarm volume</strong> on your device.
              </p>
            </div>

            <div className="p-6 rounded-2xl bg-slate-50 dark:bg-slate-900">
              <h3 className="text-lg font-semibold text-slate-900 dark:text-white mb-2">
                Alarms don&apos;t work after restart
              </h3>
              <p className="text-slate-600 dark:text-slate-400">
                Basic Alarm automatically reschedules your alarms after your device restarts. If this isn&apos;t 
                working, ensure you haven&apos;t revoked the &quot;run at startup&quot; permission. Check 
                <strong> Settings → Apps → Basic Alarm → Permissions</strong>.
              </p>
            </div>
          </div>
        </section>

        {/* CTA */}
        <section className="text-center">
          <h2 className="text-2xl font-display font-bold text-slate-900 dark:text-white mb-4">
            Ready to try it?
          </h2>
          <p className="text-slate-600 dark:text-slate-400 mb-6">
            Download Basic Alarm and set up your first alarm in seconds.
          </p>
          <DownloadButton size="large" />
        </section>
      </div>
    </div>
  )
}


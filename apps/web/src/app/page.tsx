import { DownloadButton } from '@/components/DownloadButton'

export default function Home() {
  return (
    <div className="relative">
      {/* Hero Section */}
      <section className="relative overflow-hidden">
        {/* Background gradient */}
        <div className="absolute inset-0 bg-gradient-to-b from-brand-50 via-white to-white dark:from-slate-900 dark:via-slate-950 dark:to-slate-950" />
        
        {/* Decorative elements */}
        <div className="absolute top-20 left-1/4 w-72 h-72 bg-brand-400/20 rounded-full blur-3xl" />
        <div className="absolute top-40 right-1/4 w-96 h-96 bg-violet-400/10 rounded-full blur-3xl" />
        
        <div className="relative mx-auto max-w-6xl px-4 sm:px-6 lg:px-8 pt-20 pb-24 sm:pt-32 sm:pb-32">
          <div className="text-center max-w-3xl mx-auto">
            {/* Badge */}
            <div className="inline-flex items-center gap-2 px-4 py-2 rounded-full bg-brand-100 dark:bg-brand-900/30 text-brand-700 dark:text-brand-300 text-sm font-medium mb-8 animate-fade-in">
              <span className="relative flex h-2 w-2">
                <span className="animate-ping absolute inline-flex h-full w-full rounded-full bg-brand-500 opacity-75"></span>
                <span className="relative inline-flex rounded-full h-2 w-2 bg-brand-500"></span>
              </span>
              Simple • Reliable • Free
            </div>

            {/* Heading */}
            <h1 className="text-4xl sm:text-5xl lg:text-6xl font-display font-bold text-slate-900 dark:text-white leading-tight animate-slide-up">
              A simple alarm app
              <span className="block gradient-text">that just works</span>
            </h1>

            {/* Subheading */}
            <p className="mt-6 text-lg sm:text-xl text-slate-600 dark:text-slate-400 max-w-2xl mx-auto animate-slide-up stagger-2">
              Basic Alarm is a no-frills alarm clock for Android. Set your alarms, choose repeat days, and wake up on time. No accounts, no tracking, no complications.
            </p>

            {/* CTA */}
            <div className="mt-10 flex flex-col sm:flex-row items-center justify-center gap-4 animate-slide-up stagger-3">
              <DownloadButton size="large" />
            </div>
          </div>

          {/* Phone mockup placeholder */}
          <div className="mt-16 sm:mt-24 flex justify-center animate-slide-up stagger-4">
            <div className="relative">
              <div className="w-64 h-[512px] bg-slate-900 rounded-[3rem] p-3 shadow-2xl shadow-slate-900/20">
                <div className="w-full h-full bg-gradient-to-b from-slate-800 to-slate-900 rounded-[2.4rem] overflow-hidden flex flex-col items-center justify-center">
                  {/* Notch */}
                  <div className="absolute top-6 left-1/2 -translate-x-1/2 w-24 h-6 bg-slate-900 rounded-full" />
                  
                  {/* App screenshot placeholder */}
                  <div className="text-center px-8">
                    <div className="w-16 h-16 mx-auto mb-4 rounded-2xl bg-gradient-to-br from-brand-500 to-brand-600 flex items-center justify-center">
                      <svg className="w-8 h-8 text-white" fill="none" viewBox="0 0 24 24" stroke="currentColor" strokeWidth={2}>
                        <path strokeLinecap="round" strokeLinejoin="round" d="M12 8v4l3 3m6-3a9 9 0 11-18 0 9 9 0 0118 0z" />
                      </svg>
                    </div>
                    <p className="text-4xl font-light text-white mb-1">7:00</p>
                    <p className="text-sm text-slate-400">Wake up</p>
                    <div className="mt-4 flex gap-2 justify-center">
                      <span className="px-2 py-1 text-xs bg-brand-500/20 text-brand-300 rounded">Mon</span>
                      <span className="px-2 py-1 text-xs bg-brand-500/20 text-brand-300 rounded">Tue</span>
                      <span className="px-2 py-1 text-xs bg-brand-500/20 text-brand-300 rounded">Wed</span>
                      <span className="px-2 py-1 text-xs bg-brand-500/20 text-brand-300 rounded">Thu</span>
                      <span className="px-2 py-1 text-xs bg-brand-500/20 text-brand-300 rounded">Fri</span>
                    </div>
                  </div>
                </div>
              </div>
              
              {/* Decorative ring */}
              <div className="absolute -inset-4 border-2 border-brand-200 dark:border-brand-800 rounded-[3.5rem] -z-10" />
            </div>
          </div>
        </div>
      </section>

      {/* Features Section */}
      <section className="py-24 bg-white dark:bg-slate-950">
        <div className="mx-auto max-w-6xl px-4 sm:px-6 lg:px-8">
          <div className="text-center mb-16">
            <h2 className="text-3xl sm:text-4xl font-display font-bold text-slate-900 dark:text-white">
              Everything you need, nothing you don&apos;t
            </h2>
            <p className="mt-4 text-lg text-slate-600 dark:text-slate-400 max-w-2xl mx-auto">
              Basic Alarm focuses on what matters: waking you up reliably.
            </p>
          </div>

          <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-8">
            {/* Feature 1 */}
            <div className="group p-6 rounded-2xl bg-slate-50 dark:bg-slate-900 hover:bg-brand-50 dark:hover:bg-brand-950/50 transition-colors">
              <div className="w-12 h-12 rounded-xl bg-brand-100 dark:bg-brand-900/50 flex items-center justify-center mb-4 group-hover:scale-110 transition-transform">
                <svg className="w-6 h-6 text-brand-600 dark:text-brand-400" fill="none" viewBox="0 0 24 24" stroke="currentColor" strokeWidth={2}>
                  <path strokeLinecap="round" strokeLinejoin="round" d="M12 8v4l3 3m6-3a9 9 0 11-18 0 9 9 0 0118 0z" />
                </svg>
              </div>
              <h3 className="text-lg font-semibold text-slate-900 dark:text-white mb-2">Reliable Alarms</h3>
              <p className="text-slate-600 dark:text-slate-400 text-sm">
                Uses Android&apos;s exact alarm APIs to ensure your alarm fires at the precise time you set.
              </p>
            </div>

            {/* Feature 2 */}
            <div className="group p-6 rounded-2xl bg-slate-50 dark:bg-slate-900 hover:bg-brand-50 dark:hover:bg-brand-950/50 transition-colors">
              <div className="w-12 h-12 rounded-xl bg-emerald-100 dark:bg-emerald-900/50 flex items-center justify-center mb-4 group-hover:scale-110 transition-transform">
                <svg className="w-6 h-6 text-emerald-600 dark:text-emerald-400" fill="none" viewBox="0 0 24 24" stroke="currentColor" strokeWidth={2}>
                  <path strokeLinecap="round" strokeLinejoin="round" d="M8 7V3m8 4V3m-9 8h10M5 21h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v12a2 2 0 002 2z" />
                </svg>
              </div>
              <h3 className="text-lg font-semibold text-slate-900 dark:text-white mb-2">Repeat Days</h3>
              <p className="text-slate-600 dark:text-slate-400 text-sm">
                Set alarms to repeat on specific days. Perfect for weekday wake-ups or weekend routines.
              </p>
            </div>

            {/* Feature 3 */}
            <div className="group p-6 rounded-2xl bg-slate-50 dark:bg-slate-900 hover:bg-brand-50 dark:hover:bg-brand-950/50 transition-colors">
              <div className="w-12 h-12 rounded-xl bg-violet-100 dark:bg-violet-900/50 flex items-center justify-center mb-4 group-hover:scale-110 transition-transform">
                <svg className="w-6 h-6 text-violet-600 dark:text-violet-400" fill="none" viewBox="0 0 24 24" stroke="currentColor" strokeWidth={2}>
                  <path strokeLinecap="round" strokeLinejoin="round" d="M15 17h5l-1.405-1.405A2.032 2.032 0 0118 14.158V11a6.002 6.002 0 00-4-5.659V5a2 2 0 10-4 0v.341C7.67 6.165 6 8.388 6 11v3.159c0 .538-.214 1.055-.595 1.436L4 17h5m6 0v1a3 3 0 11-6 0v-1m6 0H9" />
                </svg>
              </div>
              <h3 className="text-lg font-semibold text-slate-900 dark:text-white mb-2">Snooze</h3>
              <p className="text-slate-600 dark:text-slate-400 text-sm">
                Need a few more minutes? Snooze your alarm for 9 minutes with a single tap.
              </p>
            </div>

            {/* Feature 4 */}
            <div className="group p-6 rounded-2xl bg-slate-50 dark:bg-slate-900 hover:bg-brand-50 dark:hover:bg-brand-950/50 transition-colors">
              <div className="w-12 h-12 rounded-xl bg-amber-100 dark:bg-amber-900/50 flex items-center justify-center mb-4 group-hover:scale-110 transition-transform">
                <svg className="w-6 h-6 text-amber-600 dark:text-amber-400" fill="none" viewBox="0 0 24 24" stroke="currentColor" strokeWidth={2}>
                  <path strokeLinecap="round" strokeLinejoin="round" d="M12 18h.01M8 21h8a2 2 0 002-2V5a2 2 0 00-2-2H8a2 2 0 00-2 2v14a2 2 0 002 2z" />
                </svg>
              </div>
              <h3 className="text-lg font-semibold text-slate-900 dark:text-white mb-2">Vibration</h3>
              <p className="text-slate-600 dark:text-slate-400 text-sm">
                Enable vibration for each alarm. Great for heavy sleepers or quiet environments.
              </p>
            </div>
          </div>
        </div>
      </section>

      {/* How It Works Section */}
      <section className="py-24 bg-slate-50 dark:bg-slate-900">
        <div className="mx-auto max-w-6xl px-4 sm:px-6 lg:px-8">
          <div className="text-center mb-16">
            <h2 className="text-3xl sm:text-4xl font-display font-bold text-slate-900 dark:text-white">
              How it works
            </h2>
            <p className="mt-4 text-lg text-slate-600 dark:text-slate-400">
              Three simple steps to better mornings
            </p>
          </div>

          <div className="grid grid-cols-1 md:grid-cols-3 gap-8 lg:gap-12">
            {/* Step 1 */}
            <div className="relative text-center">
              <div className="w-16 h-16 mx-auto rounded-2xl bg-brand-500 text-white text-2xl font-bold flex items-center justify-center mb-6 shadow-lg shadow-brand-500/30">
                1
              </div>
              <h3 className="text-xl font-semibold text-slate-900 dark:text-white mb-3">Create</h3>
              <p className="text-slate-600 dark:text-slate-400">
                Tap the + button, pick a time, add a label, and choose which days to repeat.
              </p>
              {/* Connector line (hidden on mobile) */}
              <div className="hidden md:block absolute top-8 left-[60%] w-[80%] h-0.5 bg-gradient-to-r from-brand-300 to-transparent dark:from-brand-700" />
            </div>

            {/* Step 2 */}
            <div className="relative text-center">
              <div className="w-16 h-16 mx-auto rounded-2xl bg-emerald-500 text-white text-2xl font-bold flex items-center justify-center mb-6 shadow-lg shadow-emerald-500/30">
                2
              </div>
              <h3 className="text-xl font-semibold text-slate-900 dark:text-white mb-3">Enable</h3>
              <p className="text-slate-600 dark:text-slate-400">
                Toggle the switch to enable your alarm. See the next alarm time at the top of the screen.
              </p>
              {/* Connector line (hidden on mobile) */}
              <div className="hidden md:block absolute top-8 left-[60%] w-[80%] h-0.5 bg-gradient-to-r from-emerald-300 to-transparent dark:from-emerald-700" />
            </div>

            {/* Step 3 */}
            <div className="text-center">
              <div className="w-16 h-16 mx-auto rounded-2xl bg-violet-500 text-white text-2xl font-bold flex items-center justify-center mb-6 shadow-lg shadow-violet-500/30">
                3
              </div>
              <h3 className="text-xl font-semibold text-slate-900 dark:text-white mb-3">Wake Up</h3>
              <p className="text-slate-600 dark:text-slate-400">
                When it&apos;s time, your alarm rings. Dismiss it or snooze for 9 more minutes.
              </p>
            </div>
          </div>
        </div>
      </section>

      {/* FAQ Section */}
      <section className="py-24 bg-white dark:bg-slate-950">
        <div className="mx-auto max-w-3xl px-4 sm:px-6 lg:px-8">
          <div className="text-center mb-16">
            <h2 className="text-3xl sm:text-4xl font-display font-bold text-slate-900 dark:text-white">
              Frequently asked questions
            </h2>
          </div>

          <div className="space-y-6">
            {/* FAQ 1 */}
            <div className="p-6 rounded-2xl bg-slate-50 dark:bg-slate-900">
              <h3 className="text-lg font-semibold text-slate-900 dark:text-white mb-2">
                What permissions does Basic Alarm need?
              </h3>
              <p className="text-slate-600 dark:text-slate-400">
                Basic Alarm requires the <strong>exact alarm permission</strong> (Android 12+) to schedule alarms precisely, 
                <strong> notification permission</strong> (Android 13+) to show alarm alerts, and <strong>boot permission</strong> to reschedule alarms after device restarts.
                All permissions are used solely for alarm functionality.
              </p>
            </div>

            {/* FAQ 2 */}
            <div className="p-6 rounded-2xl bg-slate-50 dark:bg-slate-900">
              <h3 className="text-lg font-semibold text-slate-900 dark:text-white mb-2">
                Why do I need to grant the exact alarm permission?
              </h3>
              <p className="text-slate-600 dark:text-slate-400">
                Starting with Android 12, apps need explicit permission to schedule exact alarms. Without this permission, 
                Android may delay your alarm by several minutes to optimize battery. We use exact alarms to ensure your 
                alarm rings at the precise time you set.
              </p>
            </div>

            {/* FAQ 3 */}
            <div className="p-6 rounded-2xl bg-slate-50 dark:bg-slate-900">
              <h3 className="text-lg font-semibold text-slate-900 dark:text-white mb-2">
                My alarms aren&apos;t working. What should I do?
              </h3>
              <p className="text-slate-600 dark:text-slate-400">
                Some device manufacturers aggressively kill background apps to save battery. Go to your device&apos;s 
                <strong> battery settings</strong> and disable battery optimization for Basic Alarm. On some devices, 
                you may also need to enable &quot;auto-start&quot; or add the app to a protected list.
              </p>
            </div>

            {/* FAQ 4 */}
            <div className="p-6 rounded-2xl bg-slate-50 dark:bg-slate-900">
              <h3 className="text-lg font-semibold text-slate-900 dark:text-white mb-2">
                Does Basic Alarm collect any data?
              </h3>
              <p className="text-slate-600 dark:text-slate-400">
                No. Basic Alarm stores all data locally on your device. We don&apos;t collect any personal information, 
                usage data, or analytics. There are no accounts, no cloud sync, and no tracking whatsoever.
              </p>
            </div>

            {/* FAQ 5 */}
            <div className="p-6 rounded-2xl bg-slate-50 dark:bg-slate-900">
              <h3 className="text-lg font-semibold text-slate-900 dark:text-white mb-2">
                Is Basic Alarm really free?
              </h3>
              <p className="text-slate-600 dark:text-slate-400">
                Yes! Basic Alarm is completely free with no ads, no in-app purchases, and no premium version. 
                We believe everyone deserves a reliable alarm clock without strings attached.
              </p>
            </div>
          </div>
        </div>
      </section>

      {/* CTA Section */}
      <section className="py-24 bg-gradient-to-b from-slate-50 to-white dark:from-slate-900 dark:to-slate-950">
        <div className="mx-auto max-w-4xl px-4 sm:px-6 lg:px-8 text-center">
          <h2 className="text-3xl sm:text-4xl font-display font-bold text-slate-900 dark:text-white mb-6">
            Ready to wake up on time?
          </h2>
          <p className="text-lg text-slate-600 dark:text-slate-400 mb-10 max-w-2xl mx-auto">
            Download Basic Alarm today and start your mornings right. No sign-up required.
          </p>
          <DownloadButton size="large" />
        </div>
      </section>
    </div>
  )
}


import { Metadata } from 'next'

export const metadata: Metadata = {
  title: 'Privacy Policy — Basic Alarm',
  description: 'Privacy policy for Basic Alarm. We respect your privacy and do not collect any personal data.',
}

export default function PrivacyPage() {
  return (
    <div className="py-16 sm:py-24">
      <div className="mx-auto max-w-3xl px-4 sm:px-6 lg:px-8">
        {/* Header */}
        <div className="mb-12">
          <h1 className="text-4xl font-display font-bold text-slate-900 dark:text-white mb-4">
            Privacy Policy
          </h1>
          <p className="text-slate-500 dark:text-slate-400">
            Last updated: January 2026
          </p>
        </div>

        {/* Content */}
        <div className="prose prose-slate dark:prose-invert max-w-none">
          <section className="mb-10">
            <h2 className="text-2xl font-semibold text-slate-900 dark:text-white mb-4">
              Overview
            </h2>
            <p className="text-slate-600 dark:text-slate-400 mb-4">
              Basic Alarm is a simple, offline alarm clock application. We are committed to respecting 
              your privacy. This policy explains how we handle your information — or more accurately, 
              how we don&apos;t collect it.
            </p>
            <div className="p-4 rounded-xl bg-emerald-50 dark:bg-emerald-900/20 border border-emerald-200 dark:border-emerald-800">
              <p className="text-emerald-800 dark:text-emerald-200 font-medium">
                <strong>TL;DR:</strong> Basic Alarm does not collect any personal data. All your alarms 
                are stored locally on your device. We have no servers, no accounts, and no tracking.
              </p>
            </div>
          </section>

          <section className="mb-10">
            <h2 className="text-2xl font-semibold text-slate-900 dark:text-white mb-4">
              No Account Required
            </h2>
            <p className="text-slate-600 dark:text-slate-400">
              Basic Alarm does not require you to create an account, sign in, or provide any personal 
              information. You can use all features of the app immediately after installation without 
              any registration process.
            </p>
          </section>

          <section className="mb-10">
            <h2 className="text-2xl font-semibold text-slate-900 dark:text-white mb-4">
              No Data Collection
            </h2>
            <p className="text-slate-600 dark:text-slate-400 mb-4">
              We do not collect, store, or transmit any of your personal data. Specifically:
            </p>
            <ul className="list-disc list-inside text-slate-600 dark:text-slate-400 space-y-2 ml-4">
              <li>We do not collect usage analytics or statistics</li>
              <li>We do not track how you use the app</li>
              <li>We do not collect device identifiers</li>
              <li>We do not collect location data</li>
              <li>We do not use any third-party analytics services</li>
              <li>We do not display advertisements</li>
            </ul>
          </section>

          <section className="mb-10">
            <h2 className="text-2xl font-semibold text-slate-900 dark:text-white mb-4">
              Local Storage Only
            </h2>
            <p className="text-slate-600 dark:text-slate-400 mb-4">
              All data related to your alarms is stored exclusively on your device using Android&apos;s 
              local database (Room). This includes:
            </p>
            <ul className="list-disc list-inside text-slate-600 dark:text-slate-400 space-y-2 ml-4">
              <li>Alarm times and settings</li>
              <li>Alarm labels</li>
              <li>Repeat day preferences</li>
              <li>Vibration and snooze settings</li>
            </ul>
            <p className="text-slate-600 dark:text-slate-400 mt-4">
              This data never leaves your device. If you uninstall the app, all this data is permanently 
              deleted from your device.
            </p>
          </section>

          <section className="mb-10">
            <h2 className="text-2xl font-semibold text-slate-900 dark:text-white mb-4">
              No Advertisements
            </h2>
            <p className="text-slate-600 dark:text-slate-400">
              Basic Alarm does not display any advertisements. We do not use any ad networks or ad 
              tracking technologies. The app is completely free with no monetization through ads.
            </p>
          </section>

          <section className="mb-10">
            <h2 className="text-2xl font-semibold text-slate-900 dark:text-white mb-4">
              Permissions
            </h2>
            <p className="text-slate-600 dark:text-slate-400 mb-4">
              Basic Alarm requests the following permissions, which are used solely for alarm 
              functionality:
            </p>
            <div className="space-y-4">
              <div className="p-4 rounded-lg bg-slate-50 dark:bg-slate-800">
                <h4 className="font-medium text-slate-900 dark:text-white">SCHEDULE_EXACT_ALARM</h4>
                <p className="text-sm text-slate-600 dark:text-slate-400 mt-1">
                  Required to schedule alarms at exact times (Android 12+)
                </p>
              </div>
              <div className="p-4 rounded-lg bg-slate-50 dark:bg-slate-800">
                <h4 className="font-medium text-slate-900 dark:text-white">POST_NOTIFICATIONS</h4>
                <p className="text-sm text-slate-600 dark:text-slate-400 mt-1">
                  Required to show alarm notifications (Android 13+)
                </p>
              </div>
              <div className="p-4 rounded-lg bg-slate-50 dark:bg-slate-800">
                <h4 className="font-medium text-slate-900 dark:text-white">RECEIVE_BOOT_COMPLETED</h4>
                <p className="text-sm text-slate-600 dark:text-slate-400 mt-1">
                  Required to reschedule alarms after device restart
                </p>
              </div>
              <div className="p-4 rounded-lg bg-slate-50 dark:bg-slate-800">
                <h4 className="font-medium text-slate-900 dark:text-white">VIBRATE</h4>
                <p className="text-sm text-slate-600 dark:text-slate-400 mt-1">
                  Required to vibrate when alarms fire (if enabled)
                </p>
              </div>
              <div className="p-4 rounded-lg bg-slate-50 dark:bg-slate-800">
                <h4 className="font-medium text-slate-900 dark:text-white">FOREGROUND_SERVICE</h4>
                <p className="text-sm text-slate-600 dark:text-slate-400 mt-1">
                  Required to play alarm sound reliably
                </p>
              </div>
            </div>
          </section>

          <section className="mb-10">
            <h2 className="text-2xl font-semibold text-slate-900 dark:text-white mb-4">
              Third-Party Services
            </h2>
            <p className="text-slate-600 dark:text-slate-400">
              Basic Alarm does not integrate with any third-party services. There are no analytics 
              SDKs, crash reporting services, or any other external code that could collect your data.
            </p>
          </section>

          <section className="mb-10">
            <h2 className="text-2xl font-semibold text-slate-900 dark:text-white mb-4">
              Children&apos;s Privacy
            </h2>
            <p className="text-slate-600 dark:text-slate-400">
              Basic Alarm does not collect any personal information from anyone, including children 
              under 13. The app is safe for users of all ages.
            </p>
          </section>

          <section className="mb-10">
            <h2 className="text-2xl font-semibold text-slate-900 dark:text-white mb-4">
              Changes to This Policy
            </h2>
            <p className="text-slate-600 dark:text-slate-400">
              We may update this privacy policy from time to time. Any changes will be posted on this 
              page with an updated &quot;Last updated&quot; date. We encourage you to review this policy 
              periodically.
            </p>
          </section>

          <section>
            <h2 className="text-2xl font-semibold text-slate-900 dark:text-white mb-4">
              Contact Us
            </h2>
            <p className="text-slate-600 dark:text-slate-400">
              If you have any questions about this privacy policy, please contact us at:
            </p>
            <p className="mt-2">
              <a 
                href="mailto:contact@basicalarm.app" 
                className="text-brand-600 hover:text-brand-700 dark:text-brand-400 dark:hover:text-brand-300"
              >
                contact@basicalarm.app
              </a>
            </p>
          </section>
        </div>
      </div>
    </div>
  )
}


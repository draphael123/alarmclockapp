'use client'

import { isPlayStoreAvailable } from '@/lib/config'

export function ComingSoonBanner() {
  if (isPlayStoreAvailable()) {
    return null
  }

  return (
    <div className="bg-gradient-to-r from-amber-500 to-orange-500 text-white text-center py-2 px-4">
      <p className="text-sm font-medium">
        🚀 Play Store link coming soon! Stay tuned for the official launch.
      </p>
    </div>
  )
}


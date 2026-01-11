'use client'

import { isPlayStoreAvailable, getPlayStoreUrl, getApkDownloadUrl } from '@/lib/config'

interface DownloadButtonProps {
  className?: string
  size?: 'default' | 'large'
  variant?: 'playstore' | 'apk'
}

export function DownloadButton({ className = '', size = 'default', variant = 'apk' }: DownloadButtonProps) {
  const playStoreAvailable = isPlayStoreAvailable()
  const playStoreUrl = getPlayStoreUrl()
  const apkUrl = getApkDownloadUrl()
  
  const sizeClasses = size === 'large' 
    ? 'px-8 py-4 text-lg' 
    : 'px-6 py-3 text-base'

  // Direct APK Download Button (primary when Play Store not available)
  if (variant === 'apk') {
    return (
      <a
        href={apkUrl}
        download
        className={`
          inline-flex items-center gap-3 ${sizeClasses} rounded-xl
          bg-gradient-to-r from-brand-600 to-brand-500 text-white
          hover:from-brand-700 hover:to-brand-600
          font-medium shadow-lg shadow-brand-500/30
          transition-all duration-200 hover:scale-105
          ${className}
        `}
      >
        <svg className="w-6 h-6" fill="none" viewBox="0 0 24 24" stroke="currentColor" strokeWidth={2}>
          <path strokeLinecap="round" strokeLinejoin="round" d="M4 16v1a3 3 0 003 3h10a3 3 0 003-3v-1m-4-4l-4 4m0 0l-4-4m4 4V4" />
        </svg>
        Download APK
      </a>
    )
  }

  // Play Store Button
  if (!playStoreAvailable) {
    return (
      <button
        disabled
        className={`
          inline-flex items-center gap-3 ${sizeClasses} rounded-xl
          bg-slate-200 dark:bg-slate-700 text-slate-500 dark:text-slate-400
          cursor-not-allowed font-medium
          ${className}
        `}
      >
        <svg className="w-6 h-6" viewBox="0 0 24 24" fill="currentColor">
          <path d="M3.609 1.814L13.792 12 3.61 22.186a.996.996 0 0 1-.61-.92V2.734a1 1 0 0 1 .609-.92zm10.89 10.893l2.302 2.302-10.937 6.333 8.635-8.635zm3.199-3.198l2.807 1.626a1 1 0 0 1 0 1.73l-2.808 1.626L15.206 12l2.492-2.491zM5.864 2.658L16.8 8.99l-2.302 2.302-8.634-8.634z"/>
        </svg>
        Play Store Coming Soon
      </button>
    )
  }

  return (
    <a
      href={playStoreUrl}
      target="_blank"
      rel="noopener noreferrer"
      className={`
        inline-flex items-center gap-3 ${sizeClasses} rounded-xl
        bg-slate-900 dark:bg-white text-white dark:text-slate-900
        hover:bg-slate-800 dark:hover:bg-slate-100
        font-medium shadow-lg shadow-slate-900/10 dark:shadow-white/10
        transition-all duration-200 hover:scale-105
        ${className}
      `}
    >
      <svg className="w-6 h-6" viewBox="0 0 24 24" fill="currentColor">
        <path d="M3.609 1.814L13.792 12 3.61 22.186a.996.996 0 0 1-.61-.92V2.734a1 1 0 0 1 .609-.92zm10.89 10.893l2.302 2.302-10.937 6.333 8.635-8.635zm3.199-3.198l2.807 1.626a1 1 0 0 1 0 1.73l-2.808 1.626L15.206 12l2.492-2.491zM5.864 2.658L16.8 8.99l-2.302 2.302-8.634-8.634z"/>
      </svg>
      Get on Google Play
    </a>
  )
}

// Component that shows both download options
export function DownloadButtons({ className = '' }: { className?: string }) {
  return (
    <div className={`flex flex-col sm:flex-row items-center justify-center gap-4 ${className}`}>
      <DownloadButton variant="apk" size="large" />
      <DownloadButton variant="playstore" size="large" />
    </div>
  )
}


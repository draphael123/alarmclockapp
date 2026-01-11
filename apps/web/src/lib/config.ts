// Configuration for Play Store URL
export const PLAY_STORE_URL = process.env.NEXT_PUBLIC_PLAY_STORE_URL || 'TBD'

// Configuration for direct APK download
export const APK_DOWNLOAD_URL = process.env.NEXT_PUBLIC_APK_DOWNLOAD_URL || '/downloads/basic-alarm.apk'

export const isPlayStoreAvailable = () => {
  return PLAY_STORE_URL && PLAY_STORE_URL !== 'TBD' && PLAY_STORE_URL.startsWith('http')
}

export const getPlayStoreUrl = () => {
  return isPlayStoreAvailable() ? PLAY_STORE_URL : '#notify'
}

export const getApkDownloadUrl = () => {
  return APK_DOWNLOAD_URL
}


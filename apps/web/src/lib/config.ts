// Configuration for Play Store URL
export const PLAY_STORE_URL = process.env.NEXT_PUBLIC_PLAY_STORE_URL || 'TBD'

export const isPlayStoreAvailable = () => {
  return PLAY_STORE_URL && PLAY_STORE_URL !== 'TBD' && PLAY_STORE_URL.startsWith('http')
}

export const getPlayStoreUrl = () => {
  return isPlayStoreAvailable() ? PLAY_STORE_URL : '#notify'
}


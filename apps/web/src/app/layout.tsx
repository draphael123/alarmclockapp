import type { Metadata } from 'next'
import { Outfit, JetBrains_Mono } from 'next/font/google'
import './globals.css'
import { Header } from '@/components/Header'
import { Footer } from '@/components/Footer'
import { ComingSoonBanner } from '@/components/ComingSoonBanner'

const outfit = Outfit({
  subsets: ['latin'],
  variable: '--font-outfit',
  display: 'swap',
})

const jetbrainsMono = JetBrains_Mono({
  subsets: ['latin'],
  variable: '--font-jetbrains',
  display: 'swap',
})

export const metadata: Metadata = {
  title: 'Basic Alarm — A Simple Alarm App That Just Works',
  description: 'Basic Alarm is a reliable, no-nonsense alarm clock app for Android. Set alarms, choose repeat days, enable snooze and vibration. Wake up on time, every time.',
  keywords: ['alarm', 'alarm clock', 'android', 'wake up', 'alarm app', 'simple alarm', 'reliable alarm'],
  authors: [{ name: 'Basic Alarm Team' }],
  openGraph: {
    title: 'Basic Alarm — A Simple Alarm App That Just Works',
    description: 'Basic Alarm is a reliable, no-nonsense alarm clock app for Android. Set alarms, choose repeat days, enable snooze and vibration.',
    url: 'https://basicalarm.app',
    siteName: 'Basic Alarm',
    images: [
      {
        url: '/og-image.png',
        width: 1200,
        height: 630,
        alt: 'Basic Alarm App',
      },
    ],
    locale: 'en_US',
    type: 'website',
  },
  twitter: {
    card: 'summary_large_image',
    title: 'Basic Alarm — A Simple Alarm App That Just Works',
    description: 'Basic Alarm is a reliable, no-nonsense alarm clock app for Android.',
    images: ['/og-image.png'],
  },
  robots: {
    index: true,
    follow: true,
  },
}

export default function RootLayout({
  children,
}: {
  children: React.ReactNode
}) {
  return (
    <html lang="en" className={`${outfit.variable} ${jetbrainsMono.variable}`}>
      <body className="font-sans antialiased min-h-screen flex flex-col">
        <ComingSoonBanner />
        <Header />
        <main className="flex-1">
          {children}
        </main>
        <Footer />
      </body>
    </html>
  )
}


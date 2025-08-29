package com.gkh.onepiecestockmarket

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
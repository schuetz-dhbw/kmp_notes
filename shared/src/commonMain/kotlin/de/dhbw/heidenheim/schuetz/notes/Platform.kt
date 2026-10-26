package de.dhbw.heidenheim.schuetz.notes

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
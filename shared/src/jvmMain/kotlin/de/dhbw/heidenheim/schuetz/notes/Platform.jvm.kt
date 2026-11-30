package de.dhbw.heidenheim.schuetz.notes

import de.dhbw.heidenheim.schuetz.notes.db.NotesDatabase

class JVMPlatform: Platform {
    override val name: String = "Java ${System.getProperty("java.version")}"
}

actual fun getPlatform(): Platform = JVMPlatform()
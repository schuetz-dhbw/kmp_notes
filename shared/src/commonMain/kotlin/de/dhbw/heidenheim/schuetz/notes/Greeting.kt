package de.dhbw.heidenheim.schuetz.notes

class Greeting {
    private val platform = getPlatform()

    fun greet(): String {
        return sayHello(platform.name)
    }
}
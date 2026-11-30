package de.dhbw.heidenheim.schuetz.notes.di

import org.koin.core.module.Module
// expect: "Jede Plattform liefert ein eigenes Koin-Modul"
// Darin steht, was nur plattformspezifisch erzeugt werden kann (z. B. der Datenbank-Treiber)
// Die actual-Implementierungen liegen in androidMain und jvmMain
expect val platformModule: Module

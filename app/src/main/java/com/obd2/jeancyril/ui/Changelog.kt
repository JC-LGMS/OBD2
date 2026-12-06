// SPDX-FileCopyrightText: 2026 Jean-Cyril Poiraud <jclgms@gmail.com>
// SPDX-License-Identifier: AGPL-3.0-only
package com.obd2.jeancyril.ui

const val CHANGELOG_CREDITS = "Développé par Jean-Cyril Poiraud avec OpenCode et Deepseek v4.1 Flash 1017"

data class ChangelogEntry(val version: String, val date: String, val items: List<String>)

object Changelog {
    val entries = listOf(
        ChangelogEntry(
            version = "1.3",
            date = "06/12/2026 01:51",
            items = listOf(
                "Licence AGPL-3.0-only : fichiers LICENSE, LICENSING.md et CONTRIBUTING.md.",
                "En-têtes SPDX de copyright et de licence dans tous les fichiers source.",
            ),
        ),
        ChangelogEntry(
            version = "1.2",
            date = "22/11/2026",
            items = listOf(
                "Recherche Bluetooth intégrée : connexion aux dongles non encore associés.",
                "Consommation réelle plein à plein, y compris sur diesel.",
                "Journal : recherche plein texte, filtres par type et chargement par pages.",
                "Rapport de codes défauts partageable, enregistré dans le journal avant effacement.",
                "Thème « Système » en plus des thèmes sombre et clair.",
                "Changement de véhicule depuis le tableau de bord, avec accès direct à sa fiche.",
                "La sauvegarde ZIP inclut désormais les pleins et le journal complet.",
            ),
        ),
        ChangelogEntry(
            version = "1.1",
            date = "20/11/2026",
            items = listOf(
                "Retour arrière dans toutes les sous-pages (connexion, journal, mesures, sauvegarde…).",
                "Numéro de version dans l'en-tête et page de changelog.",
                "Icône de l'application à côté du nom.",
                "Thème clair, en plus du thème sombre.",
                "Statut de connexion compact sous la prise, avec voyant coloré.",
                "Affichage des capteurs au choix : chiffres, jauge ou cadran.",
                "Plaque d'immatriculation dans la fiche véhicule.",
                "Sauvegarde complète : véhicules, photos, journal, tableau de bord et thème.",
                "Liaison BLE (GATT FFE0/FFE1) en plus du Bluetooth classique.",
                "Codes constructeur pour Toyota, Citroën/Peugeot, Renault/Dacia et Volkswagen.",
                "Consommation disponible dès le début de la session (lecture MAF prioritaire).",
            ),
        ),
        ChangelogEntry(
            version = "1.0",
            date = "20/11/2026",
            items = listOf(
                "Version initiale : lecture et effacement des codes défauts, autodiagnostic UCE.",
                "Tableau de bord personnalisable, capteurs en direct, courbes temporelles.",
                "Mesure d'accélération 0–100 km/h et statistiques de consommation.",
                "Profils véhicules avec photos, journal des actions, VIN.",
                "Sauvegarde et restauration des données, simulateur ELM327 intégré.",
            ),
        ),
    )
}

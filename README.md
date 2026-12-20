# Gestion Hôpital — Application Android (Java)

## Lancer le projet
1. Installer **Android Studio**.
2. `File > Open` → choisir le dossier `GestionHopital`.
3. Attendre la synchronisation Gradle, puis cliquer sur ▶ (émulateur ou téléphone).

## Fonctionnalités
- **Patients** : ajouter, modifier (clic), supprimer (clic long)
- **Médecins** : ajouter, modifier, supprimer
- **Rendez-vous** : choisir un patient, un médecin et une date (calendrier)

## Architecture (pour la soutenance)
| Couche | Fichiers | Rôle |
|---|---|---|
| Modèle | `Patient`, `Doctor`, `Appointment` | Objets métier |
| Données | `DatabaseHelper` | SQLite : création des tables + CRUD |
| Vue | `res/layout/*.xml` | Interfaces |
| Contrôleur | `*Activity.java` | Logique de chaque écran |

## Base de données (MCD)
- `patients(id, nom, age, telephone, maladie)`
- `medecins(id, nom, specialite)`
- `rendezvous(id, patient_id, medecin_id, date_rdv)`
Un patient peut avoir plusieurs rendez-vous ; un médecin aussi (relation 1–N).

## Choix techniques
- Java + SDK Android natif, aucune bibliothèque externe
- SQLite via `SQLiteOpenHelper` (base locale, fonctionne hors ligne)
- `ListView` + `ArrayAdapter` : composants simples à expliquer
# hospital
